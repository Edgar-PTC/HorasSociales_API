package API_SHMS.API_Expo.Services;

import API_SHMS.API_Expo.Entities.ChatEntity;
import API_SHMS.API_Expo.Exceptions.Chats.ChatException;
import API_SHMS.API_Expo.Models.DTO.ChatDTO;
import API_SHMS.API_Expo.Models.DTO.CreateChatRequest;
import API_SHMS.API_Expo.Models.DTO.UpdateChatRequest;
import API_SHMS.API_Expo.Repositories.ChatRepository;
import lombok.RequiredArgsConstructor;
import org.apache.catalina.User;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ChatService {
    private final ChatRepository chatRepository;
    private final ChatRepository userRepository;

    // CREATE
    @Transactional
    public ChatDTO createChat(CreateChatRequest request, UUID usuario1Id) {
        if (usuario1Id.equals(request.getUsuario2Id())) {
            throw new ChatException("No puedes crear un chat contigo mismo");
        }

        // Verificar si ya existe un chat entre estos usuarios
        chatRepository.findChatBetweenUsers(usuario1Id, request.getUsuario2Id())
                .ifPresent(chatEntity -> {
                    throw new ChatException("Ya existe un chat entre estos usuarios");
                });

        User usuario1 = (User) userRepository.findById(usuario1Id)
                .orElseThrow(() -> new ChatException("Usuario 1 no encontrado"));

        User usuario2 = (User) userRepository.findById(request.getUsuario2Id())
                .orElseThrow(() -> new ChatException("Usuario 2 no encontrado"));

        ChatEntity chatEntity = new ChatEntity();
        chatEntity.setUser1(usuario1);
        chatEntity.setUser2(usuario2);
        chatEntity.setFechaCreacion(LocalDateTime.now());
        chatEntity.setActivo(true);

        ChatEntity savedChatEntity = chatRepository.save(chatEntity);
        return convertToDTO(savedChatEntity);
    }

    // READ
    @Transactional(readOnly = true)
    public ChatDTO getChatById(UUID chatId) {
        ChatEntity chatEntity = chatRepository.findById(chatId)
                .orElseThrow(() -> new ChatException("Chat no encontrado"));
        return convertToDTO(chatEntity);
    }

    @Transactional(readOnly = true)
    public List<ChatDTO> getActiveChatsByUser(UUID userId) {
        return chatRepository.findActiveChatsByUser(userId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<ChatDTO> getAllChatsByUser(UUID userId) {
        return chatRepository.findAllChatsByUser(userId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public Optional<ChatDTO> getChatBetweenUsers(UUID usuario1Id, UUID usuario2Id) {
        return chatRepository.findChatBetweenUsers(usuario1Id, usuario2Id)
                .map(this::convertToDTO);
    }

    // UPDATE
    @Transactional
    public ChatDTO updateChat(UUID chatId, UpdateChatRequest request) {
        ChatEntity chatEntity = chatRepository.findById(chatId)
                .orElseThrow(() -> new ChatException("Chat no encontrado"));

        if (request.getActivo() != null) {
            chatEntity.setActivo(request.getActivo());
        }

        ChatEntity updatedChatEntity = chatRepository.save(chatEntity);
        return convertToDTO(updatedChatEntity);
    }

    // DELETE (soft delete)
    @Transactional
    public void deactivateChat(UUID chatId) {
        ChatEntity chatEntity = chatRepository.findById(chatId)
                .orElseThrow(() -> new ChatException("Chat no encontrado"));
        chatEntity.setActivo(false);
        chatRepository.save(chatEntity);
    }

    // UTIL
    private ChatDTO convertToDTO(ChatEntity chatEntity) {
        ChatDTO dto = new ChatDTO();
        dto.setId(chatEntity.getId());
        dto.setUsuario1Id(UUID.fromString(chatEntity.getUser1().getName()));
        dto.setUsuario1Nombre(chatEntity.getUser1().getName());
        dto.setUsuario2Id(UUID.fromString(chatEntity.getUser2().getName()));
        dto.setUsuario2Nombre(chatEntity.getUser2().getName());
        dto.setFechaCreacion(chatEntity.getFechaCreacion());
        dto.setActivo(chatEntity.getActivo());
        return dto;
    }
}
