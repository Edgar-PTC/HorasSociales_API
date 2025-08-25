package API_SHMS.API_Expo.Models.DTO;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Getter @Setter @ToString
@EqualsAndHashCode
public class EventosDTO {
    //atributos
    private UUID id;

    @NotBlank(message = "La descripcion del evento no puede quedar vacío")
    @Size(max = 1000, message = "La descripcion no puede superar los 1000 caracteres")
    private String descripcion;

    @NotNull(message = "El id del coordinador que creo el evento no puede faltar")
    private UUID id_coordinador;

    @NotNull(message = "El id del proyecto al que pertenece el evento no puede faltar")
    private UUID id_proyecto;

    private String nombre_proyecto;

    @NotNull(message = "No puede quedar en blanco la fecha en la que se creo el evento")
    @PastOrPresent(message = "La fecha de creacion debe ser de hoy o de un momento en el pasado")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate fecha_creacion;

    @NotNull(message = "No puede quedar en blanco la fecha en la que se realizara el evento")
    @Future(message = "La fecha y hora a al que se realiza el evento debe ser en un momento en el futuro")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime fecha_hora_actividad;

    @NotBlank(message = "El lugar donde se realiza la actividad no puede quedar vacía")
    @Size(max = 100, message = "El lugar no puede tener mas de 100 caracteres")
    private String lugar;

    @Setter @Getter @NotNull(message = "El estado del evento no puede quedar vacio")
    private Boolean estado;

    @NotNull(message = "No pueden faltar las horas que se consigan en este evento")
    private Integer horas_ganadas;

    @NotNull(message = "No puede quedar en blanco la fecha limite del evento")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime fecha_hora_limite;
}
