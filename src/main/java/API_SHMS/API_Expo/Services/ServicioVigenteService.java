package API_SHMS.API_Expo.Services;

import API_SHMS.API_Expo.Entities.ServicioVigenteEntity;
import API_SHMS.API_Expo.Exceptions.ServiciosVigentes.*;
import API_SHMS.API_Expo.Models.DTO.ServicioVigenteDTO;
import API_SHMS.API_Expo.Repositories.EstudiantesRepository;
import API_SHMS.API_Expo.Repositories.ProyectosRepository;
import API_SHMS.API_Expo.Repositories.ServicioVigenteRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Slf4j
@Service
public class ServicioVigenteService {

    @Autowired
    private ServicioVigenteRepository repository;

    @Autowired
    private EstudiantesRepository Estudianterepo;

    @Autowired
    private ProyectosRepository Proyectorepo;

    private Boolean comprobarEstudiante(Integer codigo){ return Estudianterepo.existsById(codigo); }

    private Boolean comprobarProyecto(UUID id){ return Proyectorepo.existsById(id); }

    public Page<ServicioVigenteDTO> getAll(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<ServicioVigenteEntity> entity = repository.findAll(pageable);
        return entity.map(this::toDto);
    }

    public ServicioVigenteDTO getById(UUID id) {
        ServicioVigenteEntity entity = repository.findById(id).orElseThrow(() -> new ExceptionServicioVigenteNoEncontrado("Servicio Vigente no encontrado con el Id proporcionado"));
        return toDto(entity);
    }

    public ServicioVigenteDTO create(ServicioVigenteDTO dto) {
        if(dto == null || dto.getEstado() == null || dto.getEstudianteId() == null || dto.getProyectoId() == null || !dto.getEstado()){
            throw new ExceptionServiciosCamposNoValidos("Los campos enviados no son validos o estan vacios");
        }
        if (!comprobarEstudiante(dto.getEstudianteId())){
            throw new ExceptionServicioEstudiateNoEncontrado("El codigo de estudiante enviado no existe");
        }
        if (!comprobarProyecto(dto.getProyectoId())){
            throw new ExceptionSevicioProyectoNoEncontrado("El id de proyecto enviado no coincide con ningun proyecto");
        }
        try{
            ServicioVigenteEntity entity = toEntity(dto);
            ServicioVigenteEntity savedEntity = repository.save(entity);
            return toDto(savedEntity);
        } catch (Exception e) {
            log.error("Hubo un error intentando insertar el servicio vigente" + e.getMessage());
            throw new ExceptionServiciosInsertar("Hubieron problemas al intentar insertar un nuevo servicio vigente");
        }
    }

    public ServicioVigenteDTO update(UUID id, ServicioVigenteDTO dto) {
        if(dto == null || dto.getEstado() == null || dto.getEstudianteId() == null || dto.getProyectoId() == null){
            throw new ExceptionServiciosCamposNoValidos("Los campos enviados no son validos o estan vacios");
        }
        if (!comprobarEstudiante(dto.getEstudianteId())){
            throw new ExceptionServicioEstudiateNoEncontrado("El codigo de estudiante enviado no existe");
        }
        if (!comprobarProyecto(dto.getProyectoId())){
            throw new ExceptionSevicioProyectoNoEncontrado("El id de proyecto enviado no coincide con ningun proyecto");
        }
        try{
            ServicioVigenteEntity entity = repository.findById(id).orElseThrow(() -> new ExceptionServicioVigenteNoEncontrado("Servicio Vigente no encontrado con el Id proporcionado"));
            entity.setProyectoId(dto.getProyectoId());
            entity.setEstudianteId(dto.getEstudianteId());
            entity.setEstado(dto.getEstado());

            ServicioVigenteEntity update = repository.save(entity);
            return toDto(update);
        } catch (Exception e) {
            log.error("Hubo un error intentando actualizar el servicio vigente" + e.getMessage());
            throw new ExceptionServiciosUpdate("Hubieron problemas intentando actualizar la informacion del Servicio Vigente");
        }
    }

    public ServicioVigenteDTO delete(UUID id) {
        ServicioVigenteEntity entity = repository.findById(id).orElseThrow(() -> new ExceptionServicioVigenteNoEncontrado("Servicio Vigente no encontrado con el Id proporcionado"));
        repository.deleteById(id);
        return toDto(entity);
    }

    private ServicioVigenteDTO toDto(ServicioVigenteEntity entity) {
        ServicioVigenteDTO json = new ServicioVigenteDTO();
        json.setId(entity.getId());
        json.setProyectoId(entity.getProyectoId());
        json.setEstudianteId(entity.getEstudianteId());
        json.setEstado(entity.getEstado());
        return json;
    }

    private ServicioVigenteEntity toEntity(ServicioVigenteDTO dto) {
        ServicioVigenteEntity entity = new ServicioVigenteEntity();
        if (dto.getId() != null) {
            entity.setId(dto.getId());
        } else {
            entity.setId(UUID.randomUUID());
        }
        entity.setProyectoId(dto.getProyectoId());
        entity.setEstudianteId(dto.getEstudianteId());
        entity.setEstado(dto.getEstado());
        return entity;
    }
}