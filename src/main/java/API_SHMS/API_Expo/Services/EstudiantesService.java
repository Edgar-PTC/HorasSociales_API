package API_SHMS.API_Expo.Services;

import API_SHMS.API_Expo.Entities.EspecialidadEntity;
import API_SHMS.API_Expo.Entities.EstudiantesEntity;
import API_SHMS.API_Expo.Entities.UsuariosEntity;
import API_SHMS.API_Expo.Exceptions.Estudiantes.*;
import API_SHMS.API_Expo.Models.DTO.EstudiantesDTO;
import API_SHMS.API_Expo.Repositories.EspecialidadRepository;
import API_SHMS.API_Expo.Repositories.EstudiantesRepository;
import API_SHMS.API_Expo.Repositories.UsuariosRepository;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Slf4j
@Service
public class EstudiantesService {

    @Autowired
    private EstudiantesRepository repo;

    @Autowired
    private EspecialidadRepository repoEspecialidad;

    @Autowired
    private UsuariosRepository repoUsuario;

    private EspecialidadEntity buscarEspecialidad(Integer idEspecialidad){
        return repoEspecialidad.findById(idEspecialidad).orElseThrow(() -> new ExceptionEspecialidadNoEncontrada("La Especialidad no se encontro"));
    }

    private UsuariosEntity buscarUsuario(UUID idUsuario){
        return repoUsuario.findById(idUsuario).orElseThrow(() -> new ExceptionEstudianteUsuarioNoEncontrado("La Especialidad no se encontro"));
    }

    private EstudiantesEntity ConvertirEstudiantesAEntity(EstudiantesDTO json){
        EstudiantesEntity entity = new EstudiantesEntity();
        entity.setCodigo(json.getCodigo());
        entity.setNombre(json.getNombre());
        entity.setApellido(json.getApellido());
        entity.setAño_academico(json.getAño_academico());
        entity.setEspecialidad(buscarEspecialidad(json.getEspecialidad()));
        entity.setSeccion_academica(json.getSeccion_academica());
        entity.setFoto(json.getFoto());
        entity.setUsuario(buscarUsuario(json.getUsuario()));
        entity.setEstado(json.getEstado());
        return entity;
    }
    
    private EstudiantesDTO ConvertirEstudiantesADTO(EstudiantesEntity entity){
        EstudiantesDTO dto = new EstudiantesDTO();
        dto.setCodigo(entity.getCodigo());
        dto.setNombre(entity.getNombre());
        dto.setApellido(entity.getApellido());
        dto.setAño_academico(entity.getAño_academico());
        dto.setEspecialidad(entity.getEspecialidad().getId());
        dto.setNombre_Especialidad(entity.getEspecialidad().getNombre());
        dto.setCoordinador(entity.getEspecialidad().getOrientador());
        dto.setSeccion_academica(entity.getSeccion_academica());
        dto.setFoto(entity.getFoto());
        dto.setUsuario(entity.getUsuario().getId());
        dto.setCorreo_electronico(entity.getUsuario().getCorreo());
        dto.setEstado(entity.getEstado());
        return dto;
    }

    public Page<EstudiantesDTO> traerEstudiantes(int page, int size){
        Pageable pageable = PageRequest.of(page, size);
        Page<EstudiantesEntity> estudiantes = repo.findAll(pageable);
        return estudiantes.map(this::ConvertirEstudiantesADTO);
    }

    public EstudiantesDTO getIDEstudiante(Integer codigo) {
        EstudiantesEntity entity = repo.findById(codigo).orElseThrow(() -> new ExceptionEstudianteNoEncontrado("Estudiante no encontrado con el codigo proporcionado"));
        return ConvertirEstudiantesADTO(entity);
    }

    public Page<EstudiantesDTO> getEstudiantesByEspecialidad(Integer Especialidad, int page, int size){
        if (Especialidad == null){
            throw new ExceptionCamposFiltradosIncompletos("No se puso realizar la filtracion debido a que faltaron datos");
        }
        Pageable pageable = PageRequest.of(page, size);
        Page<EstudiantesEntity> respuesta = repo.findByEspecialidad(Especialidad, pageable);
        if(respuesta == null){
            throw new ExceptionFiltracionFallida("No se encontraron los estudiantes con el id de especialidad proporcionado");
        }
        return respuesta.map(this::ConvertirEstudiantesADTO);
    }

    public Page<EstudiantesDTO> getEstudiantesByNombre(String nombre, int page, int size) {
        if (nombre == null){
            throw new ExceptionCamposFiltradosIncompletos("No se puso realizar la filtracion debido a que faltaron datos");
        }
        Pageable pageable = PageRequest.of(page, size);
        Page<EstudiantesEntity> respuesta = repo.findByNombre(nombre, pageable);
        if(respuesta == null){
            throw new ExceptionFiltracionFallida("No se encontraron los estudiantes con el id de especialidad proporcionado");
        }
        return respuesta.map(this::ConvertirEstudiantesADTO);
    }

    public EstudiantesDTO crearEstudiante(@Valid EstudiantesDTO json) {
        if (json == null || json.getCodigo() == null || json.getNombre().isEmpty() || json.getApellido().isEmpty() || json.getAño_academico().isEmpty() || json.getSeccion_academica().isEmpty() || json.getFoto().isEmpty()){
            throw new ExceptionEstudiantesCamposNoValidos("No olvides en llenar los campos que no pueden faltar");
        }
        try{
            EstudiantesEntity entity = ConvertirEstudiantesAEntity(json);
            EstudiantesEntity respuesta = repo.save(entity);
            return ConvertirEstudiantesADTO(respuesta);
        }catch (Exception e){
            log.error("Hubieron problemas para agregar el nuevo Estudiante" + e.getMessage());
            throw new ExceptionAgregarEstudiante("Hubo errores en agregar el nuevo Estudiante");
        }
    }

    public EstudiantesDTO actualizarInfoEstudiante(Integer codigo, @Valid EstudiantesDTO json) {
        if (json == null || json.getNombre().isEmpty() || json.getApellido().isEmpty() || json.getAño_academico().isEmpty() || json.getSeccion_academica().isEmpty() || json.getFoto().isEmpty()) {
            throw new ExceptionEstudiantesCamposNoValidos("Los datos no son validos para ser actualizados");
        }
        try{
            EstudiantesEntity entity = repo.findById(codigo).orElseThrow(() -> new ExceptionEstudianteNoEncontrado("No se encontro el estudiante con el codigo proporcionado"));
            entity.setNombre(json.getNombre());
            entity.setApellido(json.getApellido());
            entity.setAño_academico(json.getAño_academico());
            entity.setEspecialidad(buscarEspecialidad(json.getEspecialidad()));
            entity.setSeccion_academica(json.getSeccion_academica());
            entity.setFoto(json.getFoto());
            entity.setUsuario(buscarUsuario(json.getUsuario()));
            entity.setEstado(json.getEstado());

            EstudiantesEntity updateEstudiante = repo.save(entity);
            return ConvertirEstudiantesADTO(updateEstudiante);
        }catch (Exception e){
            log.error("Hubieron problemas para actualizar la informacion de un estudiante" + e.getMessage());
            throw new ExceptionActualizarEstudiante("Hubo errores en actualizar la informacion del estudiante");
        }
    }

    public EstudiantesDTO eliminarEstudiante(Integer codigo) {
        EstudiantesEntity entity = repo.findById(codigo).orElseThrow(() -> new ExceptionEstudianteNoEncontrado("No se encontro el estudiante con el codigo proporcionado"));
        repo.deleteById(codigo);
        return ConvertirEstudiantesADTO(entity);
    }
}
