package API_SHMS.API_Expo.Services;

import API_SHMS.API_Expo.Entities.CalendarioEntity;
import API_SHMS.API_Expo.Models.DTO.CalendarioDTO;
import API_SHMS.API_Expo.Repositories.CalendarioRepository;
import Exceptions.ExceptionCalendarioNoEncontrado;
import Exceptions.ExceptionCalendarioNoCreado;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class CalendarioService {

    @Autowired
    private CalendarioRepository calendarioRepository;

    public List<CalendarioEntity> listar() {
        return calendarioRepository.findAll();
    }

    public CalendarioEntity obtenerPorId(UUID id) {
        return calendarioRepository.findById(id)
                .orElseThrow(() -> new ExceptionCalendarioNoEncontrado(id.toString()));
    }

    public CalendarioEntity crear(CalendarioDTO dto) {
        try {
            CalendarioEntity entity = new CalendarioEntity();
            entity.setIdActividad(UUID.randomUUID());
            entity.setIdEstudiante(dto.getIdEstudiante());
            entity.setIdEvento(dto.getIdEvento());
            entity.setAsistenciaActividad(dto.getAsistenciaActividad());
            return calendarioRepository.save(entity);
        } catch (Exception e) {
            throw new ExceptionCalendarioNoCreado("No se pudo crear el calendario: " + e.getMessage());
        }
    }

    public CalendarioEntity actualizar(UUID id, CalendarioDTO dto) {
        CalendarioEntity entity = obtenerPorId(id);
        entity.setIdEstudiante(dto.getIdEstudiante());
        entity.setIdEvento(dto.getIdEvento());
        entity.setAsistenciaActividad(dto.getAsistenciaActividad());
        return calendarioRepository.save(entity);
    }

    public void eliminar(UUID id) {
        CalendarioEntity entity = obtenerPorId(id);
        calendarioRepository.delete(entity);
    }
}