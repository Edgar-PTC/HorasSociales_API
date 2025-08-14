package API_SHMS.API_Expo.Services;

import API_SHMS.API_Expo.Entities.ServicioVigenteEntity;
import API_SHMS.API_Expo.Models.DTO.ServicioVigenteDTO;
import API_SHMS.API_Expo.Repositories.ServicioVigenteRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class ServicioVigenteService {

    private final ServicioVigenteRepository repository;
    private final ModelMapper modelMapper;

    @Autowired
    public ServicioVigenteService(ServicioVigenteRepository repository, ModelMapper modelMapper) {
        this.repository = repository;
        this.modelMapper = modelMapper;
    }

    public List<ServicioVigenteDTO> getAll() {
        return repository.findAll().stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    public ServicioVigenteDTO getById(UUID id) {
        ServicioVigenteEntity entity = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Servicio Vigente no encontrado"));
        return toDto(entity);
    }

    public ServicioVigenteDTO create(ServicioVigenteDTO dto) {
        ServicioVigenteEntity entity = toEntity(dto);
        ServicioVigenteEntity savedEntity = repository.save(entity);
        return toDto(savedEntity);
    }

    public ServicioVigenteDTO update(UUID id, ServicioVigenteDTO dto) {
        ServicioVigenteEntity entity = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Servicio Vigente no encontrado"));

        modelMapper.map(dto, entity);
        ServicioVigenteEntity updatedEntity = repository.save(entity);
        return toDto(updatedEntity);
    }

    public void delete(UUID id) {
        repository.deleteById(id);
    }

    private ServicioVigenteDTO toDto(ServicioVigenteEntity entity) {
        return modelMapper.map(entity, ServicioVigenteDTO.class);
    }

    private ServicioVigenteEntity toEntity(ServicioVigenteDTO dto) {
        return modelMapper.map(dto, ServicioVigenteEntity.class);
    }
}