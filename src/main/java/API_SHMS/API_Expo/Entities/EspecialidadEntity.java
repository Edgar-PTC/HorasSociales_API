package API_SHMS.API_Expo.Entities;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "tbEspecialidades")
@Data
public class EspecialidadEntity {
    @Id
    @Column(name = "ID_Especialidad")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sq_Especialidades")
    @SequenceGenerator(name = "sq_Especialidades", sequenceName = "sq_Especialidades")
    private Integer id;

    @Column(name = "Nombre_Especialidad", nullable = false, length = 40)
    private String nombre;

    @Column(name = "Grupo_Tecnico_Especialidad", nullable = false)
    private Integer grupoTecnico;

    @Column(name = "Orientador_Especialidad", nullable = false, unique = true, length = 30)
    private String orientador;
}