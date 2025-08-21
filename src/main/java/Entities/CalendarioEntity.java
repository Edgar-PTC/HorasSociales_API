package API_SHMS.API_Expo.Entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Entity
@Table(name = "tbCalendario")
@Getter
@Setter
public class CalendarioEntity {

    @Id
    @Column(name = "ID_Actividad", columnDefinition = "RAW(16)")
    private UUID idActividad;

    @Column(name = "ID_Estudiante", nullable = false)
    private Integer idEstudiante;

    @Column(name = "ID_Evento", columnDefinition = "RAW(16)", nullable = false)
    private UUID idEvento;

    @Column(name = "Asistencia_Actividad", nullable = false)
    private Integer asistenciaActividad;
}
