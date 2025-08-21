package API_SHMS.API_Expo.Models.DTO;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class CalendarioDTO {
    private UUID idActividad;
    private Integer idEstudiante;
    private UUID idEvento;
    private Integer asistenciaActividad;
}
