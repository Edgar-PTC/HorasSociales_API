package API_SHMS.API_Expo.Services;

import API_SHMS.API_Expo.Entities.EspecialidadEntity;
import API_SHMS.API_Expo.Entities.GeneralidadesEntity;
import API_SHMS.API_Expo.Exceptions.Generalidades.ExceptionGeneralidadesCamposNoValidos;
import API_SHMS.API_Expo.Exceptions.Generalidades.ExceptionGeneralidadesGetLimiteHoras;
import API_SHMS.API_Expo.Exceptions.Generalidades.ExceptionGeneralidadesGetLogo;
import API_SHMS.API_Expo.Exceptions.Generalidades.ExceptionGeneralidadesUpdateFallida;
import API_SHMS.API_Expo.Models.DTO.GeneralidadesDTO;
import API_SHMS.API_Expo.Repositories.GeneralidadesRepository;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Slf4j
@Service
public class GeneralidadesService {

    @Autowired
    private GeneralidadesRepository repo;

    private GeneralidadesDTO convertirADTO(GeneralidadesEntity entity){
        GeneralidadesDTO dto = new GeneralidadesDTO();
        dto.setId(entity.getId());
        dto.setNombre(entity.getNombre());
        dto.setValor(entity.getValor());
        return dto;
    }

    private GeneralidadesEntity convertirAEntity(GeneralidadesDTO json){
        GeneralidadesEntity entity = new GeneralidadesEntity();
        entity.setId(json.getId());
        entity.setNombre(json.getNombre());
        entity.setValor(json.getValor());
        return entity;
    }

    public String ObtenerLimitHours() {
        try{
            Optional<GeneralidadesEntity> entity = repo.findById(1);
            return entity.get().getValor();
        } catch (Exception e) {
            log.error("Hubieron problemas intentando obtener el valor", e.getMessage());
            throw new ExceptionGeneralidadesGetLimiteHoras("Hubieron problemas intentando obtener el valor del limite de horas sociales");
        }
    }

    public String ObtenerLogo(){
        try{
            Optional<GeneralidadesEntity> entity = repo.findById(2);
            return entity.get().getValor();
        } catch (Exception e) {
            log.error("Hubieron problemas intentando obtener el valor", e.getMessage());
            throw new ExceptionGeneralidadesGetLogo("Hubieron problemas intentando obtener el valor del Logo");
        }
    }

    public String ObtenerIcono(){
        try{
            Optional<GeneralidadesEntity> entity = repo.findById(3);
            return entity.get().getValor();
        } catch (Exception e) {
            log.error("Hubieron problemas intentando obtener el valor", e.getMessage());
            throw new ExceptionGeneralidadesGetLogo("Hubieron problemas intentando obtener el valor del Logo");
        }
    }

    public List<GeneralidadesDTO> ObtenerTodos() {
        List<GeneralidadesEntity> entity = repo.findAll();
        return entity.stream()
                .map(this::convertirADTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public Boolean ActualizarValores(Integer id, String valor) {
        if (id == null){
            throw new ExceptionGeneralidadesCamposNoValidos("No se pudo realizar la actualizacion porque no se envio ningun id");
        }
        try {
            Boolean exist = repo.existsById(id);
            if (!exist){
                log.error("El id enviado no pertenece a ninguna generalidad existente");
                return false;
            }
            int deshabilitar = repo.ActualizarValor(id, valor);
            if (deshabilitar == 0) {
                log.error("No se actualizo el registro");
                return false;
            }else {
                return true;
            }
        } catch (Exception e) {
            log.error("Hubieron problemas intentando actualizar" + e.getMessage());
            throw new ExceptionGeneralidadesUpdateFallida("Hubieron problemas intentando actualizar el valor de una generalidad existente");
        }
    }
}
