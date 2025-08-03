package API_SHMS.API_Expo.Models.DTO;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class EspecialidadDTO {
    private Integer idEspecialidad;

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 40, message = "El nombre no puede exceder 40 caracteres")
    private String nombreEspecialidad;

    @NotNull(message = "El grupo técnico es obligatorio")
    @Positive(message = "El grupo técnico debe ser positivo")
    private Integer grupoTecnicoEspecialidad;

    @NotBlank(message = "El orientador es obligatorio")
    @Size(max = 30, message = "El orientador no puede exceder 30 caracteres")
    private String orientadorEspecialidad;
}
