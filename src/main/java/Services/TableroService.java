package API_SHMS.API_Expo.Services;

import API_SHMS.API_Expo.Entities.TableroEntity;
import API_SHMS.API_Expo.Exceptions.Tablero.ExceptionTableroNoCreado;
import API_SHMS.API_Expo.Exceptions.Tablero.ExceptionTableroNoEncontrado;
import API_SHMS.API_Expo.Models.DTO.TableroDTO;
import API_SHMS.API_Expo.Repositories.TableroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class TableroService {

    @Autowired
    private TableroRepository tableroRepository;

    public List<TableroEntity> listar() {
        return tableroRepository.findAll();
    }

    public TableroEntity obtenerPorId(UUID id) {
        return tableroRepository.findById(id)
                .orElseThrow(() -> new ExceptionTableroNoEncontrado(id.toString()));
    }

    public TableroEntity crear(TableroDTO dto) {
        try {
            TableroEntity entity = new TableroEntity();
            entity.setIdPublicacion(UUID.randomUUID());
            entity.setFechaHoraPublicacion(dto.getFechaHoraPublicacion());
            entity.setCuerpoPublicacion(dto.getCuerpoPublicacion());
            entity.setIdCoordinador(dto.getIdCoordinador());
            entity.setIdProyecto(dto.getIdProyecto());
            return tableroRepository.save(entity);
        } catch (Exception e) {
            throw new ExceptionTableroNoCreado(e.getMessage());
        }
    }

    public TableroEntity actualizar(UUID id, TableroDTO dto) {
        TableroEntity entity = obtenerPorId(id);
        entity.setFechaHoraPublicacion(dto.getFechaHoraPublicacion());
        entity.setCuerpoPublicacion(dto.getCuerpoPublicacion());
        entity.setIdCoordinador(dto.getIdCoordinador());
        entity.setIdProyecto(dto.getIdProyecto());
        return tableroRepository.save(entity);
    }

    public void eliminar(UUID id) {
        TableroEntity entity = obtenerPorId(id);
        tableroRepository.delete(entity);
    }
}
