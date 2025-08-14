package API_SHMS.API_Expo.Entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "tbSolicitudes")
@Data
public class SolicitudEntity {
    @Id
    @Column(name = "ID_Solicitud")
    private UUID id;

    @Column(name = "ID_Estudiante", nullable = false)
    private Integer estudianteId;

    @Column(name = "ID_Proyecto", nullable = false)
    private UUID proyectoId;

    @Column(name = "Fecha_Solicitud", nullable = false)
    private LocalDate fechaSolicitud;

    @Column(name = "Aprobacion", nullable = false)
    private Integer aprobacion;
}