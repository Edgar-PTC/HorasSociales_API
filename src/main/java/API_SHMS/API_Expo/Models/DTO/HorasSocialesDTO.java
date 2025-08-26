package API_SHMS.API_Expo.Models.DTO;

import jakarta.validation.constraints.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;
import java.util.UUID;

@Getter @Setter @ToString
@EqualsAndHashCode
public class HorasSocialesDTO {
    private UUID id;

    @Min(value = 0, message = "El numero de horas sociales no puede ser menor a 0")
    @Max(value = 150, message = "El limite de horas sociales no puede superar las 130 horas acumuladas")
    private Integer horas;

    @DecimalMin(value = "0.00", message = "El porcentaje de horas sociales no puede ser menor a 0")
    @DecimalMax(value = "100.00", message = "Al ser un porcentaje no puede superar el 100%")
    private BigDecimal porcentaje;

    @NotNull(message = "El id del estudiante no puede quedar vacio")
    private Integer codigoEstudiante;

    private String nombreEstudiante;

    private String apellidoEstudiante;
}
