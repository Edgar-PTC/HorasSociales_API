package API_SHMS.API_Expo.Models.DTO;

import lombok.Data;
import java.time.LocalDate;
import java.util.UUID;

@Data
public class SolicitudDTO {
    private UUID id;
    private Integer estudianteId;
    private UUID proyectoId;
    private LocalDate fechaSolicitud;
    private Integer aprobacion;
}
