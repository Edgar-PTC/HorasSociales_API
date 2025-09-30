package API_SHMS.API_Expo.Controller;

import API_SHMS.API_Expo.Models.DTO.AdministradoresDTO;
import API_SHMS.API_Expo.Models.DTO.EstudiantesDTO;
import API_SHMS.API_Expo.Services.AdministradoresService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.repository.query.Param;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/apiAdministradores")
public class AdministradoresController {

    @Autowired
    private AdministradoresService service;

    @GetMapping("/getAllAdministradores")
    public ResponseEntity<Page<AdministradoresDTO>> getAllAdministradores(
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
        Page<AdministradoresDTO> respuesta = service.traerTodosAdministradores(page, size);
        if (respuesta == null){
            ResponseEntity.badRequest().body(Map.of(
                    "status", "error al obtener los administradores"
            ));
        }
        return ResponseEntity.ok(respuesta);
    }

    @GetMapping("/getAllActives")
    public ResponseEntity<Page<AdministradoresDTO>> getAllAdministradoresActives(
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
        Page<AdministradoresDTO> respuesta = service.traerTodosAdministradoresActivos(page, size);
        if (respuesta == null){
            ResponseEntity.badRequest().body(Map.of(
                    "status", "error al obtener los administradores"
            ));
        }
        return ResponseEntity.ok(respuesta);
    }

    @GetMapping("/getCoordinadores")
    public ResponseEntity<Page<AdministradoresDTO>> getAllCoordinadores(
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
        Page<AdministradoresDTO> respuesta = service.traerCoordinadores(page, size);
        if (respuesta == null){
            ResponseEntity.badRequest().body(Map.of(
                    "status", "error al obtener los administradores"
            ));
        }
        return ResponseEntity.ok(respuesta);
    }

    @GetMapping("/getByNombre/{nombre}")
    public ResponseEntity<Page<AdministradoresDTO>> findAllByNombre(
            @PathVariable String nombre,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size
    ) {
        if (size <= 0 || size > 50) {
            ResponseEntity.badRequest().body(Map.of(
                    "status", "cancel",
                    "message", "La paginacion no puede ser mayor de 50 ni menor que 1"
            ));
            return ResponseEntity.ok(null);
        }
        Page<AdministradoresDTO> respuesta = service.buscarAdminPorNombre(nombre, page, size);
        if (respuesta == null) {
            ResponseEntity.badRequest().body(Map.of(
                    "status", "error al obtener los administradores"
            ));
        }
        return ResponseEntity.ok(respuesta);
    }

    @GetMapping("/getByProyecto/{id}")
    public ResponseEntity<Page<AdministradoresDTO>> findAllByProyecto(
            @PathVariable UUID id,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size
    ) {
        if (size <= 0 || size > 50) {
            ResponseEntity.badRequest().body(Map.of(
                    "status", "cancel",
                    "message", "La paginacion no puede ser mayor de 50 ni menor que 1"
            ));
            return ResponseEntity.ok(null);
        }
        Page<AdministradoresDTO> respuesta = service.buscarAdminPorProyecto(id, page, size);
        if (respuesta == null) {
            ResponseEntity.badRequest().body(Map.of(
                    "status", "error al obtener los administradores"
            ));
        }
        return ResponseEntity.ok(respuesta);
    }

    @GetMapping("/getById/{id}")
    public AdministradoresDTO buscarAdministrador(@PathVariable UUID id){
        return service.getByAdmin(id);
    }

    @PostMapping("/postAdmin")
    public ResponseEntity<?> agregarAdministrador(@Valid @RequestBody AdministradoresDTO json, HttpServletRequest request){
        try{
            AdministradoresDTO respuesta = service.crearAdministrador(json);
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
                    "message", "Error no controlado al intentar agregar un nuevo Administrador",
                    "detail", e.toString(),
                    "stackTrace", Arrays.toString(e.getStackTrace())
            ));
        }
    }

    @PutMapping("/putAdministrador/{id}")
    public ResponseEntity<?> actualizarAdministrador(@PathVariable UUID id, @Valid @RequestBody AdministradoresDTO json, HttpServletRequest request){
        try{
            AdministradoresDTO respuesta = service.actualizarAdministrador(id, json);
            if (respuesta == null){
                return ResponseEntity.badRequest().body(Map.of(
                        "status", "Insercion fallida",
                        "errorType", "VALIDATION_ERROR",
                        "message", "Los datos no se pudieron modificar"
                ));
            }
            return ResponseEntity.ok(Map.of(
                    "status", "success",
                    "data", respuesta
            ));
        }catch(Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of(
                    "status", "error",
                    "message", "Error no controlado al intentar modificar un Administrador",
                    "detail", e.toString(),
                    "stackTrace", Arrays.toString(e.getStackTrace())
            ));
        }
    }

    @PatchMapping("/DeshabilitarAdmin/{id}")
    public ResponseEntity<?> actualizarVigencia(@PathVariable UUID id){
        try{
            Boolean respuesta = service.DeshabilitarAdministrador(id);
            if (!respuesta){
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of(
                        "status", "failed",
                        "message", "El usuario no pudo ser deshabilitado"
                ));
            }
            return ResponseEntity.ok(Map.of(
                    "status", "success",
                    "message", "El administrador se deshabilito con exito"
            ));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of(
                    "status", "error",
                    "message", "Error no controlado al intentar modificar un Administrador",
                    "detail", e.toString(),
                    "stackTrace", Arrays.toString(e.getStackTrace())
            ));
        }
    }

    @PatchMapping("/HabilitarAdmin/{id}")
    public ResponseEntity<?> modificarVigencia(@PathVariable UUID id){
        try{
            Boolean respuesta = service.HabilitarAdministrador(id);
            if (!respuesta){
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of(
                        "status", "failed",
                        "message", "El usuario no pudo ser habilitado"
                ));
            }
            return ResponseEntity.ok(Map.of(
                    "status", "success",
                    "message", "El administrador se habilito con exito"
            ));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of(
                    "status", "error",
                    "message", "Error no controlado al intentar modificar un Administrador",
                    "detail", e.toString(),
                    "stackTrace", Arrays.toString(e.getStackTrace())
            ));
        }
    }

    @PatchMapping("/ModificarProyectoAdmin/{id}/{idProyecto}")
    public ResponseEntity<?> modificarProyecto(@PathVariable UUID id, @PathVariable UUID idProyecto){
        try{
            Boolean respuesta = service.ModificarProyecto(id, idProyecto);
            if (!respuesta){
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of(
                        "status", "failed",
                        "message", "El usuario no pudo ser habilitado"
                ));
            }
            return ResponseEntity.ok(Map.of(
                    "status", "success",
                    "message", "El administrador se habilito con exito"
            ));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of(
                    "status", "error",
                    "message", "Error no controlado al intentar modificar un Administrador",
                    "detail", e.toString(),
                    "stackTrace", Arrays.toString(e.getStackTrace())
            ));
        }
    }

    @DeleteMapping("/deleteAdmin/{id}")
    public ResponseEntity<?> eliminarAdministrador(@PathVariable UUID id, HttpServletRequest request){
        try{
            AdministradoresDTO respuesta = service.eliminarAdmin(id);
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
                    "message", "Error no controlado al intentar eliminar un nuevo Administrador",
                    "detail", e.toString(),
                    "stackTrace", Arrays.toString(e.getStackTrace())
            ));
        }
    }
}
