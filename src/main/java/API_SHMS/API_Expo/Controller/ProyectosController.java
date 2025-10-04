package API_SHMS.API_Expo.Controller;

import API_SHMS.API_Expo.Models.DTO.ProyectosDTO;
import API_SHMS.API_Expo.Services.ProyectosService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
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
@RequestMapping("/apiProyectos")
public class ProyectosController {

    @Autowired
    private ProyectosService service;

    @GetMapping("/getByNombre/{nombre}")
    public ResponseEntity<Page<ProyectosDTO>> buscarProyectoPorNombre(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @PathVariable String nombre
    ){
        if (size <= 0 || size > 50){
            ResponseEntity.badRequest().body(Map.of(
                    "status", "cancel",
                    "message", "El tamaño de la pagina debe estar entre 0 y 50"
            ));
            return ResponseEntity.ok(null);
        }
        Page<ProyectosDTO> proyectos = service.getByNombre(page, size, nombre);
        if (proyectos == null){
            ResponseEntity.badRequest().body(Map.of(
                    "status", "Error al obtener los proyectos"
            ));
        }
        return ResponseEntity.ok(proyectos);
    }

    @GetMapping("/getByArea/{area}")
    public ResponseEntity<Page<ProyectosDTO>> buscarProyectoPorArea(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @PathVariable Integer area
    ){
        if (size <= 0 || size > 50){
            ResponseEntity.badRequest().body(Map.of(
                    "status", "cancel",
                    "message", "El tamaño de la pagina debe estar entre 0 y 50"
            ));
            return ResponseEntity.ok(null);
        }
        Page<ProyectosDTO> proyectos = service.getByArea(page, size, area);
        if (proyectos == null){
            ResponseEntity.badRequest().body(Map.of(
                    "status", "Error al obtener los proyectos"
            ));
        }
        return ResponseEntity.ok(proyectos);
    }

    @GetMapping("/getAllProyectos")
    public ResponseEntity<Page<ProyectosDTO>> traerProyectosCompletos(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size
    ){
        if (size <= 0 || size > 50){
            ResponseEntity.badRequest().body(Map.of(
                    "status", "cancel",
                    "message", "El tamaño de la pagina debe estar entre 0 y 50"
            ));
            return ResponseEntity.ok(null);
        }
        Page<ProyectosDTO> proyectos = service.getAllProyectos(page, size);

        if (proyectos == null){
            ResponseEntity.badRequest().body(Map.of(
                    "status", "Error al obtener los proyectos"
            ));
        }
        return ResponseEntity.ok(proyectos);
    }

    @GetMapping("/getIDProyectos/{id}")
    public ProyectosDTO buscarProyecto(@PathVariable UUID id) { return service.getIDProyecto(id); }

    @PostMapping("/postProyectos")
    public ResponseEntity<?> nuevoProyecto(@Valid @RequestBody ProyectosDTO json, HttpServletRequest request) {
        try {
            ProyectosDTO respuesta = service.insertProyecto(json);
            if (respuesta == null) {
                return ResponseEntity.badRequest().body(Map.of(
                        "status", "Insercion fallida",
                        "errorType", "VALIDATION_ERROR",
                        "message", "Los datos no se pudieron insertar"
                ));
            }
            return ResponseEntity.status(HttpStatus.CREATED).body(Map.of(
                    "status", "success",
                    "data", respuesta
            ));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of(
                    "status", "error",
                    "message", "error no controlado al registrar nuevo proyecto",
                    "detail", e.toString(),
                    "stackTrace", Arrays.toString(e.getStackTrace())
            ));
        }
    }

    @GetMapping("/cargarProyectos")
    private List<ProyectosDTO> cargarProyectos(){
        return service.traerProyectos();
    }

    @PutMapping("/putProyectos/{id}")
    public ResponseEntity<?> actualizarProyecto(@PathVariable UUID id, @Valid @RequestBody ProyectosDTO json, HttpServletRequest request) {
        try{
            ProyectosDTO respuesta = service.ActualizarProyecto(id, json);
            if (respuesta == null){
                return ResponseEntity.badRequest().body(Map.of(
                        "status", "Actualizacion Fallida",
                        "errorType", "ValidationError",
                        "message", "No se pudo actualizar el proyecto"
                ));
            }
            return ResponseEntity.status(HttpStatus.CREATED).body(Map.of(
                    "status", "success",
                    "data", respuesta
            ));
        } catch (Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of(
                    "status", "error",
                    "message", "Hubo un error al actualizar el proyecto",
                    "detail", e.toString(),
                    "stackTrace", Arrays.toString(e.getStackTrace())
            ));
        }
    }

    @PatchMapping("/DesactivarProyecto/{id}")
    public ResponseEntity<?> deshabilitarProyecto(@PathVariable UUID id, HttpServletRequest request) {
        try{
            Boolean respuesta = service.DisabledProyectos(id, false);
            if (!respuesta){
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of(
                        "status", "failed",
                        "message", "El proyecto no pudo ser deshabilitado"
                ));
            }
            return ResponseEntity.ok(Map.of(
                    "status", "success",
                    "message", "El proyecto se deshabilito con exito"
            ));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of(
                    "status", "error",
                    "message", "Error no controlado al intentar modificar un Proyecto",
                    "detail", e.toString(),
                    "stackTrace", Arrays.toString(e.getStackTrace())
            ));
        }
    }

    @PatchMapping("/ActivarProyecto/{id}")
    public ResponseEntity<?> habilitarProyecto(@PathVariable UUID id, HttpServletRequest request) {
        try{
            Boolean respuesta = service.DisabledProyectos(id, true);
            if (!respuesta){
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of(
                        "status", "failed",
                        "message", "El proyecto no pudo ser deshabilitado"
                ));
            }
            return ResponseEntity.ok(Map.of(
                    "status", "success",
                    "message", "El proyecto se deshabilito con exito"
            ));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of(
                    "status", "error",
                    "message", "Error no controlado al intentar modificar un Proyecto",
                    "detail", e.toString(),
                    "stackTrace", Arrays.toString(e.getStackTrace())
            ));
        }
    }

    @DeleteMapping("/deleteProyectos/{id}")
    public ResponseEntity<?> eliminarProyecto(@PathVariable UUID id, HttpServletRequest request){
        try{
            ProyectosDTO respuesta = service.deleteProyecto(id);
            if (respuesta == null){
                return ResponseEntity.badRequest().body(Map.of(
                        "status", "Eliminacion Fallida",
                        "errorType", "Validation Error",
                        "message", "No se pudo eliminar el proyecto"
                ));
            }
            return ResponseEntity.ok(Map.of(
               "status", "success",
               "data", respuesta
            ));
        }catch (Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of(
               "status", "error",
               "message", "Hubo un error al intentar eliminar un proyecto",
               "detail", e.toString(),
               "stackTrace", Arrays.toString(e.getStackTrace())
            ));
        }
    }
}
