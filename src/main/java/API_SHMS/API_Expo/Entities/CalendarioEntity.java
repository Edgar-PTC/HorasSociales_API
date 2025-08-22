package API_SHMS.API_Expo.Entities;

import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.UUID;

@Entity
@Table(name = "TBCALENDARIO")
@Getter @Setter @ToString
@EqualsAndHashCode
public class CalendarioEntity {

    @Id
    @Column(name = "ID_ACTIVIDAD", columnDefinition = "RAW(16)")
    private UUID idActividad;

    @ManyToOne
    @JoinColumn(name = "ID_ESTUDIANTE", nullable = false)
    private EstudiantesEntity Estudiante;

    @ManyToOne
    @JoinColumn(name = "ID_EVENTO", columnDefinition = "RAW(16)", nullable = false)
    private EventosEntity Evento;

    @Column(name = "ASISTENCIA_ACTIVIDAD", nullable = false)
    private Boolean asistenciaActividad;
}
