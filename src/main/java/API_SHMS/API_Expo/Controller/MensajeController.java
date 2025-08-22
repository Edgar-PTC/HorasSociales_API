package API_SHMS.API_Expo.Controller;

import API_SHMS.API_Expo.Models.DTO.MensajeDTO;
import API_SHMS.API_Expo.Services.Mensaje.MensajeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/mensajes")
public class MensajeController {

    @Autowired
    private MensajeService mensajeService;

    @GetMapping
    public ResponseEntity<List<MensajeDTO>> getAllMensajes() {
        List<MensajeDTO> mensajes = mensajeService.getAllMensajes();
        return ResponseEntity.ok(mensajes);
    }

    @GetMapping("/{id}")
    public ResponseEntity<MensajeDTO> getMensajeById(@PathVariable UUID id) {
        MensajeDTO mensaje = mensajeService.getMensajeById(id);
        return ResponseEntity.ok(mensaje);
    }

    @PostMapping
    public ResponseEntity<MensajeDTO> createMensaje(@RequestBody MensajeDTO mensajeDTO) {
        MensajeDTO createdMensaje = mensajeService.createMensaje(mensajeDTO);
        return ResponseEntity.ok(createdMensaje);
    }

    @PutMapping("/{id}")
    public ResponseEntity<MensajeDTO> updateMensaje(@PathVariable UUID id, @RequestBody MensajeDTO mensajeDTO) {
        MensajeDTO updatedMensaje = mensajeService.updateMensaje(id, mensajeDTO);
        return ResponseEntity.ok(updatedMensaje);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMensaje(@PathVariable UUID id) {
        mensajeService.deleteMensaje(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/chat/{chatId}")
    public ResponseEntity<List<MensajeDTO>> getMensajesByChat(@PathVariable UUID chatId) {
        List<MensajeDTO> mensajes = mensajeService.getMensajesByChat(chatId);
        return ResponseEntity.ok(mensajes);
    }

    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<List<MensajeDTO>> getMensajesByUsuario(@PathVariable UUID usuarioId) {
        List<MensajeDTO> mensajes = mensajeService.getMensajesByUsuario(usuarioId);
        return ResponseEntity.ok(mensajes);
    }
}