package API_SHMS.API_Expo.Entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.UUID;

@Entity
@Table(name = "TBUSUARIOS")
@Getter @Setter @ToString
@EqualsAndHashCode
public class UsuariosEntity {

    //Atributos - columnas
    @Id
    @Column(name = "ID_USUARIO")
    private UUID id;

    @Column(name = "CORREO_ELECTRONICO")
    private String correo;

    @Column(name = "CONTRASENIA")
    private String contrasenia;

    @Column(name = "ID_ROL")
    private Integer id_rol;

    public @NotNull(message = "El destinatario no puede quedar en blanco") UUID getIdUsuario() {
        return null;
    }

    public String getCorreoElectronico() {
        return null;
    }
}
