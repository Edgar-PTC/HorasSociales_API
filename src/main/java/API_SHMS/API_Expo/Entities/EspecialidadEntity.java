package API_SHMS.API_Expo.Entities;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "TBESPECIALIDADES")
public class EspecialidadEntity {
    @Id
    @Column(name = "ID_ESPECIALIDAD")
    private Integer idEspecialidad;

    @Column(name = "NOMBRE_ESPECIALIDAD", nullable = false, length = 40)
    private String nombreEspecialidad;

    @Column(name = "GRUPO_TECNICO_ESPECIALIDAD", nullable = false)
    private Integer grupoTecnicoEspecialidad;

    @Column(name = "ORIENTADOR_ESPECIALIDAD", nullable = false, length = 30, unique = true)
    private String orientadorEspecialidad;
}
