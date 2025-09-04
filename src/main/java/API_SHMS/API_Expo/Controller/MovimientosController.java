package API_SHMS.API_Expo.Controller;

import API_SHMS.API_Expo.Models.DTO.MovimientosDTO;
import API_SHMS.API_Expo.Services.MovimientosService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Map;
import java.util.UUID;

@Controller
@RequestMapping("/apiMovimientos")
public class MovimientosController {

    @Autowired
    private MovimientosService service;

    @GetMapping("/getAllPage")
    private ResponseEntity<Page<MovimientosDTO>> GetAllMovimientos(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ){
        if (size <= 0 || size > 50) {
            ResponseEntity.badRequest().body(Map.of(
                    "status", "cancel",
                    "message", "La paginacion no puede ser mayor de 50 ni menor que 1"
            ));
            return ResponseEntity.ok(null);
        }
        Page<MovimientosDTO> respuesta = service.getAllMovimientos(page, size);
        if (respuesta == null){
            ResponseEntity.badRequest().body(Map.of(
                    "status", "error al obtener los movimientos"
            ));
        }
        return ResponseEntity.ok(respuesta);
    }

    @GetMapping("/getById/{id}")
    private MovimientosDTO buscarMovimiento(@PathVariable UUID id){
        return service.MovimientoById(id);
    }
}