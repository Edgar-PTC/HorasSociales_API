package API_SHMS.API_Expo.Entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;
import java.util.UUID;

@Entity
@Table(name = "tbTablero")
@Getter
@Setter
public class TableroEntity {

    @Id
    @Column(name = "ID_Publicacion", columnDefinition = "RAW(16)")
    private UUID idPublicacion;

    @Column(name = "Fecha_Hora_Publicacion", nullable = false)
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaHoraPublicacion;

    @Column(name = "Cuerpo_Publicacion", nullable = false, length = 200)
    private String cuerpoPublicacion;

    @Column(name = "ID_Coordinador", columnDefinition = "RAW(16)", nullable = false)
    private UUID idCoordinador;

    @Column(name = "ID_Proyecto", columnDefinition = "RAW(16)", nullable = false)
    private UUID idProyecto;
}
