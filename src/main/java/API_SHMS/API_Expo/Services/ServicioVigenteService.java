package API_SHMS.API_Expo.Services;

import API_SHMS.API_Expo.Entities.EstudiantesEntity;
import API_SHMS.API_Expo.Entities.ProyectosEntity;
import API_SHMS.API_Expo.Entities.ServicioVigenteEntity;
import API_SHMS.API_Expo.Exceptions.Estudiantes.ExceptionEstudianteNoEncontrado;
import API_SHMS.API_Expo.Exceptions.ServiciosVigentes.ExceptionFiltracionFallidaServicios;
import API_SHMS.API_Expo.Exceptions.Proyectos.ExceptionProyectoNoEncontrado;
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

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Slf4j
@Service
public class ServicioVigenteService {

    @Autowired
    private ServicioVigenteRepository repository;

    @Autowired
    private EstudiantesRepository Estudianterepo;

    @Autowired
    private ProyectosRepository Proyectorepo;

    private EstudiantesEntity buscarEstudiante(Integer codigo){
        return Estudianterepo.findById(codigo).orElseThrow(() -> new ExceptionEstudianteNoEncontrado("No se encontro el estudiante con el id proporcionado"));
    }

    private ProyectosEntity buscarProyecto(UUID id){
        return Proyectorepo.findById(id).orElseThrow(() -> new ExceptionProyectoNoEncontrado("No se encontro el proyecto con el id proporcionado"));
    }

    public Page<ServicioVigenteDTO> getAll(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<ServicioVigenteEntity> entity = repository.findAll(pageable);
        return entity.map(this::toDto);
    }

    public ServicioVigenteDTO getById(UUID id) {
        ServicioVigenteEntity entity = repository.findById(id).orElseThrow(() -> new ExceptionServicioVigenteNoEncontrado("Servicio Vigente no encontrado con el Id proporcionado"));
        return toDto(entity);
    }

    public List<ServicioVigenteDTO> getByNombre(Integer codigo) {
        if (buscarEstudiante(codigo) == null){
            throw new ExceptionEstudianteNoEncontrado("No se encontro el estudiante con el id proporcionado");
        }
        List<ServicioVigenteEntity> entity = repository.findByEstudiante(true, codigo);
        return entity.stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }
    public Page<ServicioVigenteDTO> getByProyecto(UUID idProyecto, int page, int size) {
        if (buscarProyecto(idProyecto) == null){
            throw new ExceptionProyectoNoEncontrado("No se encontro el proyecto con el id proporcionado");
        }
        Pageable pageable = PageRequest.of(page, size);
        Page<ServicioVigenteEntity> respuesta = repository.findByProyecto(true, idProyecto, pageable);
        if (respuesta == null){
            throw new ExceptionFiltracionFallidaServicios("No se encontraron los servicios con el id del proyecto proporcionado");
        }
        return respuesta.map(this::toDto);
    }

    public long ContarServicios(UUID id){
        if(id == null){
            throw new ExceptionServiciosCamposNoValidos("Los campos enviados no son validos o estan vacios");
        }
        try{
            if (buscarProyecto(id) == null){
                throw new ExceptionProyectoNoEncontrado("No se encontro el proyecto con el id proporcionado");
            }
            return repository.contarServiciosProyecto(id, true);
        } catch (Exception e) {
            log.error("Hubo un error intentando contar los servicios vigentes" + e.getMessage());
            throw new ExceptionServiciosInsertar("Hubieron problemas al intentar contar cuantos servicios vigentes del proyecto hay");
        }
    }

    public ServicioVigenteDTO create(ServicioVigenteDTO dto) {
        if(dto == null || dto.getEstado() == null || dto.getEstudianteId() == null || dto.getProyectoId() == null || !dto.getEstado()){
            throw new ExceptionServiciosCamposNoValidos("Los campos enviados no son validos o estan vacios");
        }
        try{
            Integer codigo = dto.getEstudianteId();
            int deshabilitarServicios = repository.DeshabilitarServicios(codigo);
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
        try{
            ServicioVigenteEntity entity = repository.findById(id).orElseThrow(() -> new ExceptionServicioVigenteNoEncontrado("Servicio Vigente no encontrado con el Id proporcionado"));
            entity.setProyecto(buscarProyecto(dto.getProyectoId()));
            entity.setEstudiante(buscarEstudiante(dto.getEstudianteId()));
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
        json.setProyectoId(entity.getProyecto().getId());
        json.setProyecto_nombre(entity.getProyecto().getNombre());
        json.setEstudianteId(entity.getEstudiante().getCodigo());
        json.setNombre_estudiante(entity.getEstudiante().getNombre());
        json.setApellido_estudiante(entity.getEstudiante().getApellido());
        json.setEstado(entity.getEstado());
        json.setEspecialidad(entity.getEstudiante().getEspecialidad().getNombre());
        json.setFoto_perfil(entity.getEstudiante().getFoto());
        json.setProyecto_icono(entity.getProyecto().getIcono());
        return json;
    }

    private ServicioVigenteEntity toEntity(ServicioVigenteDTO dto) {
        ServicioVigenteEntity entity = new ServicioVigenteEntity();
        if (dto.getId() != null) {
            entity.setId(dto.getId());
        } else {
            entity.setId(UUID.randomUUID());
        }
        entity.setProyecto(buscarProyecto(dto.getProyectoId()));
        entity.setEstudiante(buscarEstudiante(dto.getEstudianteId()));
        entity.setEstado(dto.getEstado());
        return entity;
    }
}