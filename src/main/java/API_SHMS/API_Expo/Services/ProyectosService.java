package API_SHMS.API_Expo.Services;

import API_SHMS.API_Expo.Entities.ProyectosEntity;
import API_SHMS.API_Expo.Exceptions.ExceptionProyectoNoCreado;
import API_SHMS.API_Expo.Models.DTO.ProyectosDTO;
import API_SHMS.API_Expo.Repositories.ProyectosRepository;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

import java.util.UUID;

@Slf4j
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
        if (dto.getId() != null) {
            entity.setId(dto.getId());
        } else {
            entity.setId(UUID.randomUUID());
        }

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

    public ProyectosDTO insertProyecto(@Valid ProyectosDTO json) {
        //Validar los datos
        if (json == null || json.getNombre() == null || json.getNombre().isEmpty() || json.getConcepto() == null || json.getConcepto().isEmpty()){
            throw new IllegalArgumentException("No olvide en llenar los campos indispensables");
        }
        try{
            ProyectosEntity entity = ConvertirProyectosAEntity(json);
            System.out.println("Antes de guardar proyecto: " + entity);
            System.out.println("ID: " + entity.getId());
            ProyectosEntity respuesta =repo.save(entity);
            return ConvertirProyectosADTO(respuesta);
        } catch (Exception e){
            log.error("Error al registrar el nuevo proyecto: " + e.getMessage());
            throw new ExceptionProyectoNoCreado("Error al registrar el nuevo proyecto");
        }
    }
}
