package API_SHMS.API_Expo.Services;

import API_SHMS.API_Expo.Entities.ServicioVigenteEntity;
import API_SHMS.API_Expo.Models.DTO.ServicioVigenteDTO;
import API_SHMS.API_Expo.Repositories.ServicioVigenteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class ServicioVigenteService {
    @Autowired
    private ServicioVigenteRepository repository;

    public List<ServicioVigenteDTO> getAllServiciosVigentes() {
        return repository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public ServicioVigenteDTO createServicioVigente(ServicioVigenteDTO dto) {
        ServicioVigenteEntity entity = convertToEntity(dto);
        entity.setIdServicioVigente(UUID.randomUUID());
        entity = repository.save(entity);
        return convertToDTO(entity);
    }

    private ServicioVigenteDTO convertToDTO(ServicioVigenteEntity entity) {
        ServicioVigenteDTO dto = new ServicioVigenteDTO();
        dto.setIdServicioVigente(entity.getIdServicioVigente());
        dto.setIdProyecto(entity.getIdProyecto());
        dto.setIdEstudiante(entity.getIdEstudiante());
        dto.setEstadoServicioVigente(entity.getEstadoServicioVigente());
        return dto;
    }

    private ServicioVigenteEntity convertToEntity(ServicioVigenteDTO dto) {
        ServicioVigenteEntity entity = new ServicioVigenteEntity();
        entity.setIdProyecto(dto.getIdProyecto());
        entity.setIdEstudiante(dto.getIdEstudiante());
        entity.setEstadoServicioVigente(dto.getEstadoServicioVigente());
        return entity;
    }
}
