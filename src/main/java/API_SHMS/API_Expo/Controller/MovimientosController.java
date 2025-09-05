package API_SHMS.API_Expo.Controller;

import API_SHMS.API_Expo.Models.DTO.MovimientosDTO;
import API_SHMS.API_Expo.Services.MovimientosService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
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

    @PostMapping("/postMovimiento")
    private ResponseEntity<?> agregarABitacora(@Valid @RequestBody MovimientosDTO json, HttpServletRequest request){
        try {
            MovimientosDTO respuesta = service.CrearMovimiento(json);
            if (respuesta == null){
                return ResponseEntity.badRequest().body(Map.of(
                        "status", "Actualizacion Fallida",
                        "errorType", "VALIDATION_ERROR",
                        "message", "La bitacora no se pudo agregar de forma correcta"
                ));
            }
            return ResponseEntity.ok(Map.of(
                    "status", "success",
                    "data", respuesta
            ));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of(
                    "status", "error",
                    "message", "Error no controlado al intentar agregar la informacion de la bitacora",
                    "", e.toString(),
                    "stackTrace", Arrays.toString(e.getStackTrace())
            ));
        }
    }
}