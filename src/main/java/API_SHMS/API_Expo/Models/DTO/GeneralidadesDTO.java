package API_SHMS.API_Expo.Models.DTO;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotNull;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter @Setter @ToString
@EqualsAndHashCode
public class GeneralidadesDTO {

    private Integer id;

    @NotNull(message = "El nombre del campo no puede quedar vacio")
    private String nombre;

    @NotNull(message = "El valor del campo no puede quedar vacio")
    private String valor;
}
