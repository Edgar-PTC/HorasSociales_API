package API_SHMS.API_Expo.Models.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RolesDTO {

    private Integer idRol;

    @NotBlank(message = "El nombre del Rol no puede quedar vacio")
    private String nombreRol;
}