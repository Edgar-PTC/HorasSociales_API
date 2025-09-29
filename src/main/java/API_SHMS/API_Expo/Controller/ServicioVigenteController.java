package API_SHMS.API_Expo.Controller;

import API_SHMS.API_Expo.Exceptions.ServiciosVigentes.ExceptionErrorAlObtenerServiciosVigentes;
import API_SHMS.API_Expo.Models.DTO.ServicioVigenteDTO;
import API_SHMS.API_Expo.Services.ServicioVigenteService;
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
@RequestMapping("/apiServiciosVigentes")
public class ServicioVigenteController {

    @Autowired
    private ServicioVigenteService service;

    @GetMapping("/getServicios")
    public ResponseEntity<Page<ServicioVigenteDTO>> traerServicios(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size
    ) {
        if (size <= 0  || size > 50){
            ResponseEntity.badRequest().body(Map.of(
                    "status", "cancel",
                    "message", "La paginacion no puede ser mayor de 50 ni menor que 1"
            ));
            return ResponseEntity.ok(null);
        }
        Page<ServicioVigenteDTO> respuesta = service.getAll(page, size);
        if (respuesta == null){
            throw new ExceptionErrorAlObtenerServiciosVigentes("No se encontraron los servicios vigentes");
        }
        return ResponseEntity.ok(respuesta);
    }

    @GetMapping("/getServicioByProyecto/{idProyecto}")
    public ResponseEntity<Page<ServicioVigenteDTO>> EncontrarPorProyectos(
            @PathVariable UUID idProyecto,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size
    ){
        if (size <= 0  || size > 50){
            ResponseEntity.badRequest().body(Map.of(
                    "status", "cancel",
                    "message", "La paginacion no puede ser mayor de 50 ni menor que 1"
            ));
            return ResponseEntity.ok(null);
        }
        Page<ServicioVigenteDTO> respuesta = service.getByProyecto(idProyecto, page, size);
        if (respuesta == null){
            throw new ExceptionErrorAlObtenerServiciosVigentes("No se encontraron los servicios vigentes");
        }
        return ResponseEntity.ok(respuesta);
    }

    @GetMapping("/getServicioByNombre/{codigo}")
    public ResponseEntity<List<ServicioVigenteDTO>> EncontrarPorEstudiante(@PathVariable Integer codigo){
        List<ServicioVigenteDTO> respuesta = service.getByNombre(codigo);
        if (respuesta == null){
            throw new ExceptionErrorAlObtenerServiciosVigentes("No se encontraron los servicios vigentes");
        }
        return ResponseEntity.ok(respuesta);
    }

    @GetMapping("/getByIDServicios/{id}")
    public ServicioVigenteDTO buscarServicio(@PathVariable UUID id) { return service.getById(id); }

    @GetMapping("/ContarServicios/{idProyecto}")
    public ResponseEntity<?> countServicio(@RequestParam UUID idProyecto) {
        try{
            long respuesta = service.ContarServicios(idProyecto);
            return ResponseEntity.ok(Map.of(
                    "status", "success",
                    "data", respuesta
            ));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of(
                    "status", "error",
                    "message", "Error al intentar contar los Servicios Vigentes",
                    "detail", e.toString(),
                    "stackTrace", Arrays.toString(e.getStackTrace())
            ));
        }
    }

    @PostMapping("/postServicios")
    public ResponseEntity<?> createServicio(@Valid @RequestBody ServicioVigenteDTO dto) {
        try{
            ServicioVigenteDTO respuesta = service.create(dto);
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
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of(
                    "status", "error",
                    "message", "Error al intentar agregar un nuevo Servicio Vigente",
                    "detail", e.toString(),
                    "stackTrace", Arrays.toString(e.getStackTrace())
            ));
        }
    }

    @PutMapping("/putServicios/{id}")
    public ResponseEntity<?> updateServicio(@PathVariable UUID id, @Valid @RequestBody ServicioVigenteDTO dto) {
        try {
            ServicioVigenteDTO respuesta = service.update(id, dto);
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
                "message", "Error al intentar actualizar un Servicio Vigente",
                "detail", e.toString(),
                "stackTrace", Arrays.toString(e.getStackTrace())
        ));
    }
    }

    @DeleteMapping("/deleteServicios/{id}")
    public ResponseEntity<?> deleteServicio(@PathVariable UUID id) {
        try {
            ServicioVigenteDTO respuesta = service.delete(id);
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
                    "message", "Error al intentar eliminar un Servicio Vigente",
                    "detail", e.toString(),
                    "stackTrace", Arrays.toString(e.getStackTrace())
            ));
        }
    }
}