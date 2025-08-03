package API_SHMS.API_Expo.Models.DTO;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;
import java.util.UUID;

@Data
public class SolicitudDTO {
    private UUID idSolicitud;

    @NotNull(message = "El ID del estudiante es obligatorio")
    private Integer idEstudiante;

    @NotNull(message = "El ID del proyecto es obligatorio")
    private UUID idProyecto;

    private LocalDate fechaSolicitud;

    @NotNull(message = "El estado de aprobación es obligatorio")
    private Integer aprobacion;
}
