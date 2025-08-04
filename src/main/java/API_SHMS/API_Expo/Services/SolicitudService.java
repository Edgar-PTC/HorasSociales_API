package API_SHMS.API_Expo.Services;


import API_SHMS.API_Expo.Entities.SolicitudEntity;
import API_SHMS.API_Expo.Models.DTO.SolicitudDTO;
import API_SHMS.API_Expo.Repositories.SolicitudRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class SolicitudService {

    private final SolicitudRepository repository;
    private final ModelMapper modelMapper;

    @Autowired
    public SolicitudService(SolicitudRepository repository, ModelMapper modelMapper) {
        this.repository = repository;
        this.modelMapper = modelMapper;
    }

    public List<SolicitudDTO> getAll() {
        return repository.findAll().stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    public SolicitudDTO getById(UUID id) {
        SolicitudEntity entity = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Solicitud no encontrada"));
        return toDto(entity);
    }

    public SolicitudDTO create(SolicitudDTO dto) {
        SolicitudEntity entity = toEntity(dto);
        entity.setFechaSolicitud(LocalDate.now());
        SolicitudEntity savedEntity = repository.save(entity);
        return toDto(savedEntity);
    }

    public SolicitudDTO update(UUID id, SolicitudDTO dto) {
        SolicitudEntity entity = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Solicitud no encontrada"));

        modelMapper.map(dto, entity);
        SolicitudEntity updatedEntity = repository.save(entity);
        return toDto(updatedEntity);
    }

    public void delete(UUID id) {
        repository.deleteById(id);
    }

    private SolicitudDTO toDto(SolicitudEntity entity) {
        return modelMapper.map(entity, SolicitudDTO.class);
    }

    private SolicitudEntity toEntity(SolicitudDTO dto) {
        return modelMapper.map(dto, SolicitudEntity.class);
    }
}