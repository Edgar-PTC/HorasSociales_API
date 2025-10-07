package API_SHMS.API_Expo.Services;

import API_SHMS.API_Expo.Entities.EventosEntity;
import API_SHMS.API_Expo.Entities.ProyectosEntity;
import API_SHMS.API_Expo.Exceptions.Eventos.*;
import API_SHMS.API_Expo.Models.DTO.EventosDTO;
import API_SHMS.API_Expo.Repositories.EventosRepository;
import API_SHMS.API_Expo.Repositories.ProyectosRepository;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.hibernate.type.descriptor.java.LocalDateJavaType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Slf4j
@Service
public class EventosService {
    @Autowired
    EventosRepository repo;

    @Autowired
    ProyectosRepository Proyectosrepo;

    private EventosDTO convertirEventosADTO(EventosEntity entity){
        EventosDTO dto = new EventosDTO();
        dto.setId(entity.getId());
        dto.setDescripcion(entity.getDescripcion());
        dto.setId_coordinador(entity.getId_coordinador());
        dto.setId_proyecto(entity.getProyecto().getId());
        dto.setNombre_proyecto(entity.getProyecto().getNombre());
        dto.setFecha_creacion(entity.getFecha_creacion());
        dto.setFecha_hora_actividad(entity.getFecha_hora_actividad());
        dto.setLugar(entity.getLugar());
        dto.setEstado(entity.getEstado());
        dto.setHoras_ganadas(entity.getHoras_ganadas());
        dto.setFecha_hora_limite(entity.getFecha_hora_limite());
        return dto;
    }

    private EventosEntity convertirEventosAEntity(EventosDTO json){
        EventosEntity entity = new EventosEntity();
        if (json.getId() != null) {
            entity.setId(json.getId());
        } else {
            entity.setId(UUID.randomUUID());
        }
        entity.setDescripcion(json.getDescripcion());
        entity.setId_coordinador(json.getId_coordinador());
        entity.setProyecto(buscarProyecto(json.getId_proyecto()));
        entity.setFecha_creacion(json.getFecha_creacion());
        entity.setFecha_hora_actividad(json.getFecha_hora_actividad());
        entity.setLugar(json.getLugar());
        entity.setEstado(json.getEstado());
        entity.setHoras_ganadas(json.getHoras_ganadas());
        entity.setFecha_hora_limite(json.getFecha_hora_limite());
        return entity;
    }

    private Boolean comprobarProyecyo(UUID idProyecto){
        return Proyectosrepo.existsById(idProyecto);
    }

    private ProyectosEntity buscarProyecto(UUID idProyecto){
        return Proyectosrepo.findById(idProyecto).orElseThrow(() -> new ExceptionEventosProyectoNoEncontrado("No se encontro el proyecto con el id enviado"));
    }

    public Page<EventosDTO> traerEventos(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<EventosEntity> eventos = repo.findAll(pageable);
        return eventos.map(this::convertirEventosADTO);
    }

    public Page<EventosDTO> traerEventosporProyecto(UUID id, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<EventosEntity> eventos = repo.findByProyecto(id, pageable);
        return eventos.map(this::convertirEventosADTO);
    }

    public List<EventosDTO> findEventosByMonth(int month, int year) {
        List<EventosEntity> eventos = repo.findEventosByMonthAndYear(month, year);
        return eventos.stream()
                .map(this::convertirEventosADTO)
                .collect(Collectors.toList());
    }

    public Page<EventosDTO> vistaPrevia(int page, int size){
        Pageable pageable = PageRequest.of(page, size);
        LocalDateTime fecha = LocalDateTime.now();
        Page<EventosEntity> eventos = repo.findRecientes(fecha, pageable);
        return eventos.map(this::convertirEventosADTO);
    }

    public EventosDTO buscarPorId(UUID id) {
        EventosEntity entity = repo.findById(id).orElseThrow(() -> new ExceptionEventoNoEncontrado("No se encontro ningun evento con el id proporcionado"));
        return convertirEventosADTO(entity);
    }

    public EventosDTO crearEvento(@Valid EventosDTO json) {
        if(json == null || json.getEstado() == null){
            throw new ExceptionEventosCamposNoValidos("Los datos enviados no son validos o hacen falta");
        }
        Boolean comprobar = comprobarProyecyo(json.getId_proyecto());
        if (!(comprobar)){
            throw new ExceptionEventosProyectoNoEncontrado("El id que se proporciono no pertenece a ningun proyecto existente");
        }
        try{
            EventosEntity entity = convertirEventosAEntity(json);
            EventosEntity respuesta = repo.save(entity);
            return convertirEventosADTO(respuesta);
        }catch (Exception e){
            log.error("Hubieron problemas para agregar el nuevo Evento" + e.getMessage());
            throw new ExceptionAgregarEvento("Hubo errores en agregar el nuevo Evento");
        }
    }

    public EventosDTO actualizarInfoEventos(UUID id, @Valid EventosDTO json) {
        if(json == null || json.getEstado() == null){
            throw new ExceptionEventosCamposNoValidos("Los datos enviados no son validos o hacen falta");
        }
        Boolean comprobar = comprobarProyecyo(json.getId_proyecto());
        if (!(comprobar)){
            throw new ExceptionEventosProyectoNoEncontrado("El id que se proporciono no pertenece a ningun proyecto existente");
        }
        try {
            EventosEntity entity = repo.findById(id).orElseThrow(() -> new ExceptionEventoNoEncontrado("No se encontro ningun evento con el id proporcionado"));
            entity.setDescripcion(json.getDescripcion());
            entity.setId_coordinador(json.getId_coordinador());
            entity.setProyecto(buscarProyecto(json.getId_proyecto()));
            entity.setFecha_creacion(json.getFecha_creacion());
            entity.setFecha_hora_actividad(json.getFecha_hora_actividad());
            entity.setLugar(json.getLugar());
            entity.setEstado(json.getEstado());
            entity.setHoras_ganadas(json.getHoras_ganadas());
            entity.setFecha_hora_limite(json.getFecha_hora_limite());

            EventosEntity eventoActualizado = repo.save(entity);
            return convertirEventosADTO(eventoActualizado);
        } catch (Exception e){
            log.error("Hubieron problemas para actualizar la informacion de un evento" + e.getMessage());
            throw new ExceptionActualizarEvento("Hubo errores en actualizar la informacion del Evento");
        }
    }

    public EventosDTO eliminarEvento(UUID id) {
        EventosEntity entity = repo.findById(id).orElseThrow(() -> new ExceptionEventoNoEncontrado("No se encontro ningun evento con el id proporcionado"));
        repo.deleteById(id);
        return convertirEventosADTO(entity);
    }


}
