package API_SHMS.API_Expo.Services;

import API_SHMS.API_Expo.Config.Argon2Password;
import API_SHMS.API_Expo.Entities.RolesEntity;
import API_SHMS.API_Expo.Entities.UsuariosEntity;
import API_SHMS.API_Expo.Exceptions.Roles.ExceptionRolNoEncontrado;
import API_SHMS.API_Expo.Exceptions.Usuarios.ExceptionActualizarUsuario;
import API_SHMS.API_Expo.Exceptions.Usuarios.ExceptionAgregarUsuarios;
import API_SHMS.API_Expo.Exceptions.Usuarios.ExceptionUsuarioNoEncontrado;
import API_SHMS.API_Expo.Exceptions.Usuarios.ExceptionUsuariosCamposNoValidos;
import API_SHMS.API_Expo.Models.DTO.UsuariosDTO;
import API_SHMS.API_Expo.Repositories.RolesRepository;
import API_SHMS.API_Expo.Repositories.UsuariosRepository;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Slf4j
@Service
public class UsuariosService {

    @Autowired
    private UsuariosRepository repo;

    @Autowired
    private RolesRepository rolRepo;

    @Autowired
    private Argon2Password encrypth;

    private RolesEntity obtenerRol(Integer id){
        return rolRepo.findById(id).orElseThrow(() -> new ExceptionRolNoEncontrado("No se encontro el rol con el id enviado"));
    }

    private UsuariosEntity convertirUsuariosAEntity(UsuariosDTO dto){
        UsuariosEntity entity = new UsuariosEntity();
        if (dto.getId() != null) {
            entity.setId(dto.getId());
        } else {
            entity.setId(UUID.randomUUID());
        }
        entity.setCorreo(dto.getCorreo());
        entity.setContrasenia(encrypth.EncryptPassword(dto.getContrasenia()));
        entity.setRol(obtenerRol(dto.getId_rol()));
        return entity;
    }

    private UsuariosDTO convertirUsuariosADTO(UsuariosEntity entity){
        UsuariosDTO json = new UsuariosDTO();
        json.setId(entity.getId());
        json.setCorreo(entity.getCorreo());
        json.setId_rol(entity.getRol().getIdRol());
        json.setRol_nombre(entity.getRol().getNombreRol());
        return json;
    }

    public Page<UsuariosDTO> conseguirUsuarios(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<UsuariosEntity> usuarios = repo.findAll(pageable);
        return usuarios.map(this::convertirUsuariosADTO);
    }

    public List<UsuariosDTO> LogInEstudiantes(String correo){
        List<UsuariosEntity> entity = repo.LogInEstudiantes(correo);
        return entity.stream()
                .map(this::convertirUsuariosADTO)
                .collect(Collectors.toList());
    }

    public List<UsuariosDTO> LogInCoordis(String correo){
        List<UsuariosEntity> entity = repo.LogInCoordinadores(correo);
        return entity.stream()
                .map(this::convertirUsuariosADTO)
                .collect(Collectors.toList());
    }

    public UsuariosDTO buscarUsuariobyId(UUID id) {
        UsuariosEntity entity = repo.findById(id).orElseThrow(() -> new ExceptionUsuarioNoEncontrado("No se encontro el usuario con el ID proporcionado"));
        return convertirUsuariosADTO(entity);
    }

    public UsuariosDTO buscarElUsuario(String correo, String contra){
        UsuariosEntity respuesta = repo.BuscarUsuario(correo, contra);
        return convertirUsuariosADTO(respuesta);
    }

    public UsuariosDTO crearUsuario(@Valid UsuariosDTO json) {
        if (json == null || (json.getId_rol() != 1 && json.getId_rol() != 2 && json.getId_rol() != 3)){
            throw new ExceptionUsuariosCamposNoValidos("Los datos enviados son invalidos o estan vacíos");
        }
        try {
            UsuariosEntity entity = convertirUsuariosAEntity(json);
            UsuariosEntity respuesta = repo.save(entity);
            return convertirUsuariosADTO(respuesta);
        }catch (Exception e){
            log.error("Hubieron problemas intentando insertar el usuario" + e.getMessage());
            throw new ExceptionAgregarUsuarios("Hubieron problemas intentando insertar el nuevo usuario");
        }
    }

    public UsuariosDTO actualizarInfoUsuarios(UUID id, @Valid UsuariosDTO json) {
        if (json == null || (json.getId_rol() != 1 && json.getId_rol() != 2 && json.getId_rol() != 3)){
            throw new ExceptionUsuariosCamposNoValidos("Los datos enviados son invalidos o estan vacíos");
        }
        try{
            UsuariosEntity entity = repo.findById(id).orElseThrow(() -> new ExceptionUsuarioNoEncontrado("No se encontro el usuario con el ID proporcionado"));
            entity.setCorreo(json.getCorreo());
            entity.setContrasenia(encrypth.EncryptPassword(json.getContrasenia()));
            entity.setRol(obtenerRol(json.getId_rol()));

            UsuariosEntity UsuarioUpdate = repo.save(entity);
            return convertirUsuariosADTO(UsuarioUpdate);
        }catch(Exception e){
            log.error("Hubieron problemas al intentar actualizar la informacion de usuario" + e.getMessage());
            throw new ExceptionActualizarUsuario("Hubieron problemas intentando actualizar la informacion del usuario");
        }
    }

    public UsuariosDTO eliminarUsuario(UUID id) {
        UsuariosEntity entity = repo.findById(id).orElseThrow(() -> new ExceptionUsuarioNoEncontrado("No se encontro el usuario con el ID proporcionado"));
        repo.deleteById(id);
        return convertirUsuariosADTO(entity);
    }
}
