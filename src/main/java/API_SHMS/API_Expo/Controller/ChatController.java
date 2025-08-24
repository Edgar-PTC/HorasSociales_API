package API_SHMS.API_Expo.Controller;

import API_SHMS.API_Expo.Models.DTO.ChatDTO;
import API_SHMS.API_Expo.Services.Chat.ChatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/chats")
@CrossOrigin
public class ChatController {

    @Autowired
    private ChatService chatService;

    @GetMapping
    public ResponseEntity<List<ChatDTO>> getAllChats() {
        List<ChatDTO> chats = chatService.getAllChats();
        return ResponseEntity.ok(chats);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ChatDTO> getChatById(@PathVariable UUID id) {
        ChatDTO chat = chatService.getChatById(id);
        return ResponseEntity.ok(chat);
    }

    @PostMapping
    public ResponseEntity<ChatDTO> createChat(@RequestBody ChatDTO chatDTO) {
        ChatDTO createdChat = chatService.createChat(chatDTO);
        return ResponseEntity.ok(createdChat);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ChatDTO> updateChat(@PathVariable UUID id, @RequestBody ChatDTO chatDTO) {
        ChatDTO updatedChat = chatService.updateChat(id, chatDTO);
        return ResponseEntity.ok(updatedChat);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteChat(@PathVariable UUID id) {
        chatService.deleteChat(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<List<ChatDTO>> getChatsByUsuario(@PathVariable UUID usuarioId) {
        List<ChatDTO> chats = chatService.getChatsByUsuario(usuarioId);
        return ResponseEntity.ok(chats);
    }

    @GetMapping("/usuarios/{usuario1}/{usuario2}")
    public ResponseEntity<ChatDTO> getChatByUsuarios(@PathVariable UUID usuario1, @PathVariable UUID usuario2) {
        ChatDTO chat = chatService.getChatByUsuarios(usuario1, usuario2);
        return ResponseEntity.ok(chat);
    }
}
