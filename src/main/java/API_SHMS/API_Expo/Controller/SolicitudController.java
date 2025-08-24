package API_SHMS.API_Expo.Controller;

import API_SHMS.API_Expo.Exceptions.Eventos.ExceptionErrorAlObtenerEventos;
import API_SHMS.API_Expo.Exceptions.Solicitudes.ExceptionErrorAlObtenerSolicitudes;
import API_SHMS.API_Expo.Models.DTO.EventosDTO;
import API_SHMS.API_Expo.Models.DTO.SolicitudDTO;
import API_SHMS.API_Expo.Services.SolicitudService;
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
@RequestMapping("/apiSolicitudes")
@CrossOrigin
public class SolicitudController {

    @Autowired
    private SolicitudService service;

    @GetMapping("/getSolicitudes")
    public ResponseEntity<Page<SolicitudDTO>> getAllSolicitudes(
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
        Page<SolicitudDTO> respuesta = service.getAll(page, size);
        if (respuesta == null){
            throw new ExceptionErrorAlObtenerSolicitudes("No se pudieron obtener las solicitudes");
        }
        return ResponseEntity.ok(respuesta);
    }

    @GetMapping("/getSolicitudesAproved")
    public ResponseEntity<Page<SolicitudDTO>> getAllAproved(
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
        Page<SolicitudDTO> respuesta = service.getAllAprovados(page, size);
        if (respuesta == null){
            throw new ExceptionErrorAlObtenerSolicitudes("No se pudieron obtener las solicitudes");
        }
        return ResponseEntity.ok(respuesta);
    }

    @GetMapping("/getSolicitudesPendient")
    public ResponseEntity<Page<SolicitudDTO>> getAllPendient(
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
        Page<SolicitudDTO> respuesta = service.getAllPendientes(page, size);
        if (respuesta == null){
            throw new ExceptionErrorAlObtenerSolicitudes("No se pudieron obtener las solicitudes");
        }
        return ResponseEntity.ok(respuesta);
    }

    @GetMapping("/getbyIdSolicitudes/{id}")
    public SolicitudDTO getByIdSolicitud(@PathVariable UUID id) { return service.getById(id); }

    @GetMapping("/getbyEstudiante/{codigo}")
    public SolicitudDTO getByCodigoEstudiante(@PathVariable Integer codigo) { return service.getByEstudiante(codigo); }

    @PostMapping("/postSolicitud")
    public ResponseEntity<?> createSolicitud(@RequestBody SolicitudDTO dto) {
        try{
            SolicitudDTO respuesta = service.create(dto);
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
                    "message", "Error al intentar agregar una nueva solicitud",
                    "detail", e.toString(),
                    "stackTrace", Arrays.toString(e.getStackTrace())
            ));
        }
    }

    @PutMapping("/putSolicitud/{id}")
    public ResponseEntity<?> updateSolicitud(@PathVariable UUID id, @RequestBody SolicitudDTO dto) {
        try {
            SolicitudDTO respuesta = service.update(id, dto);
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
                    "message", "Error al intentar actualizar una solicitud",
                    "detail", e.toString(),
                    "stackTrace", Arrays.toString(e.getStackTrace())
            ));
        }
    }

    @DeleteMapping("/deleteSolicitud/{id}")
    public ResponseEntity<?> deleteSolicitud(@PathVariable UUID id) {
        try {
            SolicitudDTO respuesta = service.delete(id);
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
                    "message", "Error al intentar agregar una nueva solicitud",
                    "detail", e.toString(),
                    "stackTrace", Arrays.toString(e.getStackTrace())
            ));
        }
    }
}