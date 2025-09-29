package API_SHMS.API_Expo.Models.DTO;

import jakarta.validation.constraints.NotNull;
import lombok.*;
import org.springframework.boot.context.properties.bind.DefaultValue;

import java.util.UUID;

@Getter @Setter @ToString
@EqualsAndHashCode
public class ServicioVigenteDTO {
    private UUID id;

    @NotNull(message = "No puede hacer falta el proyecto")
    private UUID proyectoId;

    private String proyecto_nombre;

    private String proyecto_icono;

    @NotNull(message = "No puede hacer falta el codigo del estudiante")
    private Integer estudianteId;

    private String nombre_estudiante;

    private String apellido_estudiante;

    private String foto_perfil;

    private String especialidad;

    @NotNull(message = "No puede faltar el estado del servicio del estudiante")
    private Boolean estado;
}