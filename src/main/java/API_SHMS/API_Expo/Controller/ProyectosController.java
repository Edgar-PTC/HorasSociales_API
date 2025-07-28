package API_SHMS.API_Expo.Controller;

import API_SHMS.API_Expo.Models.DTO.ProyectosDTO;
import API_SHMS.API_Expo.Services.ProyectosService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/apiProyectos")
public class ProyectosController {

    @Autowired
    private ProyectosService service;

    @GetMapping("/getProyectos")
    public List<ProyectosDTO> traerProyectos(){
        return service.getAllProyectos();
    }
}
