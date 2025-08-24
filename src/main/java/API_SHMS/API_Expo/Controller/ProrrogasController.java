package API_SHMS.API_Expo.Controller;

import API_SHMS.API_Expo.Models.DTO.AdministradoresDTO;
import API_SHMS.API_Expo.Models.DTO.ProrrogasDTO;
import API_SHMS.API_Expo.Services.ProrrogasService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/apiProrrogas")
@CrossOrigin
public class ProrrogasController {

    @Autowired
    private ProrrogasService service;

    @GetMapping("/getAllProrrogas")
    public ResponseEntity<Page<ProrrogasDTO>> getAllProrrogas(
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
        Page<ProrrogasDTO> respuesta = service.traerTodos(page, size);
        if (respuesta == null){
            ResponseEntity.badRequest().body(Map.of(
                    "status", "error al obtener los estudiantes"
            ));
        }
        return ResponseEntity.ok(respuesta);
    }

    @GetMapping("/getAllPendientes")
    public ResponseEntity<Page<ProrrogasDTO>> getAllProrrogasPendients(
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
        Page<ProrrogasDTO> respuesta = service.traerTodosPendientes(page, size);
        if (respuesta == null){
            ResponseEntity.badRequest().body(Map.of(
                    "status", "error al obtener los estudiantes"
            ));
        }
        return ResponseEntity.ok(respuesta);
    }

    @GetMapping("/getByProyecto/{idProyecto}")
    public ResponseEntity<Page<ProrrogasDTO>> findAllByProyecto(
            @PathVariable UUID idProyecto,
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
        Page<ProrrogasDTO> respuesta = service.buscarPorProyecto(idProyecto, page, size);
        if (respuesta == null){
            ResponseEntity.badRequest().body(Map.of(
                    "status", "error al obtener los estudiantes"
            ));
        }
        return ResponseEntity.ok(respuesta);
    }

    @GetMapping("/getById/{id}")
    public ProrrogasDTO buscarProrroga(@PathVariable UUID id){
        return service.getById(id);
    }

    @PostMapping("/postProrroga")
    public ResponseEntity<?> agregarProrroga(@Valid @RequestBody ProrrogasDTO json, HttpServletRequest request){
        try{
            ProrrogasDTO respuesta = service.crearProrroga(json);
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
                    "message", "Error no controlado al intentar agregar una nueva prorroga",
                    "detail", e.toString(),
                    "stackTrace", Arrays.toString(e.getStackTrace())
            ));
        }
    }

    @PutMapping("/putProrroga/{id}")
    public ResponseEntity<?> actualizarProrroga(@PathVariable UUID id, @Valid @RequestBody ProrrogasDTO json, HttpServletRequest request){
        try{
            ProrrogasDTO respuesta = service.actualizarProrroga(id, json);
            if (respuesta == null){
                return ResponseEntity.badRequest().body(Map.of(
                        "status", "Insercion fallida",
                        "errorType", "VALIDATION_ERROR",
                        "message", "Los datos no se pudieron actualizar"
                ));
            }
            return ResponseEntity.ok(Map.of(
                    "status", "success",
                    "data", respuesta
            ));
        }catch(Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of(
                    "status", "error",
                    "message", "Error no controlado al intentar actualizar una prorroga",
                    "detail", e.toString(),
                    "stackTrace", Arrays.toString(e.getStackTrace())
            ));
        }
    }

    @DeleteMapping("/deleteProrroga/{id}")
    public ResponseEntity<?> eliminarProrroga(@PathVariable UUID id, HttpServletRequest request){
        try{
            ProrrogasDTO respuesta = service.eliminarProrroga(id);
            if (respuesta == null){
                return ResponseEntity.badRequest().body(Map.of(
                        "status", "Insercion fallida",
                        "errorType", "VALIDATION_ERROR",
                        "message", "Los datos no se pudieron eliminar"
                ));
            }
            return ResponseEntity.ok(Map.of(
                    "status", "success",
                    "data", respuesta
            ));
        }catch(Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of(
                    "status", "error",
                    "message", "Error no controlado al intentar eliminar una Prorroga",
                    "detail", e.toString(),
                    "stackTrace", Arrays.toString(e.getStackTrace())
            ));
        }
    }
}
