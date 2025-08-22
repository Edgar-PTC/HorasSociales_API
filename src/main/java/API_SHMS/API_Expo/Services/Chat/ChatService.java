package API_SHMS.API_Expo.Services.Chat;

import API_SHMS.API_Expo.Models.DTO.ChatDTO;

import java.util.List;
import java.util.UUID;

public interface ChatService {
    List<ChatDTO> getAllChats();
    ChatDTO getChatById(UUID id);
    ChatDTO createChat(ChatDTO chatDTO);
    ChatDTO updateChat(UUID id, ChatDTO chatDTO);
    void deleteChat(UUID id);
    List<ChatDTO> getChatsByUsuario(UUID usuarioId);
    ChatDTO getChatByUsuarios(UUID usuario1, UUID usuario2);
}
