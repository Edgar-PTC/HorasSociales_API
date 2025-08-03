package API_SHMS.API_Expo.Entities;

import jakarta.persistence.*;
import lombok.Data;

import java.util.UUID;

@Entity
@Data
@Table(name = "TBSERVICIOS_VIGENTES")
public class ServicioVigenteEntity {
    @Id
    @Column(name = "ID_SERVICIO_VIGENTE", columnDefinition = "RAW(16)")
    private UUID idServicioVigente;

    @Column(name = "ID_PROYECTO", columnDefinition = "RAW(16)", nullable = false)
    private UUID idProyecto;

    @Column(name = "ID_ESTUDIANTE", nullable = false)
    private Integer idEstudiante;

    @Column(name = "ESTADO_SERVICIO_VIGENTE", nullable = false)
    private Integer estadoServicioVigente; // 0=Inactivo, 1=Activo
}
