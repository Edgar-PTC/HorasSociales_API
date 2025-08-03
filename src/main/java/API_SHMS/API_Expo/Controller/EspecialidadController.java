package API_SHMS.API_Expo.Controller;

import API_SHMS.API_Expo.Models.DTO.EspecialidadDTO;
import API_SHMS.API_Expo.Services.EspecialidadService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/especialidades")
public class EspecialidadController {
    @Autowired
    private EspecialidadService service;

    @GetMapping
    public ResponseEntity<List<EspecialidadDTO>> getAllEspecialidades() {
        return ResponseEntity.ok(service.getAllEspecialidades());
    }

    @PostMapping
    public ResponseEntity<EspecialidadDTO> createEspecialidad(@RequestBody EspecialidadDTO dto) {
        return new ResponseEntity<>(service.createEspecialidad(dto), HttpStatus.CREATED);
    }
}
