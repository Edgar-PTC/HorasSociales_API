package API_SHMS.API_Expo.Entities;

import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.UUID;

@Entity
@Table(name = "TBADMINISTRADORES")
@Getter @Setter @ToString
@EqualsAndHashCode
public class AdministradoresEntity {
    @Id
    @Column(name = "ID_ADMINISTRADOR", nullable = false, columnDefinition = "RAW(16)")
    private UUID id;

    @Column(name = "NOMBRE_ADMINISTRADOR")
    private String nombre;

    @Column(name = "APELLIDO_ADMINISTRADOR")
    private String apellido;

    @Column(name = "FOTO_PERFIL")
    private String foto_perfil;

    @OneToOne
    @JoinColumn(name = "ID_USUARIO", nullable = false, columnDefinition = "RAW(16)")
    private UsuariosEntity usuario;

    @ManyToOne
    @JoinColumn(name = "ID_PROYECTO_ASIGNADO", nullable = true, columnDefinition = "RAW(16)")
    private ProyectosEntity proyecto_asignado;

    @Column(name = "ESTADO_ADMINISTRADOR")
    private Boolean estado_admin;
}
