package API_SHMS.API_Expo.Controller;

import API_SHMS.API_Expo.Entities.CalendarioEntity;
import API_SHMS.API_Expo.Models.DTO.CalendarioDTO;
import API_SHMS.API_Expo.Services.CalendarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/calendario")
public class CalendarioController {

    @Autowired
    private CalendarioService calendarioService;

    @GetMapping
    public List<CalendarioEntity> listar() {
        return calendarioService.listar();
    }

    @GetMapping("/{id}")
    public CalendarioEntity obtener(@PathVariable UUID id) {
        return calendarioService.obtenerPorId(id);
    }

    @PostMapping
    public CalendarioEntity crear(@RequestBody CalendarioDTO dto) {
        return calendarioService.crear(dto);
    }

    @PutMapping("/{id}")
    public CalendarioEntity actualizar(@PathVariable UUID id, @RequestBody CalendarioDTO dto) {
        return calendarioService.actualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable UUID id) {
        calendarioService.eliminar(id);
    }
}