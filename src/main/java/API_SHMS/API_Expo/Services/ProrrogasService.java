package API_SHMS.API_Expo.Services;

import API_SHMS.API_Expo.Entities.AdministradoresEntity;
import API_SHMS.API_Expo.Entities.EventosEntity;
import API_SHMS.API_Expo.Entities.ProrrogasEntity;
import API_SHMS.API_Expo.Entities.ProyectosEntity;
import API_SHMS.API_Expo.Exceptions.Administradores.ExceptionAdministradorNoEncontrado;
import API_SHMS.API_Expo.Exceptions.Eventos.ExceptionEventoNoEncontrado;
import API_SHMS.API_Expo.Exceptions.Prorrogas.ExceptionProrrogaCamposInvalidos;
import API_SHMS.API_Expo.Exceptions.Prorrogas.ExceptionProrrogaNoEncontrada;
import API_SHMS.API_Expo.Exceptions.Prorrogas.ExceptionProrrogaNoInsertado;
import API_SHMS.API_Expo.Exceptions.Prorrogas.ExceptionProrrogaNoModificada;
import API_SHMS.API_Expo.Models.DTO.ProrrogasDTO;
import API_SHMS.API_Expo.Repositories.AdministradoresRepository;
import API_SHMS.API_Expo.Repositories.EventosRepository;
import API_SHMS.API_Expo.Repositories.ProrrogasRepository;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@Slf4j
public class ProrrogasService {

    @Autowired
    private ProrrogasRepository repo;

    @Autowired
    private EventosRepository repoE;

    @Autowired
    private AdministradoresRepository repoA;

    private Boolean comprobarEvento(UUID idEvento){ return repoE.existsById(idEvento); }
    private Boolean comprobarAdministrador(UUID idAdmin){ return repoA.existsById(idAdmin); }

    private EventosEntity buscarEvento(UUID idEvento){
        return repoE.findById(idEvento).orElseThrow(() -> new ExceptionEventoNoEncontrado("No se encontro ningun evento con el id enviado"));
    }

    private AdministradoresEntity buscarAdmin(UUID idAdmin){
        return repoA.findById(idAdmin).orElseThrow(() -> new ExceptionAdministradorNoEncontrado("No se encontro ningun coordinador con el id enviado"));
    }

    private ProrrogasDTO ConvertirADTO(ProrrogasEntity entity){
        ProrrogasDTO dto = new ProrrogasDTO();
        dto.setId(entity.getId());
        dto.setIdevento(entity.getEvento().getId());
        dto.setConcepto(entity.getEvento().getDescripcion());
        dto.setFecha_actividad(entity.getEvento().getFecha_hora_actividad());
        dto.setFecha_limite_actividad(entity.getEvento().getFecha_hora_limite());
        dto.setId_proyecto(entity.getEvento().getProyecto().getId());
        dto.setNombre_proyecto(entity.getEvento().getProyecto().getNombre());
        dto.setIdcoordinador(entity.getCoordinador().getId());
        dto.setNombre_coordinador(entity.getCoordinador().getNombre());
        dto.setApellido_coordinador(entity.getCoordinador().getApellido());
        dto.setFecha_hora_peticion(entity.getFecha_hora_peticion());
        dto.setAprobacion(entity.getAprobacion());
        return dto;
    }

    private ProrrogasEntity ConvertirAEntity(ProrrogasDTO json){
        ProrrogasEntity entity = new ProrrogasEntity();
        if (json.getId() != null) {
            entity.setId(json.getId());
        } else {
            entity.setId(UUID.randomUUID());
        }
        entity.setEvento(buscarEvento(json.getIdevento()));
        entity.setCoordinador(buscarAdmin(json.getIdcoordinador()));
        entity.setFecha_hora_peticion(json.getFecha_hora_peticion());
        entity.setAprobacion(json.getAprobacion());
        return entity;
    }

    public Page<ProrrogasDTO> traerTodos(int page, int size){
        Pageable pageable = PageRequest.of(page, size);
        Page<ProrrogasEntity> prorrogas = repo.findAll(pageable);
        return prorrogas.map(this::ConvertirADTO);
    }

    public Page<ProrrogasDTO> traerTodosPendientes(int page, int size){
        Pageable pageable = PageRequest.of(page, size);
        Page<ProrrogasEntity> prorrogas = repo.findAllPendient(false, pageable);
        return prorrogas.map(this::ConvertirADTO);
    }

    public Page<ProrrogasDTO> buscarPorProyecto(UUID id, int page, int size){
        Pageable pageable = PageRequest.of(page, size);
        Page<ProrrogasEntity> prorrogas = repo.findByProyecto(id, pageable);
        return prorrogas.map(this::ConvertirADTO);
    }

    public ProrrogasDTO getById(UUID id){
        ProrrogasEntity entity = repo.findById(id).orElseThrow(() -> new ExceptionProrrogaNoEncontrada("No se encontro la prorroga con el id enciado"));
        return ConvertirADTO((entity));
    }

    public ProrrogasDTO crearProrroga(@Valid ProrrogasDTO json){
        if (json == null){
            throw new ExceptionProrrogaCamposInvalidos("No se pudo continuar con el proceso porque los campos son invalidos o estan incompletos");
        }
        try{
            ProrrogasEntity entity = ConvertirAEntity(json);
            ProrrogasEntity respuesta = repo.save(entity);
            return ConvertirADTO(respuesta);
        } catch (Exception e) {
            log.error("Hubieron problemas intentando insertar" + e.getMessage());
            throw new ExceptionProrrogaNoInsertado("Hubieron problemas intentando insertar una peticion de prorroga");
        }
    }

    public ProrrogasDTO actualizarProrroga(UUID id, @Valid ProrrogasDTO json){
        if (json == null){
            throw new ExceptionProrrogaCamposInvalidos("No se pudo continuar con el proceso porque los campos son invalidos o estan incompletos");
        }
        try {
            ProrrogasEntity entity = repo.findById(id).orElseThrow(() -> new ExceptionProrrogaNoEncontrada("No se encontro la prorroga con el id enciado"));
            entity.setEvento(buscarEvento(json.getIdevento()));
            entity.setCoordinador(buscarAdmin(json.getIdcoordinador()));
            entity.setFecha_hora_peticion(json.getFecha_hora_peticion());
            entity.setAprobacion(json.getAprobacion());

            ProrrogasEntity respuesta = repo.save(entity);
            return ConvertirADTO(respuesta);
        } catch (Exception e) {
            log.error("Hubieron problemas intentando actualizar" + e.getMessage());
            throw new ExceptionProrrogaNoModificada("Hubieron problemas intentando actualizar la informacion de una prorroga");
        }
    }

    public ProrrogasDTO eliminarProrroga(UUID id){
        ProrrogasEntity entity = repo.findById(id).orElseThrow(() -> new ExceptionProrrogaNoEncontrada("No se encontro la prorroga con el id enciado"));
        repo.deleteById(id);
        return ConvertirADTO(entity);
    }
}
