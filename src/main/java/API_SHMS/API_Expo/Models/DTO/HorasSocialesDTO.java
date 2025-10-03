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
    @NotNull(message = "Las horas sociales no pueden quedar vacias")
    private Integer horas;

    @Min(value = 0, message = "El porcentaje de horas sociales no puede ser menor a 0")
    @NotNull(message = "El porcentaje de horas no puede quedar vacio")
    private Double porcentaje;

    private Integer horas_finales;

    @NotNull(message = "El id del estudiante no puede quedar vacio")
    private Integer codigoEstudiante;
}
