package API_SHMS.API_Expo.Models.DTO;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;
import java.util.UUID;

@Getter
@Setter
public class TableroDTO {
    private UUID idPublicacion;

    @NotNull(message = "No puede quedar en blanco la fecha en la que se creo la publicacion")
    @PastOrPresent(message = "La fecha de creacion debe ser de hoy o de un momento en el pasado")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date fechaHoraPublicacion;

    @NotBlank(message = "No puede quedarse en blanco el cuerpo de la publicacion")
    private String cuerpoPublicacion;

    @NotNull(message = "No puede faltar el id del coordinador")
    private UUID idCoordinador;

    private String nombreCoordinador;

    @NotNull(message = "No puede faltar el id del proyecto")
    private UUID idProyecto;

    private String nombreProyecto;

    private String icono_proyecto;
}
