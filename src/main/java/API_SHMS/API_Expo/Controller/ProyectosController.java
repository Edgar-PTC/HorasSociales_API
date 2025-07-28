package API_SHMS.API_Expo.Controller;

import API_SHMS.API_Expo.Models.DTO.ProyectosDTO;
import API_SHMS.API_Expo.Services.ProyectosService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/apiProyectos")
public class ProyectosController {

    @Autowired
    private ProyectosService service;

    @GetMapping("/getProyectos")
    public List<ProyectosDTO> traerProyectos(){
        return service.getAllProyectos();
    }

    @PostMapping("/postProyecto")
    public ResponseEntity<?> nuevoProyecto(@Valid @RequestBody ProyectosDTO json, HttpServletRequest request){
        try{
            ProyectosDTO respuesta = service.insertProyecto(json);
            if (respuesta == null){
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
        } catch (Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of(
                    "status", "error",
                    "message", "error no controlado al registrar nuevo proyecto",
                    "detail", e.toString(),
                    "stackTrace", Arrays.toString(e.getStackTrace())
            ));
        }
    }
}
