package API_SHMS.API_Expo.Controller;

import API_SHMS.API_Expo.Models.DTO.EstudiantesDTO;
import API_SHMS.API_Expo.Models.DTO.HorasSocialesDTO;
import API_SHMS.API_Expo.Models.DTO.UsuariosDTO;
import API_SHMS.API_Expo.Services.EstudiantesService;
import API_SHMS.API_Expo.Services.HorasSocialesService;
import API_SHMS.API_Expo.Services.UsuariosService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.Map;

@RestController
@RequestMapping("/apiEstudiantes")
public class EstudiantesController {

    @Autowired
    private EstudiantesService service;

    @Autowired
    private UsuariosService serviceU;

    @Autowired
    private HorasSocialesService serviceH;

    @GetMapping("/getEstudiantes")
    public ResponseEntity<Page<EstudiantesDTO>> traerEstudiantes(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "3") int size
    ){
        if (size <= 0 || size > 50) {
            ResponseEntity.badRequest().body(Map.of(
                    "status", "cancel",
                    "message", "La paginacion no puede ser mayor de 50 ni menor que 1"
            ));
            return ResponseEntity.ok(null);
        }
        Page<EstudiantesDTO> respuesta = service.traerEstudiantes(page, size);
        if (respuesta == null){
            ResponseEntity.badRequest().body(Map.of(
                    "status", "error al obtener los estudiantes"
            ));
        }
        return ResponseEntity.ok(respuesta);
    }

    @GetMapping("/getIDEstudiantes/{codigo}")
    public EstudiantesDTO buscarEstudiante(@PathVariable Integer codigo){
        return service.getIDEstudiante(codigo);
    }

    @GetMapping("/getByEspecialidadEstudiantes/{especialidad}")
    public ResponseEntity<Page<EstudiantesDTO>> getByEspecialidad(
            @PathVariable Integer especialidad,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "3") int size
    ){
        if (size <= 0 || size > 50) {
            ResponseEntity.badRequest().body(Map.of(
                    "status", "cancel",
                    "message", "La paginacion no puede ser mayor de 50 ni menor que 1"
            ));
            return ResponseEntity.ok(null);
        }
        Page<EstudiantesDTO> respuesta = service.getEstudiantesByEspecialidad(especialidad, page, size);
        if (respuesta == null){
            ResponseEntity.badRequest().body(Map.of(
                    "status", "error al obtener los estudiantes"
            ));
        }
        return ResponseEntity.ok(respuesta);
    }

    @GetMapping("/getByNombreEstudiantes/{nombre}")
    public ResponseEntity<Page<EstudiantesDTO>> getByNombre(
            @PathVariable String nombre,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "3") int size
    ){
        if (size <= 0 || size > 50) {
            ResponseEntity.badRequest().body(Map.of(
                    "status", "cancel",
                    "message", "La paginacion no puede ser mayor de 50 ni menor que 1"
            ));
            return ResponseEntity.ok(null);
        }
        Page<EstudiantesDTO> respuesta = service.getEstudiantesByNombre(nombre, page, size);
        if (respuesta == null){
            ResponseEntity.badRequest().body(Map.of(
                    "status", "error al obtener los estudiantes"
            ));
        }
        return ResponseEntity.ok(respuesta);
    }

    @PostMapping("/registerEstudiante")
    public ResponseEntity<?> registrarEstudiante(@Valid @RequestBody EstudiantesDTO json){
        try{
            UsuariosDTO jsonU = new UsuariosDTO();
            jsonU.setCorreo(json.getCorreo_electronico());
            jsonU.setContrasenia(json.getContrasenia());
            jsonU.setId_rol(3);
            UsuariosDTO dtoU = serviceU.crearUsuario(jsonU);

            json.setUsuario(dtoU.getId());
            EstudiantesDTO respuesta = service.crearEstudiante(json);

            HorasSocialesDTO horasSociales  = serviceH.crearHorasDeAlumno(json.getCodigo());

            if (respuesta == null){
                return ResponseEntity.badRequest().body(Map.of(
                        "status", "Registro Fallido",
                        "errorType", "VALIDATION_ERROR",
                        "message", "Los datos del estudiante no pudieron ser insertados"
                ));
            }
            return ResponseEntity.ok(Map.of(
                    "status", "success",
                    "data", respuesta
            ));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of(
                    "status", "error",
                    "message", "Error no controlado al intentar Registrar un nuevo estudiante",
                    "", e.toString(),
                    "stackTrace", Arrays.toString(e.getStackTrace())
            ));
        }
    }

    @PutMapping("/putEstudiantes/{codigo}")
    public ResponseEntity<?> actualizarEstudiante(@PathVariable Integer codigo, @Valid @RequestBody EstudiantesDTO json, HttpServletRequest request) {
        try {
            EstudiantesDTO respuesta = service.actualizarInfoEstudiante(codigo, json);
            if (respuesta == null){
                return ResponseEntity.badRequest().body(Map.of(
                        "status", "Actualizacion Fallida",
                        "errorType", "VALIDATION_ERROR",
                        "message", "Los datos del estudiante no pudieron ser actualizados"
                ));
            }
            return ResponseEntity.ok(Map.of(
                    "status", "success",
                    "data", respuesta
            ));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of(
                    "status", "error",
                    "message", "Error no controlado al intentar actualizar la informacion de un estudiante",
                    "", e.toString(),
                    "stackTrace", Arrays.toString(e.getStackTrace())
            ));
        }
    }

    @DeleteMapping("/deleteEstudiante/{codigo}")
    public ResponseEntity<?> borrarEstudiante(@PathVariable Integer codigo, HttpServletRequest request){
        try{
            EstudiantesDTO respuesta = service.eliminarEstudiante(codigo);
            if (respuesta == null){
                return ResponseEntity.badRequest().body(Map.of(
                        "status", "Eliminacion Fallida",
                        "errorType", "Validation Error",
                        "message", "Hubieron Problemas al eliminar el estudiante"
                ));
            }
            return ResponseEntity.ok().body(Map.of(
                    "status", "success",
                    "data", respuesta
            ));
        }catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of(
                    "status", "error",
                    "message", "Hubieron errores al intentar eliminar el Estudiante",
                    "detail", e.toString(),
                    "stackTrace", Arrays.toString(e.getStackTrace())
            ));
        }
    }
}
