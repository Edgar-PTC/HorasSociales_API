package API_SHMS.API_Expo.Controller;

import API_SHMS.API_Expo.Models.DTO.MessageDTO;
import API_SHMS.API_Expo.Models.DTO.SendMessageRequest;
import API_SHMS.API_Expo.Models.DTO.UpdateMessageRequest;
import API_SHMS.API_Expo.Services.MessageService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/messages")
@RequiredArgsConstructor
public class MessageController {
    private final MessageService messageService;

    // POST - Enviar mensaje
    @PostMapping
    public ResponseEntity<MessageDTO> sendMessage(
            @Valid @RequestBody SendMessageRequest request,
            @AuthenticationPrincipal UserDetails userDetails) {
        UUID senderId = UUID.fromString(userDetails.getUsername());
        return ResponseEntity.ok(messageService.sendMessage(request, senderId));
    }

    // GET - Obtener mensaje por ID
    @GetMapping("/{messageId}")
    public ResponseEntity<MessageDTO> getMessage(@PathVariable UUID messageId) {
        return ResponseEntity.ok(messageService.getMessageById(messageId));
    }

    // GET - Obtener mensajes enviados por el usuario actual
    @GetMapping("/sent")
    public ResponseEntity<List<MessageDTO>> getSentMessages(
            @AuthenticationPrincipal UserDetails userDetails) {
        UUID senderId = UUID.fromString(userDetails.getUsername());
        return ResponseEntity.ok(messageService.getMessagesBySender(senderId));
    }

    // GET - Obtener mensajes recibidos por el usuario actual
    @GetMapping("/received")
    public ResponseEntity<List<MessageDTO>> getReceivedMessages(
            @AuthenticationPrincipal UserDetails userDetails) {
        UUID recipientId = UUID.fromString(userDetails.getUsername());
        return ResponseEntity.ok(messageService.getMessagesByRecipient(recipientId));
    }

    // GET - Obtener conversación entre dos usuarios
    @GetMapping("/conversation/{otherUserId}")
    public ResponseEntity<List<MessageDTO>> getConversation(
            @PathVariable UUID otherUserId,
            @AuthenticationPrincipal UserDetails userDetails) {
        UUID currentUserId = UUID.fromString(userDetails.getUsername());
        return ResponseEntity.ok(messageService.getConversation(currentUserId, otherUserId));
    }

    // PUT - Actualizar mensaje
    @PutMapping("/{messageId}")
    public ResponseEntity<MessageDTO> updateMessage(
            @PathVariable UUID messageId,
            @Valid @RequestBody UpdateMessageRequest request) {
        return ResponseEntity.ok(messageService.updateMessage(messageId, request));
    }

    // PUT - Marcar mensajes como leídos
    @PutMapping("/mark-as-read/{senderId}")
    public ResponseEntity<Void> markMessagesAsRead(
            @PathVariable UUID senderId,
            @AuthenticationPrincipal UserDetails userDetails) {
        UUID recipientId = UUID.fromString(userDetails.getUsername());
        messageService.markMessagesAsRead(recipientId, senderId);
        return ResponseEntity.ok().build();
    }

    // DELETE - Eliminar mensaje
    @DeleteMapping("/{messageId}")
    public ResponseEntity<Void> deleteMessage(@PathVariable UUID messageId) {
        messageService.deleteMessage(messageId);
        return ResponseEntity.noContent().build();
    }
}