package API_SHMS.API_Expo.Entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "tbRoles")
@Getter
@Setter
public class RolesEntity {

    @Id
    @Column(name = "ID_Rol")
    private Integer idRol;

    @Column(name = "Nombre_Rol", nullable = false, unique = true)
    private String nombreRol;
}