package API_SHMS.API_Expo.Entities;

import jakarta.annotation.Nullable;
import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.UUID;

@Entity
@Table(name = "TBESTUDIANTES")
@Getter @Setter @ToString
@EqualsAndHashCode
public class EstudiantesEntity {

    @Id
    @Column(name = "CODIGO_ESTUDIANTE")
    private int id;

    @Column(name = "NOMBRE_ESTUDIANTE")
    private String nombre;

    @Column(name = "APELLIDO_ESTUDIANTE")
    private String apellido;

    @Column(name = "ANIOACADEMICO_ESTUDIANTE")
    private String año_academico;

    @OneToMany
    @JoinColumn(name = "ESPECIALIDAD_ESTUDIANTE", referencedColumnName = "ID_ESPECIALIDAD", nullable = false)
    private int especialidad;

    @Column(name = "SECCION_ACADEMICA_ESTUDIANTE")
    private String seccion_academica;

    @Column(name = "FOTO_ESTUDIANTE")
    private String foto;

    @OneToOne
    @JoinColumn(name = "ID_USUARIO", columnDefinition = "RAW(16)", referencedColumnName = "ID_USUARIO", nullable = false)
    private UUID usuario;

    @Column(name = "ESTADO_ESTUDIANTE")
    private Boolean estado;
}
