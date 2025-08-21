package API_SHMS.API_Expo.Entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "TBESPECIALIDADES")
@Getter @Setter @ToString
@EqualsAndHashCode
public class EspecialidadEntity {
    @Id
    @Column(name = "ID_ESPECIALIDAD")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sq_Especialidades")
    @SequenceGenerator(name = "sq_Especialidades", sequenceName = "sq_Especialidades", allocationSize = 1)
    private Integer id;

    @Column(name = "NOMBRE_ESPECIALIDAD", nullable = false, length = 40)
    private String nombre;

    @Column(name = "ORIENTADOR_ESPECIALIDAD", nullable = false, unique = true, length = 30)
    private String orientador;

    @OneToMany(mappedBy = "especialidad", cascade = CascadeType.ALL)
    private List<EstudiantesEntity> estudiantes;
}