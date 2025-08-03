package API_SHMS.API_Expo.Entities;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.util.UUID;

@Entity
@Data
@Table(name = "TBSOLICITUDES")
public class SolicitudEntity {
    @Id
    @Column(name = "ID_SOLICITUD", columnDefinition = "RAW(16)")
    private UUID idSolicitud;

    @Column(name = "ID_ESTUDIANTE", nullable = false)
    private Integer idEstudiante;

    @Column(name = "ID_PROYECTO", columnDefinition = "RAW(16)", nullable = false)
    private UUID idProyecto;

    @Column(name = "FECHA_SOLICITUD", nullable = false)
    private LocalDate fechaSolicitud;

    @Column(name = "APROBACION", nullable = false)
    private Integer aprobacion; // 0=Rechazado, 1=Aprobado, 2=Pendiente
}
