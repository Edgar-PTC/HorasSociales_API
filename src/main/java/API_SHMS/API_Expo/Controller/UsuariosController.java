package API_SHMS.API_Expo.Controller;

import API_SHMS.API_Expo.Exceptions.Usuarios.ExceptionErrorAlObtenerUsuarios;
import API_SHMS.API_Expo.Models.DTO.UsuariosDTO;
import API_SHMS.API_Expo.Services.UsuariosService;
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
@RequestMapping("/apiUsuarios")
public class UsuariosController {

    @Autowired
    UsuariosService service;

    @GetMapping("/getUsuarios")
    public ResponseEntity<Page<UsuariosDTO>> traerUsuarios(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ){
        if(size <= 0 || size > 50){
            ResponseEntity.badRequest().body(Map.of(
                    "status", "cancel",
                    "message", "La paginacion no puede ser mayor de 50 ni menor que 1"
            ));
            return ResponseEntity.ok(null);
        }
        Page<UsuariosDTO> respuesta = service.conseguirUsuarios(page, size);
        if (respuesta == null){
            throw new ExceptionErrorAlObtenerUsuarios("Error al obtener un dato");
        }
        return ResponseEntity.ok(respuesta);
    }

    @GetMapping("/getIdUsuarios/{id}")
    public UsuariosDTO buscarUsuario(@PathVariable UUID id){
        return service.buscarUsuariobyId(id);
    }

    @GetMapping("/comprobarUsuario/{correo}")
    public ResponseEntity<?> comprobarUsuario(@PathVariable String correo){
        try{
            boolean usuarioExiste = service.comprobarUsuario(correo);
            if (!usuarioExiste){
                return ResponseEntity.ok(Map.of(
                        "status", "success",
                        "message", "Usuario inexistente"
                ));
            }
            return ResponseEntity.ok(Map.of(
                    "status", "success",
                    "message", "Usuario existente"
            ));
        }catch (Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of(
                    "status", "error",
                    "message", "Error al intentar buscar un nuevo Usuario",
                    "detail", e.toString(),
                    "stackTrace", Arrays.toString(e.getStackTrace())
            ));
        }
    }

    @PostMapping("/postUsuario")
    public ResponseEntity<?> agregarUsuario(@Valid @RequestBody UsuariosDTO json){
        try{
            UsuariosDTO respuesta = service.crearUsuario(json);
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
                    "message", "Error al intentar agregar un nuevo Usuario",
                    "detail", e.toString(),
                    "stackTrace", Arrays.toString(e.getStackTrace())
            ));
        }
    }

    @PutMapping("/putUsuarios/{id}")
    public ResponseEntity<?> actualizarUsuarios(@PathVariable UUID id, @Valid @RequestBody UsuariosDTO json, HttpServletRequest request) {
        try {
            UsuariosDTO respuesta = service.actualizarInfoUsuarios(id, json);
            if (respuesta == null){
                return ResponseEntity.badRequest().body(Map.of(
                        "status", "Actualizacion Fallida",
                        "errorType", "VALIDATION_ERROR",
                        "message", "Los datos del usuario no pudieron ser actualizados"
                ));
            }
            return ResponseEntity.ok(Map.of(
                    "status", "success",
                    "data", respuesta
            ));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of(
                    "status", "error",
                    "message", "Error no controlado al intentar actualizar la informacion de un usuario",
                    "", e.toString(),
                    "stackTrace", Arrays.toString(e.getStackTrace())
            ));
        }
    }

    @DeleteMapping("/deleteEstudiante/{id}")
    public ResponseEntity<?> borrarUsuario(@PathVariable UUID id, HttpServletRequest request){
        try{
            UsuariosDTO respuesta = service.eliminarUsuario(id);
            if (respuesta == null){
                return ResponseEntity.badRequest().body(Map.of(
                        "status", "Eliminacion Fallida",
                        "errorType", "Validation Error",
                        "message", "Hubieron Problemas al eliminar el usuario"
                ));
            }
            return ResponseEntity.ok().body(Map.of(
                    "status", "success",
                    "data", respuesta
            ));
        }catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of(
                    "status", "error",
                    "message", "Hubieron errores al intentar eliminar el usuario",
                    "detail", e.toString(),
                    "stackTrace", Arrays.toString(e.getStackTrace())
            ));
        }
    }
}
