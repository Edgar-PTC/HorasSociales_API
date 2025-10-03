package API_SHMS.API_Expo.Models.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter @Setter @ToString
@EqualsAndHashCode
public class CategoriaProyectoDTO {

    @Positive @Getter @Setter
    private Integer id;

    @NotBlank(message = "El nombre de la categoria de proyectos no puede quedar en blanco")
    @Size(max = 100, message = "El limite de caracteres del nombre es de 100")
    private String nombre;

    @NotBlank(message = "El concepto de la categoria no puede quedar en blanco")
    @Size(max = 200, message = "El limite de caracteres del concepto es de 200")
    private String concepto;
}
