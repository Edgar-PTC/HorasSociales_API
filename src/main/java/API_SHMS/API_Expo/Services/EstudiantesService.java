package API_SHMS.API_Expo.Services;

import API_SHMS.API_Expo.Entities.EstudiantesEntity;
import API_SHMS.API_Expo.Entities.ProyectosEntity;
import API_SHMS.API_Expo.Models.DTO.EstudiantesDTO;
import API_SHMS.API_Expo.Repositories.EstudiantesRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class EstudiantesService {

    @Autowired
    private EstudiantesRepository repo;

    private EstudiantesEntity ConvertirEstudiantesAEntity(EstudiantesDTO json){
        EstudiantesEntity entity = new EstudiantesEntity();
        entity.setId(json.getId());
        entity.setNombre(json.getNombre());
        entity.setApellido(json.getApellido());
        entity.setAño_academico(json.getAño_academico());
        entity.setEspecialidad(json.getEspecialidad());
        entity.setSeccion_academica(json.getSeccion_academica());
        entity.setFoto(json.getFoto());
        entity.setUsuario(json.getUsuario());
        entity.setEstado(json.getEstado());
        return entity;
    }
    
    private EstudiantesDTO ConvertirEstudiantesADTO(EstudiantesEntity entity){
        EstudiantesDTO dto = new EstudiantesDTO();
        dto.setId(entity.getId());
        dto.setNombre(entity.getNombre());
        dto.setApellido(entity.getApellido());
        dto.setAño_academico(entity.getAño_academico());
        dto.setEspecialidad(entity.getEspecialidad());
        dto.setSeccion_academica(entity.getSeccion_academica());
        dto.setFoto(entity.getFoto());
        dto.setUsuario(entity.getUsuario());
        dto.setEstado(entity.getEstado());
        return dto;
    }

    public Page<EstudiantesDTO> traerEstudiantes(int page, int size){
        Pageable pageable = PageRequest.of(page, size);
        Page<EstudiantesEntity> proyectos = repo.findAll(pageable);
        return proyectos.map(this::ConvertirEstudiantesADTO);
    }
}
