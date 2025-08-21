package API_SHMS.API_Expo.Controller;

import API_SHMS.API_Expo.Entities.TableroEntity;
import API_SHMS.API_Expo.Models.DTO.TableroDTO;
import API_SHMS.API_Expo.Services.TableroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/tablero")
public class TableroController {

    @Autowired
    private TableroService tableroService;

    @GetMapping
    public List<TableroEntity> listar() {
        return tableroService.listar();
    }

    @GetMapping("/{id}")
    public TableroEntity obtener(@PathVariable UUID id) {
        return tableroService.obtenerPorId(id);
    }

    @PostMapping
    public TableroEntity crear(@RequestBody TableroDTO dto) {
        return tableroService.crear(dto);
    }

    @PutMapping("/{id}")
    public TableroEntity actualizar(@PathVariable UUID id, @RequestBody TableroDTO dto) {
        return tableroService.actualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable UUID id) {
        tableroService.eliminar(id);
    }
}
