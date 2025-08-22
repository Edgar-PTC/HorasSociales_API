package API_SHMS.API_Expo.Services.Mensaje;

import API_SHMS.API_Expo.Models.DTO.MensajeDTO;

import java.util.List;
import java.util.UUID;

public interface MensajeService {
    List<MensajeDTO> getAllMensajes();
    MensajeDTO getMensajeById(UUID id);
    MensajeDTO createMensaje(MensajeDTO mensajeDTO);
    MensajeDTO updateMensaje(UUID id, MensajeDTO mensajeDTO);
    void deleteMensaje(UUID id);
    List<MensajeDTO> getMensajesByChat(UUID chatId);
    List<MensajeDTO> getMensajesByUsuario(UUID usuarioId);
}
