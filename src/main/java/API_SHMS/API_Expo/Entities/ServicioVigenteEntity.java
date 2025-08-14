package API_SHMS.API_Expo.Entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import java.util.UUID;

@Entity
@Table(name = "tbServicios_Vigentes")
@Data
public class ServicioVigenteEntity {
    @Id
    @Column(name = "ID_Servicio_Vigente")
    private UUID id;

    @Column(name = "ID_Proyecto", nullable = false)
    private UUID proyectoId;

    @Column(name = "ID_Estudiante", nullable = false)
    private Integer estudianteId;

    @Column(name = "Estado_Servicio_Vigente", nullable = false)
    private Integer estado;
}
