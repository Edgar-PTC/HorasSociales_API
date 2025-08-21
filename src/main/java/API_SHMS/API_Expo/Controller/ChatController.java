package API_SHMS.API_Expo.Controller;

import API_SHMS.API_Expo.Models.DTO.ChatDTO;
import API_SHMS.API_Expo.Models.DTO.CreateChatRequest;
import API_SHMS.API_Expo.Models.DTO.UpdateChatRequest;
import API_SHMS.API_Expo.Services.ChatService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/chats")
@RequiredArgsConstructor
public class ChatController {
    private final ChatService chatService;

    // POST - Crear nuevo chat
    @PostMapping
    public ResponseEntity<ChatDTO> createChat(
            @RequestBody CreateChatRequest request,
            @AuthenticationPrincipal UserDetails userDetails) {
        UUID usuario1Id = UUID.fromString(userDetails.getUsername());
        return ResponseEntity.ok(chatService.createChat(request, usuario1Id));
    }

    // GET - Obtener chat por ID
    @GetMapping("/{chatId}")
    public ResponseEntity<ChatDTO> getChat(@PathVariable UUID chatId) {
        return ResponseEntity.ok(chatService.getChatById(chatId));
    }

    // GET - Obtener chats activos del usuario
    @GetMapping("/activos")
    public ResponseEntity<List<ChatDTO>> getActiveChats(
            @AuthenticationPrincipal UserDetails userDetails) {
        UUID userId = UUID.fromString(userDetails.getUsername());
        return ResponseEntity.ok(chatService.getActiveChatsByUser(userId));
    }

    // GET - Obtener todos los chats del usuario (incluyendo inactivos)
    @GetMapping
    public ResponseEntity<List<ChatDTO>> getAllChats(
            @AuthenticationPrincipal UserDetails userDetails) {
        UUID userId = UUID.fromString(userDetails.getUsername());
        return ResponseEntity.ok(chatService.getAllChatsByUser(userId));
    }

    // GET - Buscar chat entre dos usuarios específicos
    @GetMapping("/buscar/{usuario2Id}")
    public ResponseEntity<ChatDTO> getChatBetweenUsers(
            @PathVariable UUID usuario2Id,
            @AuthenticationPrincipal UserDetails userDetails) {
        UUID usuario1Id = UUID.fromString(userDetails.getUsername());
        Optional<ChatDTO> chat = chatService.getChatBetweenUsers(usuario1Id, usuario2Id);
        return chat.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // PUT - Actualizar chat (ej. cambiar estado activo/inactivo)
    @PutMapping("/{chatId}")
    public ResponseEntity<ChatDTO> updateChat(
            @PathVariable UUID chatId,
            @RequestBody UpdateChatRequest request) {
        return ResponseEntity.ok(chatService.updateChat(chatId, request));
    }

    // DELETE - Desactivar chat (soft delete)
    @DeleteMapping("/{chatId}")
    public ResponseEntity<Void> deactivateChat(@PathVariable UUID chatId) {
        chatService.deactivateChat(chatId);
        return ResponseEntity.noContent().build();
    }
}
