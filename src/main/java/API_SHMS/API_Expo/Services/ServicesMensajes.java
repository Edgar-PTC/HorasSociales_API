package API_SHMS.API_Expo.Services;

import API_SHMS.API_Expo.Entity.Message;
import API_SHMS.API_Expo.Exceptions.MessageException;
import API_SHMS.API_Expo.Models.DTO.DTOMensajes;
import API_SHMS.API_Expo.Models.DTO.SendMessageRequest;
import API_SHMS.API_Expo.Repository.MessageRepository;
import lombok.RequiredArgsConstructor;
import org.apache.catalina.User;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ServicesMensajes {
    private final MessageRepository messageRepository;
    private final MessageRepository userRepository;

    @Transactional
    public DTOMensajes sendMessage(SendMessageRequest request, UUID senderId) {
        User sender = (User) userRepository.findById(senderId)
                .orElseThrow(() -> new MessageException("Sender not found"));

        User recipient = (User) userRepository.findById(request.getRecipientId())
                .orElseThrow(() -> new MessageException("Recipient not found"));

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

    @Transactional
    public void markAsRead(UUID messageId, UUID userId) {
        Message message = messageRepository.findById(messageId)
                .orElseThrow(() -> new MessageException("Message not found"));

        if (!message.getRecipient().getName().equals(userId)) {
            throw new MessageException("Unauthorized to mark this message as read");
        }

        message.setStatus(1); // read
        messageRepository.save(message);
    }

    private DTOMensajes convertToDTO(Message message) {
        DTOMensajes dto = new DTOMensajes();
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
