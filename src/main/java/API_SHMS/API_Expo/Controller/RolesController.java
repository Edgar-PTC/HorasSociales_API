package API_SHMS.API_Expo.Controller;

import API_SHMS.API_Expo.Entities.RolesEntity;
import API_SHMS.API_Expo.Models.DTO.RolesDTO;
import API_SHMS.API_Expo.Services.RolesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/apiRoles")
@CrossOrigin
public class RolesController {

    @Autowired
    private RolesService rolesService;

    @GetMapping("/getAll")
    public List<RolesEntity> listarRoles() {
        return rolesService.listarRoles();
    }

    @GetMapping("/getById/{id}")
    public RolesEntity obtenerRol(@PathVariable Integer id) {
        return rolesService.obtenerRolPorId(id);
    }

    @PostMapping("/postRoles")
    public RolesEntity crearRol(@RequestBody RolesDTO dto) {
        return rolesService.crearRol(dto);
    }

    @PutMapping("/putRoles/{id}")
    public RolesEntity actualizarRol(@PathVariable Integer id, @RequestBody RolesDTO dto) {
        return rolesService.actualizarRol(id, dto);
    }

    @DeleteMapping("/deleteRoles/{id}")
    public void eliminarRol(@PathVariable Integer id) {
        rolesService.eliminarRol(id);
    }
}