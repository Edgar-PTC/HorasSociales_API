package API_SHMS.API_Expo.Entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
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

    @Column(name = "ID_PROYECTO", nullable = false)
    private UUID proyectoId;

    @Column(name = "ID_ESTUDIANTE", nullable = false)
    private Integer estudianteId;

    @Column(name = "ESTADO_SERVICIO_VIGENTE", nullable = false)
    private Boolean estado;
}
