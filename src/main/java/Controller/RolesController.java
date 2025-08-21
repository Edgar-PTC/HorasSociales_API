package API_SHMS.API_Expo.Controller;

import API_SHMS.API_Expo.Entities.RolesEntity;
import API_SHMS.API_Expo.Models.DTO.RolesDTO;
import API_SHMS.API_Expo.Services.RolesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/roles")
public class RolesController {

    @Autowired
    private RolesService rolesService;

    @GetMapping
    public List<RolesEntity> listarRoles() {
        return rolesService.listarRoles();
    }

    @GetMapping("/{id}")
    public RolesEntity obtenerRol(@PathVariable Integer id) {
        return rolesService.obtenerRolPorId(id);
    }

    @PostMapping
    public RolesEntity crearRol(@RequestBody RolesDTO dto) {
        return rolesService.crearRol(dto);
    }

    @PutMapping("/{id}")
    public RolesEntity actualizarRol(@PathVariable Integer id, @RequestBody RolesDTO dto) {
        return rolesService.actualizarRol(id, dto);
    }

    @DeleteMapping("/{id}")
    public void eliminarRol(@PathVariable Integer id) {
        rolesService.eliminarRol(id);
    }
}