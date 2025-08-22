package API_SHMS.API_Expo.Services.Chat;


import API_SHMS.API_Expo.Entities.ChatEntity;
import API_SHMS.API_Expo.Entities.UsuariosEntity;
import API_SHMS.API_Expo.Exceptions.Chats.ChatNotFoundException;
import API_SHMS.API_Expo.Exceptions.Chats.ChatValidationException;
import API_SHMS.API_Expo.Models.DTO.ChatDTO;
import API_SHMS.API_Expo.Repositories.ChatRepository;
import API_SHMS.API_Expo.Repositories.UsuariosRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class ChatServiceImpl implements ChatService {

    @Autowired
    private ChatRepository chatRepository;

    @Autowired
    private UsuariosRepository usuarioRepository;

    @Override
    public List<ChatDTO> getAllChats() {
        return chatRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public ChatDTO getChatById(UUID id) {
        ChatEntity chat = chatRepository.findById(id)
                .orElseThrow(() -> new ChatNotFoundException(id));
        return convertToDTO(chat);
    }

    @Override
    public ChatDTO createChat(ChatDTO chatDTO) {
        try {
            ChatEntity chat = new ChatEntity();
            UsuariosEntity usuario1 = usuarioRepository.findById(chatDTO.getUsuario1())
                    .orElseThrow(() -> new RuntimeException("Usuario 1 no encontrado"));
            UsuariosEntity usuario2 = usuarioRepository.findById(chatDTO.getUsuario2())
                    .orElseThrow(() -> new RuntimeException("Usuario 2 no encontrado"));

            chat.setUsuario1(usuario1);
            chat.setUsuario2(usuario2);
            chat.setEstadoChat(chatDTO.getEstadoChat());

            ChatEntity savedChat = chatRepository.save(chat);
            return convertToDTO(savedChat);
        } catch (Exception e) {
            throw new ChatValidationException("Error al crear el chat: " + e.getMessage());
        }
    }

    @Override
    public ChatDTO updateChat(UUID id, ChatDTO chatDTO) {
        ChatEntity chat = chatRepository.findById(id)
                .orElseThrow(() -> new ChatNotFoundException(id));

        try {
            if (chatDTO.getUsuario1() != null) {
                UsuariosEntity usuario1 = usuarioRepository.findById(chatDTO.getUsuario1())
                        .orElseThrow(() -> new RuntimeException("Usuario 1 no encontrado"));
                chat.setUsuario1(usuario1);
            }

            if (chatDTO.getUsuario2() != null) {
                UsuariosEntity usuario2 = usuarioRepository.findById(chatDTO.getUsuario2())
                        .orElseThrow(() -> new RuntimeException("Usuario 2 no encontrado"));
                chat.setUsuario2(usuario2);
            }

            if (chatDTO.getEstadoChat() != null) {
                chat.setEstadoChat(chatDTO.getEstadoChat());
            }

            ChatEntity updatedChat = chatRepository.save(chat);
            return convertToDTO(updatedChat);
        } catch (Exception e) {
            throw new ChatValidationException("Error al actualizar el chat: " + e.getMessage());
        }
    }

    @Override
    public void deleteChat(UUID id) {
        if (!chatRepository.existsById(id)) {
            throw new ChatNotFoundException(id);
        }
        try {
            chatRepository.deleteById(id);
        } catch (Exception e) {
            throw new ChatValidationException("Error al eliminar el chat: " + e.getMessage());
        }
    }

    @Override
    public List<ChatDTO> getChatsByUsuario(UUID usuarioId) {
        try {
            return chatRepository.findByUsuarioId(usuarioId).stream()
                    .map(this::convertToDTO)
                    .collect(Collectors.toList());
        } catch (Exception e) {
            throw new ChatValidationException("Error al obtener chats por usuario: " + e.getMessage());
        }
    }

    @Override
    public ChatDTO getChatByUsuarios(UUID usuario1, UUID usuario2) {
        ChatEntity chat = chatRepository.findByUsuarios(usuario1, usuario2)
                .orElseThrow(() -> new ChatNotFoundException(UUID.fromString("Chat no encontrado entre usuarios: " + usuario1 + " y " + usuario2)));
        return convertToDTO(chat);
    }

    private ChatDTO convertToDTO(ChatEntity chat) {
        ChatDTO dto = new ChatDTO();
        dto.setIdChat(chat.getIdChat());
        dto.setUsuario1(chat.getUsuario1().getIdUsuario());
        dto.setUsuario2(chat.getUsuario2().getIdUsuario());
        dto.setEstadoChat(chat.getEstadoChat());
        dto.setNombreUsuario1(chat.getUsuario1().getCorreoElectronico());
        dto.setNombreUsuario2(chat.getUsuario2().getCorreoElectronico());
        return dto;
    }
}
