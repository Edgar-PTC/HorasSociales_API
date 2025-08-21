package API_SHMS.API_Expo.Models.DTO;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter @Setter @ToString
@EqualsAndHashCode
public class EspecialidadDTO {

    @Positive @Getter @Setter
    private Integer id;

    @NotBlank(message = "El nombre de la especialidad no puede quedar vacío")
    private String nombre;

    @NotBlank(message = "El orientador de la especialidad no puede quedar vacío")
    private String orientador;
}
