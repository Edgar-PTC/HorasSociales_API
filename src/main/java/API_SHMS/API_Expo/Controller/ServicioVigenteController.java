package API_SHMS.API_Expo.Controller;


import API_SHMS.API_Expo.Models.DTO.ServicioVigenteDTO;
import API_SHMS.API_Expo.Services.ServicioVigenteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/servicios-vigentes")
public class ServicioVigenteController {

    @Autowired
    private ServicioVigenteService service;

    @GetMapping
    public ResponseEntity<List<ServicioVigenteDTO>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ServicioVigenteDTO> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @PostMapping
    public ResponseEntity<ServicioVigenteDTO> create(@RequestBody ServicioVigenteDTO dto) {
        return ResponseEntity.ok(service.create(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ServicioVigenteDTO> update(
            @PathVariable UUID id, @RequestBody ServicioVigenteDTO dto) {
        return ResponseEntity.ok(service.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}