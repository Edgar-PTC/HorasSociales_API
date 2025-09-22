package API_SHMS.API_Expo.Controller;

import API_SHMS.API_Expo.Exceptions.Especialidades.ExceptionErrorAlObtenerEspecialidades;
import API_SHMS.API_Expo.Models.DTO.EspecialidadDTO;
import API_SHMS.API_Expo.Models.DTO.UsuariosDTO;
import API_SHMS.API_Expo.Services.EspecialidadService;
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
@RequestMapping("/apiEspecialidades")
public class EspecialidadController {

    @Autowired
    private EspecialidadService service;

    @GetMapping("/getEspecialidades")
    public ResponseEntity<Page<EspecialidadDTO>> getAll(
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
        Page<EspecialidadDTO> respuesta = service.getAll(page, size);
        if (respuesta == null){
            throw new ExceptionErrorAlObtenerEspecialidades("No se pudieron obtener las especialidades");
        }
        return ResponseEntity.ok(respuesta);
    }

    @GetMapping("/cargarEspecialidades")
    private List<EspecialidadDTO> cargarEspecialidades(){
        return service.cargarEspecilidades();
    }

    @GetMapping("/getbyIDEspecialidades/{id}")
    public ResponseEntity<?> getById(@PathVariable Integer id) {
        try {
            EspecialidadDTO respuesta = service.getById(id);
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

    @PostMapping("/postEspecialidades")
    public ResponseEntity<?> createEspecidalidad(@Valid @RequestBody EspecialidadDTO json) {
        try {
            EspecialidadDTO respuesta = service.create(json);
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

    @PutMapping("/putEspecialidades/{id}")
    public ResponseEntity<?> updateEspecialidad(@PathVariable Integer id, @RequestBody EspecialidadDTO dto) {
        try {
            EspecialidadDTO respuesta = service.update(id, dto);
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

    @DeleteMapping("/deleteEspecialidades/{id}")
    public ResponseEntity<?> deleteEspecialidades(@PathVariable Integer id) {
        try{
            EspecialidadDTO respuesta = service.delete(id);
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