package API_SHMS.API_Expo.Controller;

import API_SHMS.API_Expo.Models.DTO.DTOMensajes;
import API_SHMS.API_Expo.Models.DTO.MessageStatusUpdateDTO;
import API_SHMS.API_Expo.Models.DTO.SendMessageRequest;
import API_SHMS.API_Expo.Services.ServicesMensajes;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

public class ControllerMensajes {

    @RestController
    @RequestMapping("/api/messages")
    @RequiredArgsConstructor
    public class MessageController {
        private final ServicesMensajes messageService;

        @PostMapping
        public ResponseEntity<DTOMensajes> sendMessage(
                @RequestBody SendMessageRequest request,
                @AuthenticationPrincipal UserDetails userDetails) {
            UUID senderId = UUID.fromString(userDetails.getUsername());
            DTOMensajes message = messageService.sendMessage(request, senderId);
            return ResponseEntity.ok(message);
        }

        @PutMapping("/{messageId}/read")
        public ResponseEntity<Void> markAsRead(
                @PathVariable UUID messageId,
                @AuthenticationPrincipal UserDetails userDetails) {
            UUID userId = UUID.fromString(userDetails.getUsername());
            messageService.markAsRead(messageId, userId);
            return ResponseEntity.ok().build();
        }
    }
}
