package API_SHMS.API_Expo.Entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.UUID;

@Entity
@Table(name = "TBUSUARIOS")
@Getter @Setter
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

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ID_ROL", referencedColumnName = "ID_ROL")
    private RolesEntity rol;

    @Override
    public String toString() {
        return "UsuariosEntity{" +
                "id=" + id +
                ", correo='" + correo + '\'' +
                ", contrasenia='" + contrasenia + '\'' +
                ", rol=" + rol +
                '}';
    }
}
