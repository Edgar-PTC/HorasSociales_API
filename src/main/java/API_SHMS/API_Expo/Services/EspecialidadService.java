package API_SHMS.API_Expo.Services;

import API_SHMS.API_Expo.Entities.EspecialidadEntity;
import API_SHMS.API_Expo.Models.DTO.EspecialidadDTO;
import API_SHMS.API_Expo.Repositories.EspecialidadRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class EspecialidadService {
    @Autowired
    private EspecialidadRepository repository;

    public List<EspecialidadDTO> getAllEspecialidades() {
        return repository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public EspecialidadDTO createEspecialidad(EspecialidadDTO dto) {
        EspecialidadEntity entity = convertToEntity(dto);
        entity = repository.save(entity);
        return convertToDTO(entity);
    }

    private EspecialidadDTO convertToDTO(EspecialidadEntity entity) {
        EspecialidadDTO dto = new EspecialidadDTO();
        dto.setIdEspecialidad(entity.getIdEspecialidad());
        dto.setNombreEspecialidad(entity.getNombreEspecialidad());
        dto.setGrupoTecnicoEspecialidad(entity.getGrupoTecnicoEspecialidad());
        dto.setOrientadorEspecialidad(entity.getOrientadorEspecialidad());
        return dto;
    }

    private EspecialidadEntity convertToEntity(EspecialidadDTO dto) {
        EspecialidadEntity entity = new EspecialidadEntity();
        entity.setIdEspecialidad(dto.getIdEspecialidad());
        entity.setNombreEspecialidad(dto.getNombreEspecialidad());
        entity.setGrupoTecnicoEspecialidad(dto.getGrupoTecnicoEspecialidad());
        entity.setOrientadorEspecialidad(dto.getOrientadorEspecialidad());
        return entity;
    }
}
