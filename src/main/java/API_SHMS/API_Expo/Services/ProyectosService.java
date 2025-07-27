package API_SHMS.API_Expo.Services;

import API_SHMS.API_Expo.Entities.ProyectosEntity;
import API_SHMS.API_Expo.Models.DTO.ProyectosDTO;
import API_SHMS.API_Expo.Repositories.ProyectosRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProyectosService {

    @Autowired
    private ProyectosRepository repo;

    private ProyectosDTO ConvertirProyectosADTO(ProyectosEntity entity){
        ProyectosDTO dto = new ProyectosDTO();
        dto.setId(entity.getId());
        dto.setNombre(entity.getNombre());
        dto.setConcepto(entity.getConcepto());
        dto.setVigencia(entity.getVigencia());
        dto.setCupos(entity.getCupos());
        dto.setIcono(entity.getIcono());
        dto.setImg_muestra(entity.getImg_muestra());
        return dto;
    }

    private ProyectosEntity ConvertirProyectosAEntity(ProyectosDTO dto){
        ProyectosEntity entity = new ProyectosEntity();
        entity.setId(dto.getId());
        entity.setNombre(dto.getNombre());
        entity.setConcepto(dto.getConcepto());
        entity.setVigencia(dto.getVigencia());
        entity.setCupos(dto.getCupos());
        entity.setIcono(dto.getIcono());
        entity.setImg_muestra(dto.getImg_muestra());
        return entity;
    }

    public List<ProyectosDTO> getAllProyectos() {
        List<ProyectosEntity> proyectos = repo.findAll();
        return proyectos.stream()
                .map(this::ConvertirProyectosADTO)
                .collect(Collectors.toList());
    }
}
