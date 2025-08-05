package API_SHMS.API_Expo.Controller;

import API_SHMS.API_Expo.Entities.EstudiantesEntity;
import API_SHMS.API_Expo.Models.DTO.EstudiantesDTO;
import API_SHMS.API_Expo.Services.EstudiantesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/apiEstudiantes")
public class EstudiantesController {

    @Autowired
    private EstudiantesService service;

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
}
