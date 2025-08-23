package API_SHMS.API_Expo.Services;

import API_SHMS.API_Expo.Entities.EspecialidadEntity;
import API_SHMS.API_Expo.Exceptions.Especialidades.ExceptionEspecialidadesActualizar;
import API_SHMS.API_Expo.Exceptions.Especialidades.ExceptionEspecialidadesCamposNoValidos;
import API_SHMS.API_Expo.Exceptions.Especialidades.ExceptionEspecialidadesInsertar;
import API_SHMS.API_Expo.Exceptions.Especialidades.ExceptionEspecialidadesNoEncontrado;
import API_SHMS.API_Expo.Models.DTO.EspecialidadDTO;
import API_SHMS.API_Expo.Repositories.EspecialidadRepository;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
public class EspecialidadService {

    @Autowired
    private EspecialidadRepository repository;

    public Page<EspecialidadDTO> getAll(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<EspecialidadEntity> traer = repository.findAll(pageable);
        return traer.map(this::toDto);
    }

    public EspecialidadDTO getById(Integer id) {
        EspecialidadEntity entity = repository.findById(id).orElseThrow(() -> new ExceptionEspecialidadesNoEncontrado("Especialidad no encontrada"));
        return toDto(entity);
    }

    public List<EspecialidadDTO> cargarEspecilidades(){
        List<EspecialidadEntity> entity = repository.findAll();
        return entity.stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    public EspecialidadDTO create(EspecialidadDTO dto) {
        if(dto == null){
            throw new ExceptionEspecialidadesCamposNoValidos("Los campos enviados estan vacios o no son validos");
        }
        try{
            EspecialidadEntity entity = toEntity(dto);
            EspecialidadEntity savedEntity = repository.save(entity);
            return toDto(savedEntity);
        }catch (Exception e){
            log.error("Hubieron porblemas al intentar insertar la nueva especialidad" + e.getMessage());
            throw new ExceptionEspecialidadesInsertar("Hubieron problemas al insertar la nueva especialidad");
        }
    }

    public EspecialidadDTO update(Integer id, EspecialidadDTO dto) {
        if(dto == null){
            throw new ExceptionEspecialidadesCamposNoValidos("Los campos enviados estan vacios o no son validos");
        }
        try{
            EspecialidadEntity entity = repository.findById(id).orElseThrow(() -> new ExceptionEspecialidadesNoEncontrado("Especialidad no encontrada"));
            entity.setNombre(dto.getNombre());
            entity.setOrientador(dto.getOrientador());

            EspecialidadEntity updatedEntity = repository.save(entity);
            return toDto(updatedEntity);
        } catch (Exception e) {
            log.error("Hubieron problemas al intentar actualizar la especialidad" + e.getMessage());
            throw new ExceptionEspecialidadesActualizar("Hubieron problemas intentando actualizar los datos");
        }
    }

    public EspecialidadDTO delete(Integer id) {
        EspecialidadEntity entity = repository.findById(id).orElseThrow(() -> new ExceptionEspecialidadesNoEncontrado("Especialidad no encontrada"));
        repository.deleteById(id);
        return toDto(entity);
    }

    private EspecialidadDTO toDto(EspecialidadEntity entity) {
        EspecialidadDTO json = new EspecialidadDTO();
        json.setId(entity.getId());
        json.setNombre(entity.getNombre());
        json.setOrientador(entity.getOrientador());
        return json;
    }

    private EspecialidadEntity toEntity(EspecialidadDTO dto) {
        EspecialidadEntity entity = new EspecialidadEntity();
        entity.setId(dto.getId());
        entity.setNombre(dto.getNombre());
        entity.setOrientador(dto.getOrientador());
        return entity;
    }
}