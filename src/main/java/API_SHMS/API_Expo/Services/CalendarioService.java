package API_SHMS.API_Expo.Services;

import API_SHMS.API_Expo.Entities.CalendarioEntity;
import API_SHMS.API_Expo.Entities.EstudiantesEntity;
import API_SHMS.API_Expo.Entities.EventosEntity;
import API_SHMS.API_Expo.Exceptions.Calendario.*;
import API_SHMS.API_Expo.Models.DTO.CalendarioDTO;
import API_SHMS.API_Expo.Repositories.CalendarioRepository;
import API_SHMS.API_Expo.Repositories.EstudiantesRepository;
import API_SHMS.API_Expo.Repositories.EventosRepository;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.*;

@Slf4j
@Service
public class CalendarioService {

    @Autowired
    private CalendarioRepository repo;

    @Autowired
    private EstudiantesRepository Estudianterepo;

    @Autowired
    private EventosRepository Eventosrepo;

    private EstudiantesEntity buscarEstudiante(Integer codigo){
        return Estudianterepo.findById(codigo).orElseThrow(() -> new ExceptionCalendarioEstudianteNoExistente("No se encontro el estudiante con el id enviado"));
    }
    private EventosEntity buscarEvento(UUID id){
        return Eventosrepo.findById(id).orElseThrow(() -> new ExceptionCalendarioEventoNoEncontrado("No se econtro el evento con el id enviado"));
    }

    private CalendarioDTO ConvertirADTO(CalendarioEntity entity){
        CalendarioDTO json = new CalendarioDTO();
        json.setIdActividad(entity.getIdActividad());
        json.setIdEstudiante(entity.getEstudiante().getCodigo());
        json.setNombre_Estudiante(entity.getEstudiante().getNombre());
        json.setApellido_Estudiante(entity.getEstudiante().getApellido());
        json.setNombre_Especialidad(entity.getEstudiante().getEspecialidad().getNombre());
        json.setIdEvento(entity.getEvento().getId());
        json.setId_Proyecto(entity.getEvento().getProyecto().getId());
        json.setNombre_Proyecto(entity.getEvento().getProyecto().getNombre());
        json.setEstado(entity.getEvento().getProyecto().getVigencia());
        json.setAsistenciaActividad(entity.getAsistenciaActividad());
        return json;
    }

    private CalendarioEntity ConvertirAEntity(CalendarioDTO dto){
        CalendarioEntity entity = new CalendarioEntity();
        if (dto.getIdActividad() != null) {
            entity.setIdActividad(dto.getIdActividad());
        } else {
            entity.setIdActividad(UUID.randomUUID());
        }
        entity.setEstudiante(buscarEstudiante(dto.getIdEstudiante()));
        entity.setEvento(buscarEvento(dto.getIdEvento()));
        entity.setAsistenciaActividad(dto.getAsistenciaActividad());
        return entity;
    }

    public Page<CalendarioDTO> getAllCalendario(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<CalendarioEntity> calendario = repo.findAll(pageable);
        return calendario.map(this::ConvertirADTO);
    }

    public CalendarioDTO getById(UUID id) {
        CalendarioEntity calendario = repo.findById(id).orElseThrow(() -> new ExceptionCalendarioNoEncontrado("No se encontro el calendario con el id enviado"));
        return ConvertirADTO(calendario);
    }

    public Page<CalendarioDTO> getAllByEstudiante(Integer codigo, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<CalendarioEntity> calendario = repo.findAllByEstudiante(codigo, pageable);
        return calendario.map(this::ConvertirADTO);
    }

    public CalendarioDTO crear(@Valid CalendarioDTO dto) {
        if (dto == null || dto.getIdEstudiante() == null || dto.getIdEvento() == null){
            throw new ExceptionCalendarioCamposFaltantes("Los campos enviados estan incompletos");
        }
        try {
            CalendarioEntity entity = ConvertirAEntity(dto);
            CalendarioEntity saved = repo.save(entity);
            return ConvertirADTO(saved);
        } catch (Exception e) {
            log.error("Hubieron problemas: " + e.getMessage());
            throw new ExceptionCalendarioNoCreado("Hubieron problemas intentando agregar una actividad al calendario");
        }
    }

    public CalendarioDTO actualizar(UUID id, @Valid CalendarioDTO dto) {
        if (dto == null || dto.getIdEstudiante() == null || dto.getIdEvento() == null){
            throw new ExceptionCalendarioCamposFaltantes("Los campos enviados estan incompletos");
        }
        try {
            CalendarioEntity entity = repo.findById(id).orElseThrow(() -> new ExceptionCalendarioNoEncontrado("No se encontro el calendario con el id enviado"));
            entity.setEstudiante(buscarEstudiante(dto.getIdEstudiante()));
            entity.setEvento(buscarEvento(dto.getIdEvento()));
            entity.setAsistenciaActividad(dto.getAsistenciaActividad());

            CalendarioEntity updated = repo.save(entity);
            return ConvertirADTO(updated);
        } catch (Exception e) {
            log.error("Hubieron problemas: " + e.getMessage());
            throw new ExceptionCalendarioNoActualizado("Hubieron problemas intentando actualizar la actividad del calendario");
        }
    }

    public CalendarioDTO eliminar(UUID id) {
        CalendarioEntity entity = repo.findById(id).orElseThrow(() -> new ExceptionCalendarioNoEncontrado("No se encontro el calendario con el id enviado"));
        repo.deleteById(id);
        return ConvertirADTO(entity);
    }
}