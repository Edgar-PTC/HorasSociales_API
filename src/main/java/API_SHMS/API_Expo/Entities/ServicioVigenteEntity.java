package API_SHMS.API_Expo.Entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@Table(name = "TBSERVICIOS_VIGENTES")
@Getter @Setter @ToString
@EqualsAndHashCode
public class ServicioVigenteEntity {
    @Id
    @Column(name = "ID_SERVICIO_VIGENTE")
    private UUID id;

    @ManyToOne
    @JoinColumn(name = "ID_PROYECTO", columnDefinition = "RAW(16)", nullable = false)
    private ProyectosEntity proyecto;

    @ManyToOne
    @JoinColumn(name = "ID_ESTUDIANTE", nullable = false)
    private EstudiantesEntity estudiante;

    @Column(name = "ESTADO_SERVICIO_VIGENTE", nullable = false)
    private Boolean estado;
}
