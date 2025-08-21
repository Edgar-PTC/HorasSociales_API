package API_SHMS.API_Expo.Models.DTO;

import lombok.Getter;
import lombok.Setter;

import java.util.Date;
import java.util.UUID;

@Getter
@Setter
public class TableroDTO {
    private UUID idPublicacion;
    private Date fechaHoraPublicacion;
    private String cuerpoPublicacion;
    private UUID idCoordinador;
    private UUID idProyecto;
}
