package API_SHMS.API_Expo.Services;

import API_SHMS.API_Expo.Entities.SolicitudEntity;
import API_SHMS.API_Expo.Models.DTO.SolicitudDTO;
import API_SHMS.API_Expo.Repositories.SolicitudRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class SolicitudService {
    @Autowired
    private SolicitudRepository repository;

    public List<SolicitudDTO> getAllSolicitudes() {
        return repository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public SolicitudDTO createSolicitud(SolicitudDTO dto) {
        SolicitudEntity entity = convertToEntity(dto);
        entity.setIdSolicitud(UUID.randomUUID());
        entity.setFechaSolicitud(LocalDate.now());
        entity = repository.save(entity);
        return convertToDTO(entity);
    }

    private SolicitudDTO convertToDTO(SolicitudEntity entity) {
        SolicitudDTO dto = new SolicitudDTO();
        dto.setIdSolicitud(entity.getIdSolicitud());
        dto.setIdEstudiante(entity.getIdEstudiante());
        dto.setIdProyecto(entity.getIdProyecto());
        dto.setFechaSolicitud(entity.getFechaSolicitud());
        dto.setAprobacion(entity.getAprobacion());
        return dto;
    }

    private SolicitudEntity convertToEntity(SolicitudDTO dto) {
        SolicitudEntity entity = new SolicitudEntity();
        entity.setIdEstudiante(dto.getIdEstudiante());
        entity.setIdProyecto(dto.getIdProyecto());
        entity.setAprobacion(dto.getAprobacion());
        return entity;
    }
}
