package API_SHMS.API_Expo.Services;

import API_SHMS.API_Expo.Entities.AdministradoresEntity;
import API_SHMS.API_Expo.Entities.ProyectosEntity;
import API_SHMS.API_Expo.Entities.TableroEntity;
import API_SHMS.API_Expo.Exceptions.Administradores.ExceptionAdministradorNoEncontrado;
import API_SHMS.API_Expo.Exceptions.Proyectos.ExceptionProyectoNoEncontrado;
import API_SHMS.API_Expo.Exceptions.Tablero.ExceptionTableroCamposNoValidos;
import API_SHMS.API_Expo.Exceptions.Tablero.ExceptionTableroNoActualizado;
import API_SHMS.API_Expo.Exceptions.Tablero.ExceptionTableroNoCreado;
import API_SHMS.API_Expo.Exceptions.Tablero.ExceptionTableroNoEncontrado;
import API_SHMS.API_Expo.Models.DTO.TableroDTO;
import API_SHMS.API_Expo.Repositories.AdministradoresRepository;
import API_SHMS.API_Expo.Repositories.ProyectosRepository;
import API_SHMS.API_Expo.Repositories.TableroRepository;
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
public class TableroService {

    @Autowired
    private TableroRepository tableroRepository;

    @Autowired
    private ProyectosRepository proyectorepo;

    @Autowired
    private AdministradoresRepository coordiRepo;

    private Boolean comprobarProyecto(UUID idproyecto){
        return proyectorepo.existsById(idproyecto);
    }

    private Boolean comprobarCoordi(UUID idCoordi){
        return coordiRepo.existsById(idCoordi);
    }

    private ProyectosEntity buscarProyecto(UUID idProyecto){
        return proyectorepo.findById(idProyecto).orElseThrow(() -> new ExceptionProyectoNoEncontrado("No se encontro ningun proyecto con el id enviado"));
    }

    private AdministradoresEntity buscarCoordinador(UUID idCoordi){
        return coordiRepo.findById(idCoordi).orElseThrow(() -> new ExceptionAdministradorNoEncontrado("No se encontro ningun coordinador con el id enviado"));
    }

    private TableroDTO ConvertirADTO(TableroEntity entity){
        TableroDTO dto = new TableroDTO();
        dto.setIdPublicacion(entity.getIdPublicacion());
        dto.setFechaHoraPublicacion(entity.getFechaHoraPublicacion());
        dto.setCuerpoPublicacion(entity.getCuerpoPublicacion());
        dto.setIdCoordinador(entity.getCoordinador().getId());
        dto.setNombreCoordinador(entity.getCoordinador().getNombre() + " " + entity.getCoordinador().getApellido());
        dto.setIcono_coordinador(entity.getCoordinador().getFoto_perfil());
        dto.setIdProyecto(entity.getProyecto().getId());
        dto.setNombreProyecto(entity.getProyecto().getNombre());
        return dto;
    }

    private TableroEntity ConvertirAEntity(TableroDTO json){
        TableroEntity entity = new TableroEntity();
        if (json.getIdPublicacion() != null) {
            entity.setIdPublicacion(json.getIdPublicacion());
        } else {
            entity.setIdPublicacion(UUID.randomUUID());
        }
        entity.setFechaHoraPublicacion(json.getFechaHoraPublicacion());
        entity.setCuerpoPublicacion(json.getCuerpoPublicacion());
        entity.setCoordinador(buscarCoordinador(json.getIdCoordinador()));
        entity.setProyecto(buscarProyecto(json.getIdProyecto()));
        return entity;
    }

    public Page<TableroDTO> getAllPublicaciones(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<TableroEntity> tablero = tableroRepository.findAll(pageable);
        return tablero.map(this::ConvertirADTO);
    }

    public Page<TableroDTO> getAllByProyecto(UUID id, int page, int size) {
        if (!comprobarProyecto(id)){
            throw new ExceptionProyectoNoEncontrado("No se encontro ningun proyecto con el id enviado");
        }
        Pageable pageable = PageRequest.of(page, size);
        Page<TableroEntity> tablero = tableroRepository.findAllByProyecto(id, pageable);
        return tablero.map(this::ConvertirADTO);
    }

    public TableroDTO obtenerPorId(UUID id) {
        TableroEntity entity = tableroRepository.findById(id).orElseThrow(() -> new ExceptionTableroNoEncontrado("No se encontro el tablero con el id proporcionado"));
        return ConvertirADTO(entity);
    }

    public TableroDTO CrearPublicacion(@Valid TableroDTO dto) {
        if(dto == null || dto.getIdProyecto() == null || dto.getIdCoordinador() == null){
            throw new ExceptionTableroCamposNoValidos("Los campos del json estan vacios o no son validos");
        }
        if (!comprobarProyecto(dto.getIdProyecto())){
            throw new ExceptionProyectoNoEncontrado("No se encontro ningun proyecto con el id enviado");
        }
        try {
            TableroEntity entity = ConvertirAEntity(dto);
            TableroEntity respuesta = tableroRepository.save(entity);
            return ConvertirADTO(respuesta);
        } catch (Exception e) {
            log.error("Hubieron problemas intentando insertar" + e.getMessage());
            throw new ExceptionTableroNoCreado("Hubieron problemas intentando crear la publicacion");
        }
    }

    public TableroDTO actualizarPublicacion(UUID id, @Valid TableroDTO dto) {
        if(dto == null || dto.getIdProyecto() == null || dto.getIdCoordinador() == null){
            throw new ExceptionTableroCamposNoValidos("Los campos del json estan vacios o no son validos");
        }
        if (!comprobarProyecto(dto.getIdProyecto())){
            throw new ExceptionProyectoNoEncontrado("No se encontro ningun proyecto con el id enviado");
        }
        if (!comprobarCoordi(dto.getIdCoordinador())){
            throw new ExceptionAdministradorNoEncontrado("No se encontro ningun coordinador con el id enviado");
        }
        try {
            TableroEntity entity = tableroRepository.findById(id).orElseThrow(() -> new ExceptionTableroNoEncontrado("No se encontro el tablero con el id proporcionado"));
            entity.setFechaHoraPublicacion(dto.getFechaHoraPublicacion());
            entity.setCuerpoPublicacion(dto.getCuerpoPublicacion());
            entity.setCoordinador(buscarCoordinador(dto.getIdCoordinador()));
            entity.setProyecto(buscarProyecto(dto.getIdProyecto()));

            TableroEntity tablero = tableroRepository.save(entity);
            return ConvertirADTO(tablero);
        } catch (Exception e) {
            log.error("Hubieron problemas actualizando" + e.getMessage());
            throw new ExceptionTableroNoActualizado("Hubieron problemas al intentar actualizar el proyecto");
        }
    }

    public TableroDTO eliminarPublicacion(UUID id) {
        TableroEntity entity = tableroRepository.findById(id).orElseThrow(() -> new ExceptionTableroNoEncontrado("No se encontro el tablero con el id proporcionado"));
        tableroRepository.deleteById(id);
        return ConvertirADTO(entity);
    }

    public Page<TableroDTO> getAllByCoordi(String nombre, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<TableroEntity> tablero = tableroRepository.findByCoordi(nombre, pageable);
        return tablero.map(this::ConvertirADTO);
    }
}
