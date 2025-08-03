package API_SHMS.API_Expo.Models.DTO;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.UUID;

@Data
public class ServicioVigenteDTO {
    private UUID idServicioVigente;

    @NotNull(message = "El ID del proyecto es obligatorio")
    private UUID idProyecto;

    @NotNull(message = "El ID del estudiante es obligatorio")
    private Integer idEstudiante;

    @NotNull(message = "El estado es obligatorio")
    private Integer estadoServicioVigente;
}