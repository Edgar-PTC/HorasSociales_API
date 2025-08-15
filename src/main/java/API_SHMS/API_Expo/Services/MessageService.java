package API_SHMS.API_Expo.Services;

import API_SHMS.API_Expo.Entity.Message;
import API_SHMS.API_Expo.Exceptions.ResourceNotFoundException;
import API_SHMS.API_Expo.Models.DTO.MessageDTO;
import API_SHMS.API_Expo.Models.DTO.SendMessageRequest;
import API_SHMS.API_Expo.Models.DTO.UpdateMessageRequest;
import API_SHMS.API_Expo.Repository.MessageRepository;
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

        Message message = new Message();
        message.setContent(request.getContent());
        message.setImageUrl(request.getImageUrl());
        message.setSender(sender);
        message.setRecipient(recipient);
        message.setTimestamp(LocalDateTime.now());
        message.setStatus(0); // unread

        Message savedMessage = messageRepository.save(message);
        return convertToDTO(savedMessage);
    }

    // READ
    @Transactional(readOnly = true)
    public MessageDTO getMessageById(UUID messageId) {
        Message message = messageRepository.findById(messageId)
                .orElseThrow(() -> new ResourceNotFoundException("Mensaje no encontrado"));
        return convertToDTO(message);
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
        Message message = messageRepository.findById(messageId)
                .orElseThrow(() -> new ResourceNotFoundException("Mensaje no encontrado"));

        if (request.getContent() != null) {
            message.setContent(request.getContent());
        }
        if (request.getClass() != null) {
            message.setImageUrl(String.valueOf(request.getClass()));
        }
        if (request.getClass() != null) {
            message.setStatus(request.getClass().getModifiers());
        }

        Message updatedMessage = messageRepository.save(message);
        return convertToDTO(updatedMessage);
    }

    @Transactional
    public void markMessagesAsRead(UUID recipientId, UUID senderId) {
        List<Message> unreadMessages = messageRepository.findUnreadMessages(recipientId);
        unreadMessages.stream()
                .filter(m -> m.getSender().getName().equals(senderId))
                .forEach(m -> m.setStatus(1));
        messageRepository.saveAll(unreadMessages);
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
    private MessageDTO convertToDTO(Message message) {
        MessageDTO dto = new MessageDTO();
        dto.setId(message.getId());
        dto.setTimestamp(message.getTimestamp());
        dto.setContent(message.getContent());
        dto.setImageUrl(message.getImageUrl());
        dto.setSenderId(UUID.fromString(message.getSender().getName()));
        dto.setRecipientId(UUID.fromString(message.getRecipient().getName()));
        dto.setStatus(message.getStatus());
        return dto;
    }
}