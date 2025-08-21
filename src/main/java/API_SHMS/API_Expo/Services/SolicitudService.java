package API_SHMS.API_Expo.Services;

import API_SHMS.API_Expo.Entities.EstudiantesEntity;
import API_SHMS.API_Expo.Entities.ProyectosEntity;
import API_SHMS.API_Expo.Entities.SolicitudEntity;
import API_SHMS.API_Expo.Exceptions.Estudiantes.ExceptionEstudianteNoEncontrado;
import API_SHMS.API_Expo.Exceptions.Proyectos.ExceptionProyectoNoEncontrado;
import API_SHMS.API_Expo.Exceptions.Solicitudes.*;
import API_SHMS.API_Expo.Models.DTO.SolicitudDTO;
import API_SHMS.API_Expo.Repositories.EstudiantesRepository;
import API_SHMS.API_Expo.Repositories.ProyectosRepository;
import API_SHMS.API_Expo.Repositories.SolicitudRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.UUID;

@Slf4j
@Service
public class SolicitudService {

    @Autowired
    private SolicitudRepository repository;

    @Autowired
    private EstudiantesRepository Estudianterepo;

    @Autowired
    private ProyectosRepository Proyectorepo;

    private Boolean comprobarEstudiante(Integer codigo){ return Estudianterepo.existsById(codigo); }

    private Boolean comprobarProyecto(UUID id){ return Proyectorepo.existsById(id); }

    private EstudiantesEntity buscarEstudiante(Integer codigo){
        return Estudianterepo.findById(codigo).orElseThrow(() -> new ExceptionEstudianteNoEncontrado("No se encontro el estudiante con el id proporcionado"));
    }

    private ProyectosEntity buscarProyecto(UUID id){
        return Proyectorepo.findById(id).orElseThrow(() -> new ExceptionProyectoNoEncontrado("No se encontro el proyecto con el id proporcionado"));
    }

    public Page<SolicitudDTO> getAll(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<SolicitudEntity> entity = repository.findAll(pageable);
        return entity.map(this::toDto);
    }

    public Page<SolicitudDTO> getAllAprovados(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<SolicitudEntity> entity = repository.findAllAproved(pageable);
        return entity.map(this::toDto);
    }

    public Page<SolicitudDTO> getAllPendientes(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<SolicitudEntity> entity = repository.findAllPendient(pageable);
        return entity.map(this::toDto);
    }

    public SolicitudDTO getById(UUID id) {
        SolicitudEntity entity = repository.findById(id).orElseThrow(() -> new ExceptionSolicitudNoEncontrada("No se encontro la Solicitud con el id proporcionado"));
        return toDto(entity);
    }

    public SolicitudDTO getByEstudiante(Integer codigo) {
        if (!comprobarEstudiante(codigo)){
            throw new ExceptionSolicitudEstudianteNoValido("El codigo de estudiante enviado no existe");
        }
        SolicitudEntity entity = repository.findByNombre(codigo);
        return toDto(entity);
    }

    public SolicitudDTO create(SolicitudDTO json) {
        if (json == null || json.getEstudianteId() == null || json.getProyectoId() == null || json.getFechaSolicitud() == null || json.getAprobacion()){
            throw new ExceptionSolicitudesCamposNoValidos("Los campos enviados no son validos o estan incompletos");
        }
        if (!comprobarEstudiante(json.getEstudianteId())){
            throw new ExceptionSolicitudEstudianteNoValido("El codigo de estudiante enviado no existe");
        }
        if (!comprobarProyecto(json.getProyectoId())){
            throw new ExceptionSolicitudProyectoNoEncontrado("El id de proyecto enviado no coincide con ningun proyecto");
        }
        try{
            SolicitudEntity entity = toEntity(json);
            SolicitudEntity savedEntity = repository.save(entity);
            return toDto(savedEntity);
        } catch (Exception e) {
            log.error("Hubieron problemas insertando la solicitud" + e.getMessage());
            throw new ExceptionSolicitudesInsertar("Hubieron problemas intentando insertar la solicitud");
        }
    }

    public SolicitudDTO update(UUID id, SolicitudDTO dto) {
        if (dto == null || dto.getEstudianteId() == null || dto.getProyectoId() == null || dto.getFechaSolicitud() == null){
            throw new ExceptionSolicitudesCamposNoValidos("Los campos enviados no son validos o estan incompletos");
        }
        if (!comprobarEstudiante(dto.getEstudianteId())){
            throw new ExceptionSolicitudEstudianteNoValido("El codigo de estudiante enviado no existe");
        }
        if (!comprobarProyecto(dto.getProyectoId())){
            throw new ExceptionSolicitudProyectoNoEncontrado("El id de proyecto enviado no coincide con ningun proyecto");
        }
        try{
            SolicitudEntity entity = repository.findById(id).orElseThrow(() -> new ExceptionSolicitudNoEncontrada("No se encontro la Solicitud con el id proporcionado"));
            entity.setEstudiante(buscarEstudiante(dto.getEstudianteId()));
            entity.setProyecto(buscarProyecto(dto.getProyectoId()));
            if (dto.getFechaSolicitud() != null){
                entity.setFechaSolicitud(dto.getFechaSolicitud());
            }else {
                entity.setFechaSolicitud(LocalDate.now());
            }
            entity.setAprobacion(dto.getAprobacion());

            SolicitudEntity updatedEntity = repository.save(entity);
            return toDto(updatedEntity);
        } catch (Exception e) {
            log.error("Hubieron problemas intentando actualizar la informacion de la solicitud" + e.getMessage());
            throw new ExceptionSolicitudesUpdate("Hubieron problemas intentando actualizar la informacion de una solicitud");
        }
    }

    public SolicitudDTO delete(UUID id) {
        SolicitudEntity entity = repository.findById(id).orElseThrow(() -> new ExceptionSolicitudNoEncontrada("No se encontro la Solicitud con el id proporcionado"));
        repository.deleteById(id);
        return toDto(entity);
    }

    private SolicitudDTO toDto(SolicitudEntity entity) {
        SolicitudDTO json = new SolicitudDTO();
        json.setId(entity.getId());
        json.setEstudianteId(entity.getEstudiante().getCodigo());
        json.setNombreEstudiante(entity.getEstudiante().getNombre());
        json.setApellidoEstudiante(entity.getEstudiante().getApellido());
        json.setEspecialidadEstudiante(entity.getEstudiante().getEspecialidad().getNombre());
        json.setProyectoId(entity.getProyecto().getId());
        json.setProyectoNombre(entity.getProyecto().getNombre());
        json.setFechaSolicitud(entity.getFechaSolicitud());
        json.setAprobacion(entity.getAprobacion());
        return json;
    }

    private SolicitudEntity toEntity(SolicitudDTO dto) {
        SolicitudEntity entity = new SolicitudEntity();
        if (dto.getId() != null) {
            entity.setId(dto.getId());
        } else {
            entity.setId(UUID.randomUUID());
        }
        entity.setEstudiante(buscarEstudiante(dto.getEstudianteId()));
        entity.setProyecto(buscarProyecto(dto.getProyectoId()));
        if (dto.getFechaSolicitud() != null){
            entity.setFechaSolicitud(dto.getFechaSolicitud());
        }else {
            entity.setFechaSolicitud(LocalDate.now());
        }
        entity.setAprobacion(dto.getAprobacion());
        return entity;
    }
}