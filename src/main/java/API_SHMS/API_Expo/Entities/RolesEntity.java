package API_SHMS.API_Expo.Entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "TBROLES")
@Getter
@Setter
public class RolesEntity {

    @Id
    @Column(name = "ID_ROL")
    private Integer idRol;

    @Column(name = "NOMBRE_ROL", nullable = false, unique = true)
    private String nombreRol;
}