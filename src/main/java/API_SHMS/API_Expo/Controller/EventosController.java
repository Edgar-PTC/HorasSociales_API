package API_SHMS.API_Expo.Controller;

import API_SHMS.API_Expo.Exceptions.Eventos.ExceptionErrorAlObtenerEventos;
import API_SHMS.API_Expo.Models.DTO.EventosDTO;
import API_SHMS.API_Expo.Services.EventosService;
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
@RequestMapping("/apiEventos")
public class EventosController {
    @Autowired
    EventosService service;

    @GetMapping("/getEventos")
    private ResponseEntity<Page<EventosDTO>> obtenerEventos(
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
        Page<EventosDTO> respuesta = service.traerEventos(page, size);
        if (respuesta == null){
            throw new ExceptionErrorAlObtenerEventos("No se pudieron obtener los eventos");
        }
        return ResponseEntity.ok(respuesta);
    }

    @GetMapping("/getEventosByMonth/{month}")
    private ResponseEntity<Page<EventosDTO>> obtenerEventosByMonth(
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
        Page<EventosDTO> respuesta = service.traerEventos(page, size);
        if (respuesta == null){
            throw new ExceptionErrorAlObtenerEventos("No se pudieron obtener los eventos");
        }
        return ResponseEntity.ok(respuesta);
    }

    // Endpoint para obtener eventos por mes y año
    @GetMapping("/EventosByMonth/{year}/{month}")
    public ResponseEntity<List<EventosDTO>> getEventosPorMes(
            @PathVariable int year,
            @PathVariable int month) {
        try {
            List<EventosDTO> eventos = service.findEventosByMonth(month, year);
            return ResponseEntity.ok(eventos);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    @GetMapping("/getAllEventosByProyecto/{id}")
    private ResponseEntity<Page<EventosDTO>> obtenerEventosporProyecto(
            @PathVariable UUID id,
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
        Page<EventosDTO> respuesta = service.traerEventosporProyecto(id, page, size);
        if (respuesta == null){
            throw new ExceptionErrorAlObtenerEventos("No se pudieron obtener los eventos");
        }
        return ResponseEntity.ok(respuesta);
    }

    @GetMapping("/getRecients")
    private ResponseEntity<Page<EventosDTO>> obtenerRecientes(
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
        Page<EventosDTO> respuesta = service.vistaPrevia(page, size);
        if (respuesta == null){
            throw new ExceptionErrorAlObtenerEventos("No se pudieron obtener los eventos");
        }
        return ResponseEntity.ok(respuesta);
    }

    @GetMapping("/getbyIdEventos/{id}")
    private EventosDTO buscarEvento(@PathVariable UUID id){return service.buscarPorId(id);}

    @PostMapping("/postEvento")
    private ResponseEntity<?> agregarEvento(@Valid @RequestBody EventosDTO json){
        try {
            EventosDTO respuesta = service.crearEvento(json);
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
                    "message", "Error al intentar agregar un nuevo Evento",
                    "detail", e.toString(),
                    "stackTrace", Arrays.toString(e.getStackTrace())
            ));
        }
    }

    @PutMapping("/putEventos/{id}")
    private ResponseEntity<?> actualizarEvento(@PathVariable UUID id, @Valid @RequestBody EventosDTO json, HttpServletRequest request){
        try {
            EventosDTO respuesta = service.actualizarInfoEventos(id, json);
            if (respuesta == null){
                return ResponseEntity.badRequest().body(Map.of(
                        "status", "Actualizacion Fallida",
                        "errorType", "VALIDATION_ERROR",
                        "message", "Los datos del evento no pudieron ser actualizados"
                ));
            }
            return ResponseEntity.ok(Map.of(
                    "status", "success",
                    "data", respuesta
            ));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of(
                    "status", "error",
                    "message", "Error no controlado al intentar actualizar la informacion de un evento",
                    "", e.toString(),
                    "stackTrace", Arrays.toString(e.getStackTrace())
            ));
        }
    }

    @DeleteMapping("/deleteEventos/{id}")
    public ResponseEntity<?> borrarUsuario(@PathVariable UUID id, HttpServletRequest request){
        try{
            EventosDTO respuesta = service.eliminarEvento(id);
            if (respuesta == null){
                return ResponseEntity.badRequest().body(Map.of(
                        "status", "Eliminacion Fallida",
                        "errorType", "Validation Error",
                        "message", "Hubieron Problemas al eliminar el evento"
                ));
            }
            return ResponseEntity.ok().body(Map.of(
                    "status", "success",
                    "data", respuesta
            ));
        }catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of(
                    "status", "error",
                    "message", "Hubieron errores al intentar eliminar el evento",
                    "detail", e.toString(),
                    "stackTrace", Arrays.toString(e.getStackTrace())
            ));
        }
    }
}
