package API_SHMS.API_Expo.Models.DTO;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class CalendarioDTO {
    private UUID idActividad;

    @NotNull(message = "El id del estudiante no puede faltar")
    private Integer idEstudiante;

    private String nombre_Estudiante;

    private String apellido_Estudiante;

    private String nombre_Especialidad;

    @NotNull(message = "El id del evento no puede faltar")
    private UUID idEvento;

    private UUID id_Proyecto;

    private String nombre_Proyecto;

    private Boolean estado;

    @NotNull(message = "No puedes dejar la asistencia al evento vacia")
    private Boolean asistenciaActividad;
}