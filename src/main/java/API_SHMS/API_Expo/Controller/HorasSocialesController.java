package API_SHMS.API_Expo.Controller;

import API_SHMS.API_Expo.Models.DTO.HorasSocialesDTO;
import API_SHMS.API_Expo.Services.HorasSocialesService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/apiHoras")
@CrossOrigin
public class HorasSocialesController {

    @Autowired
    private HorasSocialesService service;

    @GetMapping("/getByCodigo/{codigo}")
    private HorasSocialesDTO buscarHoras(@PathVariable Integer codigo){ return service.buscarHorasdeAlumno(codigo); }

    @PostMapping("/postHoras/{codigo}")
    private ResponseEntity<?> crearHorasSociales(@PathVariable Integer codigo, HttpServletRequest request){
        try{
            HorasSocialesDTO respuesta = service.crearHorasDeAlumno(codigo);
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
                    "message", "error no controlado al crear un nuevo registro de horas sociales",
                    "detail", e.toString(),
                    "stackTrace", Arrays.toString(e.getStackTrace())
            ));
        }
    }

    @PutMapping("/putHoras/{id}")
    private ResponseEntity<?> modificarHorasSociales(@PathVariable UUID id, @Valid @RequestBody HorasSocialesDTO json, HttpServletRequest request){
        try{
            HorasSocialesDTO respuesta = service.actualizarHoras(id, json);
            if (respuesta == null) {
                return ResponseEntity.badRequest().body(Map.of(
                        "status", "Insercion fallida",
                        "errorType", "VALIDATION_ERROR",
                        "message", "Los datos no se pudieron actualizar"
                ));
            }
            return ResponseEntity.status(HttpStatus.CREATED).body(Map.of(
                    "status", "success",
                    "data", respuesta
            ));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of(
                    "status", "error",
                    "message", "error no controlado al actualizar un registro de horas sociales",
                    "detail", e.toString(),
                    "stackTrace", Arrays.toString(e.getStackTrace())
            ));
        }
    }

    @DeleteMapping("/deleteHoras/{id}")
    private ResponseEntity<?> eliminarHorasSociales(@PathVariable UUID id, HttpServletRequest request){
        try{
            HorasSocialesDTO respuesta = service.eliminarHorasDeAlumno(id);
            if (respuesta == null) {
                return ResponseEntity.badRequest().body(Map.of(
                        "status", "Insercion fallida",
                        "errorType", "VALIDATION_ERROR",
                        "message", "Los datos no se pudieron eliminar"
                ));
            }
            return ResponseEntity.status(HttpStatus.CREATED).body(Map.of(
                    "status", "success",
                    "data", respuesta
            ));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of(
                    "status", "error",
                    "message", "error no controlado al eliminar un registro de horas sociales",
                    "detail", e.toString(),
                    "stackTrace", Arrays.toString(e.getStackTrace())
            ));
        }
    }
}
