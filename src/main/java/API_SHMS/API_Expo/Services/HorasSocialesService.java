package API_SHMS.API_Expo.Services;

import API_SHMS.API_Expo.Entities.EstudiantesEntity;
import API_SHMS.API_Expo.Entities.HorasSocialesEntity;
import API_SHMS.API_Expo.Exceptions.Estudiantes.ExceptionEstudianteNoEncontrado;
import API_SHMS.API_Expo.Exceptions.HorasSociales.*;
import API_SHMS.API_Expo.Models.DTO.HorasSocialesDTO;
import API_SHMS.API_Expo.Repositories.EstudiantesRepository;
import API_SHMS.API_Expo.Repositories.HorasSocialesRepository;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.UUID;

@Service
@Slf4j
public class HorasSocialesService {

    @Autowired
    private HorasSocialesRepository repo;

    @Autowired
    private EstudiantesRepository repoE;

    private EstudiantesEntity buscarEstudiante(Integer codigo){
        return repoE.findById(codigo).orElseThrow(() -> new ExceptionEstudianteNoEncontrado("No se encontro el estudiante con el codigo enviado"));
    }

    private Boolean comprobarEstudiante(Integer codigo){
        return repoE.existsById(codigo);
    }

    private HorasSocialesDTO ConvertirADTO(HorasSocialesEntity entity){
        HorasSocialesDTO dto = new HorasSocialesDTO();
        dto.setId(entity.getId());
        dto.setHoras(entity.getHoras());
        dto.setPorcentaje(entity.getPorcentaje());
        dto.setCodigoEstudiante(entity.getEstudiante().getCodigo());
        dto.setNombreEstudiante(entity.getEstudiante().getNombre());
        dto.setApellidoEstudiante(entity.getEstudiante().getApellido());
        return dto;
    }

    public HorasSocialesDTO buscarHorasdeAlumno(Integer codigo){
        if (!comprobarEstudiante(codigo)){
            throw new ExceptionHorasSocialesAlumnoNoEncontrado("No se encontro ningun alumno con el codigo enviado");
        }
        HorasSocialesEntity horas = repo.buscarHorasPorCodigo(codigo);
        return ConvertirADTO(horas);
    }

    public HorasSocialesDTO crearHorasDeAlumno(Integer codigo){
        try {
            if (!comprobarEstudiante(codigo)){
                throw new ExceptionHorasSocialesAlumnoNoEncontrado("No se encontro ningun alumno con el codigo enviado");
            }
            HorasSocialesEntity entity = new HorasSocialesEntity();
            entity.setId(UUID.randomUUID());
            entity.setHoras(0);
            entity.setPorcentaje(BigDecimal.valueOf(0.00));
            entity.setEstudiante(buscarEstudiante(codigo));

            HorasSocialesEntity respuesta = repo.save(entity);
            return ConvertirADTO(respuesta);
        } catch (Exception e) {
            log.error("Hubieron problemas intentando insertar" + e.getMessage());
            throw new ExceptionCrearHorasSociales("Hubieron problemas intentando crear un nuevo registro de horas sociales");
        }
    }

    public HorasSocialesDTO actualizarHoras(UUID id, @Valid HorasSocialesDTO json){
        try {
            if (json == null){
                throw new ExceptionHorasCamposIncompletos("Los datos enviados son incorrectos o estan incompletos");
            }
            if (!comprobarEstudiante(json.getCodigoEstudiante())){
                throw new ExceptionHorasSocialesAlumnoNoEncontrado("No se encontro ningun alumno con el codigo enviado");
            }
            HorasSocialesEntity entity = repo.findById(id).orElseThrow(() -> new ExceptionRegistroDeHorasNoEncontrado("No se encontro el registro de horas sociales con el id enviado"));
            entity.setHoras(json.getHoras());
            double porcentaje = (json.getHoras() * 100.0) / 150.0;
            porcentaje = Math.round(porcentaje * 100) / 100.0;
            entity.setPorcentaje(BigDecimal.valueOf(porcentaje));
            entity.setEstudiante(buscarEstudiante(json.getCodigoEstudiante()));

            HorasSocialesEntity respuesta = repo.save(entity);
            return ConvertirADTO(respuesta);
        } catch (Exception e) {
            log.error("Hubieron problemas intentando eliminar" + e.getMessage());
            throw new ExceptionRegistroDeHorasNoActualizado("Hubieron problemas intentando eliminar un registro de horas sociales de un alumno");
        }
    }

    public HorasSocialesDTO eliminarHorasDeAlumno(UUID id){
        HorasSocialesEntity entity = repo.findById(id).orElseThrow(() -> new ExceptionRegistroDeHorasNoEncontrado("No se encontro el registro de horas sociales con el id enviado"));
        repo.deleteById(id);
        return ConvertirADTO(entity);
    }
}
