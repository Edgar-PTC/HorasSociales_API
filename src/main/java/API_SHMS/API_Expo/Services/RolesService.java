package API_SHMS.API_Expo.Services;

import API_SHMS.API_Expo.Entities.RolesEntity;
import API_SHMS.API_Expo.Exceptions.Roles.ExceptionRolNoCreado;
import API_SHMS.API_Expo.Exceptions.Roles.ExceptionRolNoEncontrado;
import API_SHMS.API_Expo.Models.DTO.RolesDTO;
import API_SHMS.API_Expo.Repositories.RolesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RolesService {

    @Autowired
    private RolesRepository rolesRepository;

    public List<RolesEntity> listarRoles() {
        return rolesRepository.findAll();
    }

    public RolesEntity obtenerRolPorId(Integer id) {
        return rolesRepository.findById(id)
                .orElseThrow(() -> new ExceptionRolNoEncontrado(id.toString()));
    }

    public RolesEntity crearRol(RolesDTO dto) {
        try {
            RolesEntity rol = new RolesEntity();
            rol.setIdRol(dto.getIdRol());
            rol.setNombreRol(dto.getNombreRol());
            return rolesRepository.save(rol);
        } catch (Exception e) {
            throw new ExceptionRolNoCreado(e.getMessage());
        }
    }

    public RolesEntity actualizarRol(Integer id, RolesDTO dto) {
        RolesEntity rol = obtenerRolPorId(id);
        rol.setNombreRol(dto.getNombreRol());
        return rolesRepository.save(rol);
    }

    public void eliminarRol(Integer id) {
        RolesEntity rol = obtenerRolPorId(id);
        rolesRepository.delete(rol);
    }
}