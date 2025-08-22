package API_SHMS.API_Expo.Services.Mensaje;

import API_SHMS.API_Expo.Entities.ChatEntity;
import API_SHMS.API_Expo.Entities.MensajeEntity;
import API_SHMS.API_Expo.Entities.UsuariosEntity;
import API_SHMS.API_Expo.Exceptions.Message.MensajeNotFoundException;
import API_SHMS.API_Expo.Exceptions.Message.MensajeValidationException;
import API_SHMS.API_Expo.Models.DTO.MensajeDTO;
import API_SHMS.API_Expo.Repositories.ChatRepository;
import API_SHMS.API_Expo.Repositories.MensajeRepository;
import API_SHMS.API_Expo.Repositories.UsuariosRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Date;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class MensajeServiceImpl implements MensajeService {

    @Autowired
    private MensajeRepository mensajeRepository;

    @Autowired
    private ChatRepository chatRepository;

    @Autowired
    private UsuariosRepository usuarioRepository;

    @Override
    public List<MensajeDTO> getAllMensajes() {
        try {
            return mensajeRepository.findAll().stream()
                    .map(this::convertToDTO)
                    .collect(Collectors.toList());
        } catch (Exception e) {
            throw new MensajeValidationException("Error al obtener todos los mensajes: " + e.getMessage());
        }
    }

    @Override
    public MensajeDTO getMensajeById(UUID id) {
        MensajeEntity mensaje = mensajeRepository.findById(id)
                .orElseThrow(() -> new MensajeNotFoundException(id));
        return convertToDTO(mensaje);
    }

    @Override
    public MensajeDTO createMensaje(MensajeDTO mensajeDTO) {
        try {
            MensajeEntity mensaje = new MensajeEntity();

            UsuariosEntity remitente = usuarioRepository.findById(mensajeDTO.getRemitente())
                    .orElseThrow(() -> new RuntimeException("Remitente no encontrado"));
            UsuariosEntity destinatario = usuarioRepository.findById(mensajeDTO.getDestinatario())
                    .orElseThrow(() -> new RuntimeException("Destinatario no encontrado"));
            ChatEntity chat = chatRepository.findById(mensajeDTO.getChat())
                    .orElseThrow(() -> new RuntimeException("Chat no encontrado"));

            mensaje.setFechaHoraMensaje(new Date());
            mensaje.setMensaje(mensajeDTO.getMensaje());
            mensaje.setRemitente(remitente);
            mensaje.setDestinatario(destinatario);
            mensaje.setEstadoMensaje(mensajeDTO.getEstadoMensaje());
            mensaje.setChat(chat);

            MensajeEntity savedMensaje = mensajeRepository.save(mensaje);
            return convertToDTO(savedMensaje);
        } catch (Exception e) {
            throw new MensajeValidationException("Error al crear el mensaje: " + e.getMessage());
        }
    }

    @Override
    public MensajeDTO updateMensaje(UUID id, MensajeDTO mensajeDTO) {
        MensajeEntity mensaje = mensajeRepository.findById(id)
                .orElseThrow(() -> new MensajeNotFoundException(id));

        try {
            if (mensajeDTO.getMensaje() != null) {
                mensaje.setMensaje(mensajeDTO.getMensaje());
            }

            if (mensajeDTO.getEstadoMensaje() != null) {
                mensaje.setEstadoMensaje(mensajeDTO.getEstadoMensaje());
            }

            MensajeEntity updatedMensaje = mensajeRepository.save(mensaje);
            return convertToDTO(updatedMensaje);
        } catch (Exception e) {
            throw new MensajeValidationException("Error al actualizar el mensaje: " + e.getMessage());
        }
    }

    @Override
    public void deleteMensaje(UUID id) {
        if (!mensajeRepository.existsById(id)) {
            throw new MensajeNotFoundException(id);
        }
        try {
            mensajeRepository.deleteById(id);
        } catch (Exception e) {
            throw new MensajeValidationException("Error al eliminar el mensaje: " + e.getMessage());
        }
    }

    @Override
    public List<MensajeDTO> getMensajesByChat(UUID chatId) {
        try {
            return mensajeRepository.findByChatIdChatOrderByFechaHoraMensajeAsc(chatId).stream()
                    .map(this::convertToDTO)
                    .collect(Collectors.toList());
        } catch (Exception e) {
            throw new MensajeValidationException("Error al obtener mensajes por chat: " + e.getMessage());
        }
    }

    @Override
    public List<MensajeDTO> getMensajesByUsuario(UUID usuarioId) {
        try {
            return mensajeRepository.findByUsuarioId(usuarioId).stream()
                    .map(this::convertToDTO)
                    .collect(Collectors.toList());
        } catch (Exception e) {
            throw new MensajeValidationException("Error al obtener mensajes por usuario: " + e.getMessage());
        }
    }

    private MensajeDTO convertToDTO(MensajeEntity mensaje) {
        MensajeDTO dto = new MensajeDTO();
        dto.setIdMensaje(mensaje.getIdMensaje());
        dto.setFechaHoraMensaje(mensaje.getFechaHoraMensaje());
        dto.setMensaje(mensaje.getMensaje());
        dto.setRemitente(mensaje.getRemitente().getIdUsuario());
        dto.setDestinatario(mensaje.getDestinatario().getIdUsuario());
        dto.setEstadoMensaje(mensaje.getEstadoMensaje());
        dto.setChat(mensaje.getChat().getIdChat());
        dto.setNombreRemitente(mensaje.getRemitente().getCorreoElectronico());
        dto.setNombreDestinatario(mensaje.getDestinatario().getCorreoElectronico());
        return dto;
    }
}