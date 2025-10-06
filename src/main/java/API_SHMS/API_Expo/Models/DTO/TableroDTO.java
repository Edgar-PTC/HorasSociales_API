package API_SHMS.API_Expo.Models.DTO;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;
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
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date fechaHoraPublicacion;

    @NotBlank(message = "No puede quedarse en blanco el cuerpo de la publicacion")
    @Size(max = 1000, message = "El cuerpo del comunicado no puede superar los 1000 caracte")
    private String cuerpoPublicacion;

    @NotNull(message = "No puede faltar el id del coordinador")
    private UUID idCoordinador;

    private String nombreCoordinador;

    private String icono_coordinador;

    @NotNull(message = "No puede faltar el id del proyecto")
    private UUID idProyecto;

    private String nombreProyecto;

}
