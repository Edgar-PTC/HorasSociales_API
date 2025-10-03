package API_SHMS.API_Expo.Entities;

import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.UUID;

@Entity
@Table(name = "TBPROYECTOS")
@Getter @Setter @ToString @EqualsAndHashCode
public class ProyectosEntity {

    @Id
    @Column(name = "ID_PROYECTO", columnDefinition = "RAW(16)")
    private UUID id;

    @Column(name = "NOMBRE_PROYECTO")
    private String nombre;

    @Column(name = "CONCEPTO_PROYECTO")
    private String concepto;

    @ManyToOne
    @JoinColumn(name = "CATEGORIA_PROYECTO", referencedColumnName = "ID_CATEGORIA", columnDefinition = "NUMBER", nullable = false)
    private CategoriaProyectoEntity categoria;

    @Column(name = "VIGENCIA_PROYECTO")
    private Boolean vigencia;

    @Column(name = "CUPOS_PROYECTOS")
    private Integer cupos;

    @Column(name = "ICONO_PROYECTO")
    private String icono;

    @Column(name = "IMG_MUESTRA")
    private String img_muestra;
}
