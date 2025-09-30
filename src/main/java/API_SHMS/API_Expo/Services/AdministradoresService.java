package API_SHMS.API_Expo.Services;

import API_SHMS.API_Expo.Entities.AdministradoresEntity;
import API_SHMS.API_Expo.Entities.EstudiantesEntity;
import API_SHMS.API_Expo.Entities.ProyectosEntity;
import API_SHMS.API_Expo.Entities.UsuariosEntity;
import API_SHMS.API_Expo.Exceptions.Administradores.*;
import API_SHMS.API_Expo.Exceptions.Estudiantes.ExceptionCamposFiltradosIncompletos;
import API_SHMS.API_Expo.Exceptions.Proyectos.ExceptionProyectoNoEncontrado;
import API_SHMS.API_Expo.Models.DTO.AdministradoresDTO;
import API_SHMS.API_Expo.Repositories.AdministradoresRepository;
import API_SHMS.API_Expo.Repositories.ProyectosRepository;
import API_SHMS.API_Expo.Repositories.UsuariosRepository;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Slf4j
@Service
public class AdministradoresService {

    @Autowired
    private AdministradoresRepository repo;

    @Autowired
    private UsuariosRepository usuarioRepo;

    @Autowired
    private ProyectosRepository proyectoRepo;

    private UsuariosEntity buscarUsuario(UUID idUsuario){
        return usuarioRepo.findById(idUsuario).orElseThrow(() -> new ExceptionAdministradorUsuarioNoEncontrado("No se encontro el usuario del administrador con el id enviado"));
    }

    private ProyectosEntity buscarProyecto(UUID idProyecto){
        return proyectoRepo.findById(idProyecto).orElseThrow(() -> new ExceptionProyectoNoEncontrado("No se encontro el proyecto con el id proporcionado"));
    }

    private AdministradoresDTO ConvertirADTO(AdministradoresEntity entity){
        AdministradoresDTO json = new AdministradoresDTO();
        json.setId(entity.getId());
        json.setNombre(entity.getNombre());
        json.setApellido(entity.getApellido());
        json.setFoto_perfil(entity.getFoto_perfil());
        json.setIdUsuario(entity.getUsuario().getId());
        json.setCorreo_electronico(entity.getUsuario().getCorreo());
        json.setContrasenia(entity.getUsuario().getContrasenia());
        json.setRol(entity.getUsuario().getRol().getNombreRol());
        Optional.ofNullable(entity.getProyecto_asignado()).ifPresent(p -> {
            json.setId_proyecto(entity.getProyecto_asignado().getId());
            json.setNombre_Proyecto(entity.getProyecto_asignado().getNombre());
        });
        json.setEstado_admin(entity.getEstado_admin());
        return json;
    }

    private AdministradoresEntity ConvertirAEntity(AdministradoresDTO dto){
        AdministradoresEntity entity = new AdministradoresEntity();
        if (dto.getId() != null) {
            entity.setId(dto.getId());
        } else {
            entity.setId(UUID.randomUUID());
        }
        entity.setNombre(dto.getNombre());
        entity.setApellido(dto.getApellido());
        entity.setFoto_perfil(dto.getFoto_perfil());
        entity.setUsuario(buscarUsuario(dto.getIdUsuario()));
        entity.setProyecto_asignado(Optional.ofNullable(dto.getId_proyecto()).map(this::buscarProyecto).orElse(null));
        entity.setEstado_admin(dto.getEstado_admin());
        return entity;
    }

    public Page<AdministradoresDTO> traerTodosAdministradores(int page, int size){
        Pageable pageable = PageRequest.of(page, size);
        Page<AdministradoresEntity> admins = repo.findAll(pageable);
        return admins.map(this::ConvertirADTO);
    }

    public Page<AdministradoresDTO> traerTodosAdministradoresActivos(int page, int size){
        Pageable pageable = PageRequest.of(page, size);
        Page<AdministradoresEntity> admins = repo.findAllActive(true, pageable);
        return admins.map(this::ConvertirADTO);
    }

    public Page<AdministradoresDTO> traerCoordinadores(int page, int size){
        Pageable pageable = PageRequest.of(page, size);
        Page<AdministradoresEntity> coordis = repo.findByRol(2, true, pageable);
        return coordis.map(this::ConvertirADTO);
    }

    public Page<AdministradoresDTO> buscarAdminPorNombre(String nombre, int page, int size){
        if (nombre == null){
            throw new ExceptionCamposFiltradosIncompletos("No se pudo realizar la busqueda porque faltan campos");
        }
        Pageable pageable = PageRequest.of(page, size);
        Page<AdministradoresEntity> admins = repo.findByNombre(nombre, pageable);
        return admins.map(this::ConvertirADTO);
    }

    public Page<AdministradoresDTO> buscarAdminPorProyecto(UUID idproyecto, int page, int size){
        if (idproyecto == null){
            throw new ExceptionCamposFiltradosIncompletos("No se pudo realizar la busqueda porque faltan campos");
        }
        Pageable pageable = PageRequest.of(page, size);
        Page<AdministradoresEntity> admins = repo.findByProyecto(idproyecto, true, pageable);
        return admins.map(this::ConvertirADTO);
    }

    public AdministradoresDTO getByAdmin(UUID id){
        if (id == null){
            throw new ExceptionCamposFiltradosIncompletos("No se pudo realizar la busqueda porque faltan campos");
        }
        AdministradoresEntity entity = repo.findById(id).orElseThrow(() -> new ExceptionAdministradorNoEncontrado("No se encontro el administrador con el id enviado"));
        return  ConvertirADTO(entity);
    }

    public AdministradoresDTO crearAdministrador(@Valid AdministradoresDTO json){
        if (json == null || json.getEstado_admin() != true){
            throw new ExceptionAdministradoresCamposNoValidos("No se pudo realizar la insercion porque algunos campos no son validos o hacen falta");
        }
        try {
            AdministradoresEntity entity = ConvertirAEntity(json);
            AdministradoresEntity respuesta = repo.save(entity);
            return ConvertirADTO(respuesta);
        } catch (Exception e) {
            log.error("Hubieron problemas intentando insertar" + e.getMessage());
            throw new ExceptionAdministradorInsercionFallida("Hubieron problemas intentando insertar un nuevo administrador");
        }
    }

    public AdministradoresDTO actualizarAdministrador(UUID id, @Valid AdministradoresDTO dto){
        if (dto == null){
            throw new ExceptionAdministradoresCamposNoValidos("No se pudo realizar la actualizacion porque algunos campos no son validos o hacen falta");
        }
        try{
            AdministradoresEntity entity = repo.findById(id).orElseThrow(() -> new ExceptionAdministradorNoEncontrado("No se encontro el administrador con el id enviado"));
            entity.setNombre(dto.getNombre());
            entity.setApellido(dto.getApellido());
            entity.setFoto_perfil(dto.getFoto_perfil());
            entity.setUsuario(buscarUsuario(dto.getIdUsuario()));
            entity.setProyecto_asignado(Optional.ofNullable(dto.getId_proyecto()).map(this::buscarProyecto).orElse(null));
            entity.setEstado_admin(dto.getEstado_admin());

            AdministradoresEntity respuesta = repo.save(entity);
            return ConvertirADTO(respuesta);
        } catch (Exception e) {
            log.error("Hubieron problemas intentando actualizar" + e.getMessage());
            throw new ExceptionAdministradoresUpdateFallida("Hubieron problemas intentando actualizar un administrador existente");
        }
    }

    public Boolean DeshabilitarAdministrador(UUID id) {
        if (id == null){
            throw new ExceptionAdministradoresCamposNoValidos("No se pudo realizar la actualizacion porque no se envio ningun id");
        }
        try {
            Boolean exist = repo.existsById(id);
            if (!exist){
                log.error("El id enviado no pertenece a ningun administrador existented");
                return false;
            }
            int deshabilitar = repo.DeshabilitarAdmin(id, false);
            if (deshabilitar == 0) {
                log.error("No se actualizo el registro");
                return false;
            }else {
                return true;
            }
        } catch (Exception e) {
            log.error("Hubieron problemas intentando actualizar" + e.getMessage());
            throw new ExceptionAdministradoresUpdateFallida("Hubieron problemas intentando deshabilitar un administrador existente");
        }
    }

    public Boolean HabilitarAdministrador(UUID id) {
        if (id == null){
            throw new ExceptionAdministradoresCamposNoValidos("No se pudo realizar la actualizacion porque no se envio ningun id");
        }
        try {
            Boolean exist = repo.existsById(id);
            if (!exist){
                log.error("El id enviado no pertenece a ningun administrador existented");
                return false;
            }
            int deshabilitar = repo.DeshabilitarAdmin(id, true);
            if (deshabilitar == 0) {
                log.error("No se actualizo el registro");
                return false;
            }else {
                return true;
            }
        } catch (Exception e) {
            log.error("Hubieron problemas intentando actualizar" + e.getMessage());
            throw new ExceptionAdministradoresUpdateFallida("Hubieron problemas intentando deshabilitar un administrador existente");
        }
    }

    public Boolean ModificarProyecto(UUID id, UUID idProyecto) {
        if (id == null){
            throw new ExceptionAdministradoresCamposNoValidos("No se pudo realizar la actualizacion porque no se envio ningun id");
        }
        try {
            if (!proyectoRepo.existsById(idProyecto)){
                throw new ExceptionProyectoNoEncontrado("No se encontro el proyecto con el id proporcionado");
            }
            Boolean exist = repo.existsById(id);
            if (!exist){
                log.error("El id enviado no pertenece a ningun administrador existented");
                return false;
            }
            int modificar = repo.ModificarProyecto(id, idProyecto);
            if (modificar == 1) {
                return true;
            }else {
                log.error("No se actualizo el registro");
                return false;
            }
        } catch (Exception e) {
            log.error("Hubieron problemas intentando actualizar" + e.getMessage());
            throw new ExceptionAdministradoresUpdateFallida("Hubieron problemas intentando deshabilitar un administrador existente");
        }
    }

    public AdministradoresDTO eliminarAdmin(UUID id){
        AdministradoresEntity entity = repo.findById(id).orElseThrow(() -> new ExceptionAdministradorNoEncontrado("No se encontro el administrador con el id enviado"));
        repo.deleteById(id);
        return ConvertirADTO(entity);
    }
}
