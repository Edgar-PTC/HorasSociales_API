package API_SHMS.API_Expo.Models.DTO;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import lombok.Data;
import java.time.LocalDate;
import java.util.UUID;

@Data
public class SolicitudDTO {
    private UUID id;

    @NotNull(message = "El codigo del estudiante no puede quedar vacio")
    private Integer estudianteId;

    @NotNull(message = "El id del proyecto no puede quedar vacio")
    private UUID proyectoId;

    @NotNull(message = "No puede quedar en blanco la fecha en la que se creo el evento")
    @PastOrPresent(message = "La fecha de creacion debe ser de hoy o de un momento en el pasado")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate fechaSolicitud;

    @NotNull(message = "El estado de la solicitud no puede quedar vacia")
    private Boolean aprobacion;
}
