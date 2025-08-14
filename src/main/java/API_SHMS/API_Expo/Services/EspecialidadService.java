package API_SHMS.API_Expo.Services;

import API_SHMS.API_Expo.Entities.EspecialidadEntity;
import API_SHMS.API_Expo.Models.DTO.EspecialidadDTO;
import API_SHMS.API_Expo.Repositories.EspecialidadRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class EspecialidadService {

    private final EspecialidadRepository repository;
    private final ModelMapper modelMapper;

    @Autowired
    public EspecialidadService(EspecialidadRepository repository, ModelMapper modelMapper) {
        this.repository = repository;
        this.modelMapper = modelMapper;
    }

    public List<EspecialidadDTO> getAll() {
        return repository.findAll().stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    public EspecialidadDTO getById(Integer id) {
        EspecialidadEntity entity = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Especialidad no encontrada"));
        return toDto(entity);
    }

    public EspecialidadDTO create(EspecialidadDTO dto) {
        EspecialidadEntity entity = toEntity(dto);
        EspecialidadEntity savedEntity = repository.save(entity);
        return toDto(savedEntity);
    }

    public EspecialidadDTO update(Integer id, EspecialidadDTO dto) {
        EspecialidadEntity entity = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Especialidad no encontrada"));

        modelMapper.map(dto, entity);
        EspecialidadEntity updatedEntity = repository.save(entity);
        return toDto(updatedEntity);
    }

    public void delete(Integer id) {
        repository.deleteById(id);
    }

    private EspecialidadDTO toDto(EspecialidadEntity entity) {
        return modelMapper.map(entity, EspecialidadDTO.class);
    }

    private EspecialidadEntity toEntity(EspecialidadDTO dto) {
        return modelMapper.map(dto, EspecialidadEntity.class);
    }
}