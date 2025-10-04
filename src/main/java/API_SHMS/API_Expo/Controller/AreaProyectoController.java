package API_SHMS.API_Expo.Controller;

import API_SHMS.API_Expo.Exceptions.AreasProyectos.ExceptionErrorAlObtenerAreasProyectos;
import API_SHMS.API_Expo.Models.DTO.AreaProyectoDTO;
import API_SHMS.API_Expo.Services.AreaProyectoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/apiAreasProyectos")
public class AreaProyectoController {
    @Autowired
    private AreaProyectoService service;

    @GetMapping("/getAreasProyectos")
    public ResponseEntity<Page<AreaProyectoDTO>> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size
    ) {
        if (size <= 0 || size > 50){
            ResponseEntity.badRequest().body(Map.of(
                    "status", "cancel",
                    "message", "La paginacion no puede ser mayor de 50 ni menor que 1"
            ));
            return ResponseEntity.ok(null);
        }
        Page<AreaProyectoDTO> respuesta = service.getAll(page, size);
        if (respuesta == null){
            throw new ExceptionErrorAlObtenerAreasProyectos("No se pudieron obtener las especialidades");
        }
        return ResponseEntity.ok(respuesta);
    }

    @GetMapping("/cargarAreasProyectos")
    private List<AreaProyectoDTO> cargarAreasProyectos(){
        return service.cargarAreasProyectos();
    }

    @GetMapping("/getbyIDAreasProyectos/{id}")
    public ResponseEntity<?> getById(@PathVariable Integer id) {
        try {
            AreaProyectoDTO respuesta = service.getById(id);
            if (respuesta == null){
                return ResponseEntity.badRequest().body(Map.of(
                        "status", "failed"
                ));
            }
            return ResponseEntity.ok(Map.of(
                    "status", "success",
                    "data", respuesta
            ));
        }catch (Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of(
                    "status", "error",
                    "message", "Error al intentar encontrar una Especialidad",
                    "detail", e.toString(),
                    "stackTrace", Arrays.toString(e.getStackTrace())
            ));
        }
    }

    @PostMapping("/postAreasProyectos")
    public ResponseEntity<?> createEspecidalidad(@Valid @RequestBody AreaProyectoDTO json) {
        try {
            AreaProyectoDTO respuesta = service.create(json);
            if (respuesta == null){
                return ResponseEntity.badRequest().body(Map.of(
                        "status", "Insercion Fallida",
                        "errorType", "VALIDATION_ERROR",
                        "message", "Los datos no se pudieron insertar"
                ));
            }
            return ResponseEntity.ok(Map.of(
                    "status", "success",
                    "data", respuesta
            ));
        }catch (Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of(
                    "status", "error",
                    "message", "Error al intentar agregar una nueva Especialidad",
                    "detail", e.toString(),
                    "stackTrace", Arrays.toString(e.getStackTrace())
            ));
        }
    }

    @PutMapping("/putAreasProyectos/{id}")
    public ResponseEntity<?> updateEspecialidad(@PathVariable Integer id, @RequestBody AreaProyectoDTO dto) {
        try {
            AreaProyectoDTO respuesta = service.update(id, dto);
            if (respuesta == null){
                return ResponseEntity.badRequest().body(Map.of(
                        "status", "Insercion Fallida",
                        "errorType", "VALIDATION_ERROR",
                        "message", "Los datos no se pudieron actualizar"
                ));
            }
            return ResponseEntity.ok(Map.of(
                    "status", "success",
                    "data", respuesta
            ));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of(
                    "status", "error",
                    "message", "Error al intentar actualizar una Especialidad",
                    "detail", e.toString(),
                    "stackTrace", Arrays.toString(e.getStackTrace())
            ));
        }
    }

    @DeleteMapping("/deleteAreasProyectos/{id}")
    public ResponseEntity<?> deleteAreasProyectos(@PathVariable Integer id) {
        try{
            AreaProyectoDTO respuesta = service.delete(id);
            if (respuesta == null){
                return ResponseEntity.badRequest().body(Map.of(
                        "status", "Insercion Fallida",
                        "errorType", "VALIDATION_ERROR",
                        "message", "Los datos no se pudieron eliminar"
                ));
            }
            return ResponseEntity.ok(Map.of(
                    "status", "success",
                    "data", respuesta
            ));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of(
                    "status", "error",
                    "message", "Error al intentar eliminar una Especialidad",
                    "detail", e.toString(),
                    "stackTrace", Arrays.toString(e.getStackTrace())
            ));
        }
    }
}
