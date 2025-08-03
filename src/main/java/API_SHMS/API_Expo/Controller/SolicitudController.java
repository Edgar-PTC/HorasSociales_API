package API_SHMS.API_Expo.Controller;

import API_SHMS.API_Expo.Models.DTO.SolicitudDTO;
import API_SHMS.API_Expo.Services.SolicitudService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/solicitudes")
public class SolicitudController {
    @Autowired
    private SolicitudService service;

    @GetMapping
    public ResponseEntity<List<SolicitudDTO>> getAllSolicitudes() {
        return ResponseEntity.ok(service.getAllSolicitudes());
    }

    @PostMapping
    public ResponseEntity<SolicitudDTO> createSolicitud(@RequestBody SolicitudDTO dto) {
        return new ResponseEntity<>(service.createSolicitud(dto), HttpStatus.CREATED);
    }
}
