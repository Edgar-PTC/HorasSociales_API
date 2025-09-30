package API_SHMS.API_Expo.Controller;

import API_SHMS.API_Expo.Exceptions.Eventos.ExceptionErrorAlObtenerEventos;
import API_SHMS.API_Expo.Models.DTO.TableroDTO;
import API_SHMS.API_Expo.Services.TableroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/apiTablero")
public class TableroController {

    @Autowired
    private TableroService tableroService;

    @GetMapping("/getAllPublicaciones")
    public ResponseEntity<Page<TableroDTO>> getAllPublicaciones(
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
        Page<TableroDTO> respuesta = tableroService.getAllPublicaciones(page, size);
        if (respuesta == null){
            throw new ExceptionErrorAlObtenerEventos("No se pudieron obtener los eventos");
        }
        return ResponseEntity.ok(respuesta);
    }

    @GetMapping("/getByID/{id}")
    public TableroDTO obtenerPorId(@PathVariable UUID id) {
        return tableroService.obtenerPorId(id);
    }

    @GetMapping("/getByProyecto/{idProyecto}")
    public ResponseEntity<Page<TableroDTO>> getAllByProyecto(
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
        Page<TableroDTO> respuesta = tableroService.getAllByProyecto(idProyecto, page, size);
        if (respuesta == null){
            throw new ExceptionErrorAlObtenerEventos("No se pudieron obtener los eventos");
        }
        return ResponseEntity.ok(respuesta);
    }

    @GetMapping("/getByCoordi/{nombre}")
    public ResponseEntity<Page<TableroDTO>> getAllByCoordinador(
            @PathVariable String nombre,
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
        Page<TableroDTO> respuesta = tableroService.getAllByCoordi(nombre, page, size);
        if (respuesta == null){
            throw new ExceptionErrorAlObtenerEventos("No se pudieron obtener los eventos");
        }
        return ResponseEntity.ok(respuesta);
    }

    @PostMapping("/postPublicacion")
    public ResponseEntity<?> crearPublicacion(@RequestBody TableroDTO dto) {
        try{
            TableroDTO respuesta = tableroService.CrearPublicacion(dto);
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
                    "message", "Error al intentar agregar una nueva publicacion",
                    "detail", e.toString(),
                    "stackTrace", Arrays.toString(e.getStackTrace())
            ));
        }
    }

    @PutMapping("/putPublicacion/{id}")
    public ResponseEntity<?> actualizarPublicacion(@PathVariable UUID id, @RequestBody TableroDTO dto) {
        try{
            TableroDTO respuesta = tableroService.actualizarPublicacion(id, dto);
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
                    "message", "Error al intentar actualizar una publicacion",
                    "detail", e.toString(),
                    "stackTrace", Arrays.toString(e.getStackTrace())
            ));
        }
    }

    @DeleteMapping("/deletePublicacion/{id}")
    public ResponseEntity<?> eliminarPublicacion(@PathVariable UUID id) {
        try{
            TableroDTO respuesta = tableroService.eliminarPublicacion(id);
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
                    "message", "Error al intentar agregar un nuevo Evento",
                    "detail", e.toString(),
                    "stackTrace", Arrays.toString(e.getStackTrace())
            ));
        }
    }
}
