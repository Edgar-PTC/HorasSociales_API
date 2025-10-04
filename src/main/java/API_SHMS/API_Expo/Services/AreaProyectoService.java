package API_SHMS.API_Expo.Services;

import API_SHMS.API_Expo.Entities.AreaProyectoEntity;
import API_SHMS.API_Expo.Exceptions.AreasProyectos.ExceptionAreaProyectoActualizar;
import API_SHMS.API_Expo.Exceptions.AreasProyectos.ExceptionAreaProyectoCamposNoValidos;
import API_SHMS.API_Expo.Exceptions.AreasProyectos.ExceptionAreaProyectoInsertar;
import API_SHMS.API_Expo.Exceptions.AreasProyectos.ExceptionAreaProyectoNoEncontrado;
import API_SHMS.API_Expo.Models.DTO.AreaProyectoDTO;
import API_SHMS.API_Expo.Repositories.AreaProyectoRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
public class AreaProyectoService {
    @Autowired
    private AreaProyectoRepository repository;

    public Page<AreaProyectoDTO> getAll(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<AreaProyectoEntity> traer = repository.findAll(pageable);
        return traer.map(this::toDto);
    }

    public AreaProyectoDTO getById(Integer id) {
        AreaProyectoEntity entity = repository.findById(id).orElseThrow(() -> new ExceptionAreaProyectoNoEncontrado("Especialidad no encontrada"));
        return toDto(entity);
    }

    public List<AreaProyectoDTO> cargarAreasProyectos(){
        List<AreaProyectoEntity> entity = repository.findAll();
        return entity.stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    public AreaProyectoDTO create(AreaProyectoDTO dto) {
        if(dto == null){
            throw new ExceptionAreaProyectoCamposNoValidos("Los campos enviados estan vacios o no son validos");
        }
        try{
            AreaProyectoEntity entity = toEntity(dto);
            AreaProyectoEntity savedEntity = repository.save(entity);
            return toDto(savedEntity);
        }catch (Exception e){
            log.error("Hubieron porblemas al intentar insertar la nueva especialidad" + e.getMessage());
            throw new ExceptionAreaProyectoInsertar("Hubieron problemas al insertar la nueva especialidad");
        }
    }

    public AreaProyectoDTO update(Integer id, AreaProyectoDTO dto) {
        if(dto == null){
            throw new ExceptionAreaProyectoCamposNoValidos("Los campos enviados estan vacios o no son validos");
        }
        try{
            AreaProyectoEntity entity = repository.findById(id).orElseThrow(() -> new ExceptionAreaProyectoNoEncontrado("Especialidad no encontrada"));
            entity.setNombre(dto.getNombre());

            AreaProyectoEntity updatedEntity = repository.save(entity);
            return toDto(updatedEntity);
        } catch (Exception e) {
            log.error("Hubieron problemas al intentar actualizar la especialidad" + e.getMessage());
            throw new ExceptionAreaProyectoActualizar("Hubieron problemas intentando actualizar los datos");
        }
    }

    public AreaProyectoDTO delete(Integer id) {
        AreaProyectoEntity entity = repository.findById(id).orElseThrow(() -> new ExceptionAreaProyectoNoEncontrado("Especialidad no encontrada"));
        repository.deleteById(id);
        return toDto(entity);
    }

    private AreaProyectoDTO toDto(AreaProyectoEntity entity) {
        AreaProyectoDTO json = new AreaProyectoDTO();
        json.setId(entity.getId());
        json.setNombre(entity.getNombre());
        return json;
    }

    private AreaProyectoEntity toEntity(AreaProyectoDTO dto) {
        AreaProyectoEntity entity = new AreaProyectoEntity();
        entity.setId(dto.getId());
        entity.setNombre(dto.getNombre());
        return entity;
    }
}
