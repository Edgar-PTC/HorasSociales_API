package API_SHMS.API_Expo.Controller;

import API_SHMS.API_Expo.Models.DTO.ServicioVigenteDTO;
import API_SHMS.API_Expo.Services.ServicioVigenteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/servicios-vigentes")
public class ServicioVigenteController {
    @Autowired
    private ServicioVigenteService service;

    @GetMapping
    public ResponseEntity<List<ServicioVigenteDTO>> getAllServiciosVigentes() {
        return ResponseEntity.ok(service.getAllServiciosVigentes());
    }

    @PostMapping
    public ResponseEntity<ServicioVigenteDTO> createServicioVigente(@RequestBody ServicioVigenteDTO dto) {
        return new ResponseEntity<>(service.createServicioVigente(dto), HttpStatus.CREATED);
    }
}
