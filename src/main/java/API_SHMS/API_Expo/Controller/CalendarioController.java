package API_SHMS.API_Expo.Controller;

import API_SHMS.API_Expo.Entities.CalendarioEntity;
import API_SHMS.API_Expo.Models.DTO.CalendarioDTO;
import API_SHMS.API_Expo.Models.DTO.EstudiantesDTO;
import API_SHMS.API_Expo.Services.CalendarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/apiCalendario")
@CrossOrigin
public class CalendarioController {

    @Autowired
    private CalendarioService service;

    @GetMapping("/getAllCalendario")
    public ResponseEntity<Page<CalendarioDTO>> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size
    ){
        if (size <= 0 || size > 50) {
            ResponseEntity.badRequest().body(Map.of(
                    "status", "cancel",
                    "message", "La paginacion no puede ser mayor de 50 ni menor que 1"
            ));
            return ResponseEntity.ok(null);
        }
        Page<CalendarioDTO> respuesta = service.getAllCalendario(page, size);
        if (respuesta == null){
            ResponseEntity.badRequest().body(Map.of(
                    "status", "error al obtener los estudiantes"
            ));
        }
        return ResponseEntity.ok(respuesta);
    }

    @GetMapping("/getById/{id}")
    public CalendarioDTO buscarCalendario(@PathVariable UUID id) {
        return service.getById(id);
    }

    @GetMapping("/getByEstudiante/{codigo}")
    public ResponseEntity<Page<CalendarioDTO>> buscarPorEstudiante(
            @PathVariable Integer codigo,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size
    ){
        if (size <= 0 || size > 50) {
            ResponseEntity.badRequest().body(Map.of(
                    "status", "cancel",
                    "message", "La paginacion no puede ser mayor de 50 ni menor que 1"
            ));
            return ResponseEntity.ok(null);
        }
        Page<CalendarioDTO> respuesta = service.getAllByEstudiante(codigo, page, size);
        if (respuesta == null){
            ResponseEntity.badRequest().body(Map.of(
                    "status", "error al obtener los estudiantes"
            ));
        }
        return ResponseEntity.ok(respuesta);
    }

    @PostMapping("/postCalendario")
    public ResponseEntity<?> crearCalendario(@RequestBody CalendarioDTO dto) {
        try{
            CalendarioDTO respuesta = service.crear(dto);
            if (respuesta == null){
                return ResponseEntity.badRequest().body(Map.of(
                        "status", "Insercion fallida",
                        "errorType", "VALIDATION_ERROR",
                        "message", "Los datos no se pudieron insertar"
                ));
            }
            return ResponseEntity.ok(Map.of(
                    "status", "success",
                    "data", respuesta
            ));
        }catch(Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of(
                    "status", "error",
                    "message", "Error no controlado al intentar agregar un nuevo Calendario",
                    "detail", e.toString(),
                    "stackTrace", Arrays.toString(e.getStackTrace())
            ));
        }
    }

    @PutMapping("/putCalendario/{id}")
    public ResponseEntity<?> actualizarCalendario(@PathVariable UUID id, @RequestBody CalendarioDTO dto) {
        try{
            CalendarioDTO respuesta = service.actualizar(id, dto);
            if (respuesta == null){
                return ResponseEntity.badRequest().body(Map.of(
                        "status", "Insercion fallida",
                        "errorType", "VALIDATION_ERROR",
                        "message", "Los datos no se pudieron insertar"
                ));
            }
            return ResponseEntity.ok(Map.of(
                    "status", "success",
                    "data", respuesta
            ));
        }catch(Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of(
                    "status", "error",
                    "message", "Error no controlado al intentar actualizar un Calendario",
                    "detail", e.toString(),
                    "stackTrace", Arrays.toString(e.getStackTrace())
            ));
        }
    }

    @DeleteMapping("/deleteCalendario/{id}")
    public ResponseEntity<?> eliminarCalendario(@PathVariable UUID id) {
        try{
            CalendarioDTO respuesta = service.eliminar(id);
            if (respuesta == null){
                return ResponseEntity.badRequest().body(Map.of(
                        "status", "Insercion fallida",
                        "errorType", "VALIDATION_ERROR",
                        "message", "Los datos no se pudieron insertar"
                ));
            }
            return ResponseEntity.ok(Map.of(
                    "status", "success",
                    "data", respuesta
            ));
        }catch(Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of(
                    "status", "error",
                    "message", "Error no controlado al intentar eliminar un Calendario",
                    "detail", e.toString(),
                    "stackTrace", Arrays.toString(e.getStackTrace())
            ));
        }
    }
}