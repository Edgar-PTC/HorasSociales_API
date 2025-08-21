package API_SHMS.API_Expo.Entities;

import jakarta.persistence.*;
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

    @ManyToOne
    @JoinColumn(name = "ID_ESTUDIANTE", nullable = false)
    private EstudiantesEntity estudiante;

    @ManyToOne
    @JoinColumn(name = "ID_PROYECTO", nullable = false)
    private ProyectosEntity proyecto;

    @Column(name = "FECHA_SOLICITUD", nullable = false)
    private LocalDate fechaSolicitud;

    @Column(name = "APROBACION", nullable = false)
    private Boolean aprobacion;
}