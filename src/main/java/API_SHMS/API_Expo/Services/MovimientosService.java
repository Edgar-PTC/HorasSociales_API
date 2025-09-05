package API_SHMS.API_Expo.Services;

import API_SHMS.API_Expo.Entities.MovimientosEntity;
import API_SHMS.API_Expo.Entities.UsuariosEntity;
import API_SHMS.API_Expo.Exceptions.Movimientos.ExceptionAgregarBitacora;
import API_SHMS.API_Expo.Exceptions.Movimientos.ExceptionBitacoraCamposNoValidos;
import API_SHMS.API_Expo.Exceptions.Movimientos.ExceptionBitacoraNoEncontrada;
import API_SHMS.API_Expo.Exceptions.Usuarios.ExceptionUsuarioNoEncontrado;
import API_SHMS.API_Expo.Models.DTO.MovimientosDTO;
import API_SHMS.API_Expo.Repositories.MovimientosRepository;
import API_SHMS.API_Expo.Repositories.UsuariosRepository;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@Slf4j
public class MovimientosService {

    @Autowired
    private MovimientosRepository repo;

    @Autowired
    private UsuariosRepository Usuariorepo;

    private Boolean comprobarUsuario(UUID idUsuario){
        return Usuariorepo.existsById(idUsuario);
    }

    private UsuariosEntity buscarProyecto(UUID idUsuario){
        return Usuariorepo.findById(idUsuario).orElseThrow(() -> new ExceptionUsuarioNoEncontrado("No se encontro ningun usuario con el id dado"));
    }

    private MovimientosDTO convertirADTO(MovimientosEntity entity){
        MovimientosDTO json = new MovimientosDTO();
        json.setId(entity.getId());
        json.setIdusuario(entity.getUsuario().getId());
        json.setCorreo(entity.getUsuario().getCorreo());
        json.setRol(entity.getUsuario().getRol().getNombreRol());
        json.setDescripcion(entity.getDescripcion());
        json.setFecha_hora_bitacora(entity.getFecha_hora_bitacora());
        json.setCategoria(entity.getCategoria());
        return json;
    }

    private MovimientosEntity convertirAEntity(MovimientosDTO dto){
        MovimientosEntity entity = new MovimientosEntity();
        if (dto.getId() != null) {
            entity.setId(dto.getId());
        } else {
            entity.setId(UUID.randomUUID());
        }
        entity.setUsuario(buscarProyecto(dto.getIdusuario()));
        entity.setDescripcion(dto.getDescripcion());
        entity.setFecha_hora_bitacora(LocalDateTime.now());
        entity.setCategoria(dto.getCategoria());
        return entity;
    }

    public Page<MovimientosDTO> getAllMovimientos(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<MovimientosEntity> entity = repo.findAllDate(pageable);
        return entity.map(this::convertirADTO);
    }


    public MovimientosDTO MovimientoById(UUID id) {
        if (id == null){
            throw new ExceptionBitacoraCamposNoValidos("No se puede completar la busqueda por campos faltantes");
        }
        MovimientosEntity entity = repo.findById(id).orElseThrow(() -> new ExceptionBitacoraNoEncontrada("No se encontro ninguna bitacora con el id enviado"));
        return convertirADTO(entity);
    }

    public MovimientosDTO CrearMovimiento(@Valid MovimientosDTO json) {
        if (json == null){
            throw new ExceptionBitacoraCamposNoValidos("El json enviado no es valido");
        }
        try{
            MovimientosEntity entity = convertirAEntity(json);
            MovimientosEntity save = repo.save(entity);
            return convertirADTO(save);
        } catch (Exception e) {
            log.error("Hubieron problemas para agregar la bitacora" + e.getMessage());
            throw new ExceptionAgregarBitacora("Hubieron problemas intentando agregar el nuevo movimiento del sistema interno");
        }
    }
}
