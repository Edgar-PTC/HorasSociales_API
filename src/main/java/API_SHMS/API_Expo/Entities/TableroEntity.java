package API_SHMS.API_Expo.Entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;
import java.util.UUID;

@Entity
@Table(name = "TBTABLERO")
@Getter
@Setter
public class TableroEntity {

    @Id
    @Column(name = "ID_PUBLICACION", columnDefinition = "RAW(16)")
    private UUID idPublicacion;

    @Column(name = "FECHA_HORA_PUBLICACION", nullable = false)
    private Date fechaHoraPublicacion;

    @Column(name = "CUERPO_PUBLICACION", nullable = false, length = 200)
    private String cuerpoPublicacion;

    @ManyToOne
    @JoinColumn(name = "ID_COORDINADOR", columnDefinition = "RAW(16)", nullable = false)
    private AdministradoresEntity Coordinador;

    @ManyToOne
    @JoinColumn(name = "ID_PROYECTO", columnDefinition = "RAW(16)", nullable = false)
    private ProyectosEntity Proyecto;
}
