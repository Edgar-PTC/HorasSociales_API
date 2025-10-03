package API_SHMS.API_Expo.Services;

import API_SHMS.API_Expo.Entities.CategoriaProyectoEntity;
import API_SHMS.API_Expo.Entities.ProyectosEntity;
import API_SHMS.API_Expo.Exceptions.CategoriaProyectos.ExceptionCategoriaNoEncontrada;
import API_SHMS.API_Expo.Exceptions.Proyectos.ExceptionDeshabilitarProyecto;
import API_SHMS.API_Expo.Exceptions.Proyectos.ExceptionProyectoNoCreado;
import API_SHMS.API_Expo.Exceptions.Proyectos.ExceptionProyectoNoEncontrado;
import API_SHMS.API_Expo.Exceptions.Proyectos.ExceptionProyectosServiciosVigentesUpdate;
import API_SHMS.API_Expo.Models.DTO.ProyectosDTO;
import API_SHMS.API_Expo.Repositories.CategoriaProyectoRepository;
import API_SHMS.API_Expo.Repositories.ProyectosRepository;
import API_SHMS.API_Expo.Repositories.ServicioVigenteRepository;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Slf4j
@Service
public class ProyectosService {

    @Autowired
    private ProyectosRepository repo;

    @Autowired
    private ServicioVigenteRepository repoServicios;

    @Autowired
    private CategoriaProyectoRepository categoriarepo;

    CategoriaProyectoEntity buscarCategoria(Integer id){
        return categoriarepo.findById(id).orElseThrow(() -> new ExceptionCategoriaNoEncontrada("No se encontro ninguna categoria con el id enviado"));
    }

    private ProyectosDTO ConvertirProyectosADTO(ProyectosEntity entity){
        ProyectosDTO dto = new ProyectosDTO();
        dto.setId(entity.getId());
        dto.setNombre(entity.getNombre());
        dto.setId_categoria(entity.getCategoria().getId());
        dto.setNombre_categoria(entity.getCategoria().getNombre());
        dto.setConcepto(entity.getConcepto());
        dto.setVigencia(entity.getVigencia());
        dto.setCupos(entity.getCupos());
        dto.setIcono(entity.getIcono());
        dto.setImg_muestra(entity.getImg_muestra());
        return dto;
    }

    private ProyectosEntity ConvertirProyectosAEntity(ProyectosDTO dto){
        ProyectosEntity entity = new ProyectosEntity();
        if (dto.getId() != null) {
            entity.setId(dto.getId());
        } else {
            entity.setId(UUID.randomUUID());
        }
        entity.setNombre(dto.getNombre());
        entity.setCategoria(buscarCategoria(dto.getId_categoria()));
        entity.setConcepto(dto.getConcepto());
        entity.setVigencia(dto.getVigencia());
        entity.setCupos(dto.getCupos());
        entity.setIcono(dto.getIcono());
        entity.setImg_muestra(dto.getImg_muestra());
        return entity;
    }

    public Page<ProyectosDTO> getAllProyectos(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<ProyectosEntity> proyectos = repo.findAll(pageable);
        return proyectos.map(this::ConvertirProyectosADTO);
    }

    public Page<ProyectosDTO> getByNombre(int page, int size, String nombre) {
        Pageable pageable = PageRequest.of(page, size);
        Page<ProyectosEntity> proyectos = repo.findByNombre(nombre, pageable);
        return proyectos.map(this::ConvertirProyectosADTO);
    }

    public List<ProyectosDTO> traerProyectos(){
        List<ProyectosEntity> proyectos = repo.findAllActives(true);
        return proyectos.stream()
                .map(this::ConvertirProyectosADTO)
                .collect(Collectors.toList());
    }

    public ProyectosDTO getIDProyecto(UUID id) {
        ProyectosEntity entity = repo.findById(id).orElseThrow(() -> new RuntimeException("Proyecto no encontrado"));
        return ConvertirProyectosADTO(entity);
    }

    public ProyectosDTO insertProyecto(@Valid ProyectosDTO json) {
        //Validar los datos
        if (json == null || json.getNombre() == null || json.getNombre().isEmpty() || json.getConcepto() == null || json.getConcepto().isEmpty()){
            throw new IllegalArgumentException("No olvide en llenar los campos indispensables");
        }
        try{
            ProyectosEntity entity = ConvertirProyectosAEntity(json);
            ProyectosEntity respuesta = repo.save(entity);
            return ConvertirProyectosADTO(respuesta);
        } catch (Exception e){
            log.error("Error al registrar el nuevo proyecto: " + e.getMessage());
            throw new ExceptionProyectoNoCreado("Error al registrar el nuevo proyecto");
        }
    }

    public Boolean DisabledProyectos(UUID id, Boolean vigencia) {
        if (id == null){
            throw new ExceptionProyectoNoEncontrado("No se pudo realizar la actualizacion porque no se envio ningun id valido");
        }
        try {
            Boolean exist = repo.existsById(id);
            if (!exist){
                log.error("El id enviado no pertenece a ningun proyecto existente");
                return false;
            }
            if (vigencia == true){
                int deshabilitar = repo.DeshabilitarProyecto(id, vigencia);
                if (deshabilitar == 0) {
                    log.error("No se actualizo el registro");
                    return false;
                }else {
                    return true;
                }
            }else {
                int deshabilitar = repo.DeshabilitarProyecto(id, vigencia);
                if (deshabilitar == 0) {
                    log.error("No se actualizo el registro");
                    return false;
                }else {
                    int deshabilitarServicios = repoServicios.DeshabilitarServicios(id);
                    return true;
                }
            }
        } catch (Exception e) {
            log.error("Hubieron problemas intentando actualizar" + e.getMessage());
            throw new ExceptionDeshabilitarProyecto("Hubieron problemas intentando deshabilitar un proyecto existente");
        }
    }

    public ProyectosDTO ActualizarProyecto(UUID id, @Valid ProyectosDTO json) {
        if (json == null){
            throw new IllegalArgumentException("El proyecto a actualizar no puede estar vacio");
        }
        Long servicios = repoServicios.contarServiciosProyecto(id);
        Integer IntegerServicios = servicios.intValue();
        if(IntegerServicios >= json.getCupos()){
            throw new ExceptionProyectosServiciosVigentesUpdate("No se puede actualizar el proyecto, porque el hay servicios vigentes que superan el nuevo limite de cupos que se quiere superar");
        }
        ProyectosEntity entityData = repo.findById(id).orElseThrow(() -> new ExceptionProyectoNoEncontrado("Proyecto no encontrado"));
        entityData.setNombre(json.getNombre());
        entityData.setCategoria(buscarCategoria(json.getId_categoria()));
        entityData.setConcepto(json.getConcepto());
        entityData.setVigencia(json.getVigencia());
        entityData.setCupos(json.getCupos());
        entityData.setIcono(json.getIcono());
        entityData.setImg_muestra(json.getImg_muestra());

        ProyectosEntity proyectosUpadte = repo.save(entityData);
        return ConvertirProyectosADTO(proyectosUpadte);
    }

    public ProyectosDTO deleteProyecto(UUID id) {
        ProyectosEntity entity = repo.findById(id).orElseThrow(() -> new ExceptionProyectoNoEncontrado("Proyecto no encontrado"));
        repo.deleteById(id);
        return ConvertirProyectosADTO(entity);
    }
}
