package API_SHMS.API_Expo.Models.DTO;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import java.time.LocalDateTime;
import java.util.UUID;

@Getter @Setter @ToString
@EqualsAndHashCode
public class ProrrogasDTO {
    private UUID id;

    @NotNull(message = "el id del evento no puede quedar vacio")
    private UUID idevento;

    private String concepto;

    @PastOrPresent(message = "La fecha de la prorroga debe ser de hoy o de un momento en el pasado")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime fecha_actividad;
    
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime fecha_limite_actividad;

    private UUID id_proyecto;

    private String nombre_proyecto;

    @NotNull(message = "el id del coordinador no puede quedar vacio")
    private UUID idcoordinador;

    private String nombre_coordinador;

    private String apellido_coordinador;

    @NotNull(message = "la fecha de la prorroga no puede quedar vacia")
    @PastOrPresent(message = "La fecha de la prorroga debe ser de hoy o de un momento en el pasado")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime fecha_hora_peticion;

    @NotNull(message = "la aprobacion de la prorroga no puede quedar vacia")
    private Boolean aprobacion;
}
