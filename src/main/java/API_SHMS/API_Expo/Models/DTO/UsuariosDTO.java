package API_SHMS.API_Expo.Models.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.UUID;

@Getter @Setter @ToString @EqualsAndHashCode
public class UsuariosDTO {

    private UUID id;

    @NotBlank(message = "No puedes dejar en blanco el correo electronico")
    @Email(message = "El correo electronico debe tener formato @ricaldone.edu.sv")
    private String correo;

    @NotBlank(message = "No puedes dejar en blanco la contraseña")
    private String contrasenia;

    @NotNull
    @Positive @Getter @Setter
    private Integer id_rol;

    private String rol_nombre;
}
