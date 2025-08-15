package API_SHMS.API_Expo.Entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "TBSOLICITUDES")
@Getter @Setter @ToString
@EqualsAndHashCode
public class SolicitudEntity {
    @Id
    @Column(name = "ID_SOLICITUD")
    private UUID id;

    @Column(name = "ID_ESTUDIANTE", nullable = false)
    private Integer estudianteId;

    @Column(name = "ID_PROYECTO", nullable = false)
    private UUID proyectoId;

    @Column(name = "FECHA_SOLICITUD", nullable = false)
    private LocalDate fechaSolicitud;

    @Column(name = "APROBACION", nullable = false)
    private Boolean aprobacion;
}