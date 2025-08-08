package API_SHMS.API_Expo.Services;


import API_SHMS.API_Expo.Entity.Chat;
import API_SHMS.API_Expo.Exceptions.ChatException;
import API_SHMS.API_Expo.Models.DTO.ChatDTO;
import API_SHMS.API_Expo.Models.DTO.CreateChatRequest;
import API_SHMS.API_Expo.Models.DTO.UpdateChatRequest;
import API_SHMS.API_Expo.Repository.ChatRepository;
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
                .ifPresent(chat -> {
                    throw new ChatException("Ya existe un chat entre estos usuarios");
                });

        User usuario1 = (User) userRepository.findById(usuario1Id)
                .orElseThrow(() -> new ChatException("Usuario 1 no encontrado"));

        User usuario2 = (User) userRepository.findById(request.getUsuario2Id())
                .orElseThrow(() -> new ChatException("Usuario 2 no encontrado"));

        Chat chat = new Chat();
        chat.setUser1(usuario1);
        chat.setUser2(usuario2);
        chat.setFechaCreacion(LocalDateTime.now());
        chat.setActivo(true);

        Chat savedChat = chatRepository.save(chat);
        return convertToDTO(savedChat);
    }

    // READ
    @Transactional(readOnly = true)
    public ChatDTO getChatById(UUID chatId) {
        Chat chat = chatRepository.findById(chatId)
                .orElseThrow(() -> new ChatException("Chat no encontrado"));
        return convertToDTO(chat);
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
        Chat chat = chatRepository.findById(chatId)
                .orElseThrow(() -> new ChatException("Chat no encontrado"));

        if (request.getActivo() != null) {
            chat.setActivo(request.getActivo());
        }

        Chat updatedChat = chatRepository.save(chat);
        return convertToDTO(updatedChat);
    }

    // DELETE (soft delete)
    @Transactional
    public void deactivateChat(UUID chatId) {
        Chat chat = chatRepository.findById(chatId)
                .orElseThrow(() -> new ChatException("Chat no encontrado"));
        chat.setActivo(false);
        chatRepository.save(chat);
    }

    // UTIL
    private ChatDTO convertToDTO(Chat chat) {
        ChatDTO dto = new ChatDTO();
        dto.setId(chat.getId());
        dto.setUsuario1Id(UUID.fromString(chat.getUser1().getName()));
        dto.setUsuario1Nombre(chat.getUser1().getName());
        dto.setUsuario2Id(UUID.fromString(chat.getUser2().getName()));
        dto.setUsuario2Nombre(chat.getUser2().getName());
        dto.setFechaCreacion(chat.getFechaCreacion());
        dto.setActivo(chat.getActivo());
        return dto;
    }
}
