package API_SHMS.API_Expo.Models.DTO;

import lombok.Data;
import java.util.UUID;

@Data
public class ServicioVigenteDTO {
    private UUID id;
    private UUID proyectoId;
    private Integer estudianteId;
    private Integer estado;
}