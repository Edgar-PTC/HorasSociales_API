package API_SHMS.API_Expo.Services;

import API_SHMS.API_Expo.Entities.MessageEntity;
import API_SHMS.API_Expo.Exceptions.Message.ResourceNotFoundException;
import API_SHMS.API_Expo.Models.DTO.MessageDTO;
import API_SHMS.API_Expo.Models.DTO.SendMessageRequest;
import API_SHMS.API_Expo.Models.DTO.UpdateMessageRequest;
import API_SHMS.API_Expo.Repositories.MessageRepository;
import lombok.RequiredArgsConstructor;
import org.apache.catalina.User;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MessageService {
    private final MessageRepository messageRepository;
    private final MessageRepository userRepository;

    // CREATE
    @Transactional
    public MessageDTO sendMessage(SendMessageRequest request, UUID senderId) {
        User sender = (User) userRepository.findById(senderId)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario remitente no encontrado"));

        User recipient = (User) userRepository.findById(request.getRecipientId())
                .orElseThrow(() -> new ResourceNotFoundException("Usuario destinatario no encontrado"));

        MessageEntity messageEntity = new MessageEntity();
        messageEntity.setContent(request.getContent());
        messageEntity.setImageUrl(request.getImageUrl());
        messageEntity.setSender(sender);
        messageEntity.setRecipient(recipient);
        messageEntity.setTimestamp(LocalDateTime.now());
        messageEntity.setStatus(0); // unread

        MessageEntity savedMessageEntity = messageRepository.save(messageEntity);
        return convertToDTO(savedMessageEntity);
    }

    // READ
    @Transactional(readOnly = true)
    public MessageDTO getMessageById(UUID messageId) {
        MessageEntity messageEntity = messageRepository.findById(messageId)
                .orElseThrow(() -> new ResourceNotFoundException("Mensaje no encontrado"));
        return convertToDTO(messageEntity);
    }

    @Transactional(readOnly = true)
    public List<MessageDTO> getMessagesBySender(UUID senderId) {
        return messageRepository.findBySenderId(senderId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<MessageDTO> getMessagesByRecipient(UUID recipientId) {
        return messageRepository.findByRecipientId(recipientId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<MessageDTO> getConversation(UUID user1Id, UUID user2Id) {
        return messageRepository.findConversation(user1Id, user2Id).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    // UPDATE
    @Transactional
    public MessageDTO updateMessage(UUID messageId, UpdateMessageRequest request) {
        MessageEntity messageEntity = messageRepository.findById(messageId)
                .orElseThrow(() -> new ResourceNotFoundException("Mensaje no encontrado"));

        if (request.getContent() != null) {
            messageEntity.setContent(request.getContent());
        }
        if (request.getClass() != null) {
            messageEntity.setImageUrl(String.valueOf(request.getClass()));
        }
        if (request.getClass() != null) {
            messageEntity.setStatus(request.getClass().getModifiers());
        }

        MessageEntity updatedMessageEntity = messageRepository.save(messageEntity);
        return convertToDTO(updatedMessageEntity);
    }

    @Transactional
    public void markMessagesAsRead(UUID recipientId, UUID senderId) {
        List<MessageEntity> unreadMessageEntities = messageRepository.findUnreadMessages(recipientId);
        unreadMessageEntities.stream()
                .filter(m -> m.getSender().getName().equals(senderId))
                .forEach(m -> m.setStatus(1));
        messageRepository.saveAll(unreadMessageEntities);
    }

    // DELETE
    @Transactional
    public void deleteMessage(UUID messageId) {
        if (!messageRepository.existsById(messageId)) {
            throw new ResourceNotFoundException("Mensaje no encontrado");
        }
        messageRepository.deleteById(messageId);
    }

    // UTIL
    private MessageDTO convertToDTO(MessageEntity messageEntity) {
        MessageDTO dto = new MessageDTO();
        dto.setId(messageEntity.getId());
        dto.setTimestamp(messageEntity.getTimestamp());
        dto.setContent(messageEntity.getContent());
        dto.setImageUrl(messageEntity.getImageUrl());
        dto.setSenderId(UUID.fromString(messageEntity.getSender().getName()));
        dto.setRecipientId(UUID.fromString(messageEntity.getRecipient().getName()));
        dto.setStatus(messageEntity.getStatus());
        return dto;
    }
}