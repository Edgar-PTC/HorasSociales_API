package API_SHMS.API_Expo.Controller;

import API_SHMS.API_Expo.Models.DTO.GeneralidadesDTO;
import API_SHMS.API_Expo.Services.GeneralidadesService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/apiGeneralidades")
public class GeneralidadesController {

    @Autowired
    private GeneralidadesService service;

    @GetMapping("/getLimiteHoras")
    public ResponseEntity<Map<String, Object>> obtenerLimiteHoras() {
        String limite = service.ObtenerLimitHours();
        return ResponseEntity.ok(Map.of("limiteHoras", limite));
    }

    @GetMapping("/getLogo")
    public ResponseEntity<Map<String, Object>> obtenerLogo() {
        String logo = service.ObtenerLogo();
        return ResponseEntity.ok(Map.of("LogoRical", logo));
    }

    @GetMapping("/getIcono")
    public ResponseEntity<Map<String, Object>> obtenerIcono() {
        String logo = service.ObtenerIcono();
        return ResponseEntity.ok(Map.of("IconoRical", logo));
    }

    @GetMapping("/getAllGeneralidades")
    public List<GeneralidadesDTO> obtenerTodasGeneralidades(){
        return service.ObtenerTodos();
    }

    @PatchMapping("/ActualizarValor")
    public ResponseEntity<?> ActualizarValores(@Valid @RequestBody GeneralidadesDTO json){
        try{
            Integer id = json.getId();
            String valor = json.getValor();
            Boolean respuesta = service.ActualizarValores(id, valor);
            if (!respuesta){
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of(
                        "status", "failed",
                        "message", "El Valor no pudo ser actualizado"
                ));
            }
            return ResponseEntity.ok(Map.of(
                    "status", "success",
                    "message", "El Valor se actualizo con exito"
            ));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of(
                    "status", "error",
                    "message", "Error al intentar actualizar una Generalidad",
                    "detail", e.toString(),
                    "stackTrace", Arrays.toString(e.getStackTrace())
            ));
        }
    }
}
