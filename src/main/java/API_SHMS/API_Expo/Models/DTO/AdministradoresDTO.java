package API_SHMS.API_Expo.Models.DTO;

import API_SHMS.API_Expo.Entities.ProyectosEntity;
import API_SHMS.API_Expo.Entities.RolesEntity;
import API_SHMS.API_Expo.Entities.UsuariosEntity;
import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.UUID;

@Getter @Setter @ToString @EqualsAndHashCode
public class AdministradoresDTO {
    private UUID id;

    @NotBlank(message = "El nombre del administrador no puede quedar vacio")
    @Size(min = 4, max = 30, message = "El nombre del administrador no puede ser mayor a 30 letras")
    private String nombre;

    @NotBlank(message = "El apellido del administrador no puede quedar vacio")
    @Size(min = 4, max = 30, message = "El apellido del administrador no puede ser mayor a 30 letras")
    private String apellido;

    @NotBlank(message = "la URL de la foto de perfil del administrador no puede quedar vacio")
    private String foto_perfil;

    @NotNull(message = "No puede faltar el id del usuario")
    private UUID idUsuario;

    private String correo_electronico;

    private String constrasenia;

    private String rol;

    private UUID id_proyecto;

    private String nombre_Proyecto;

    @NotNull(message = "El estado del administrador no puede quedar vacio")
    private Boolean estado_admin;
}
