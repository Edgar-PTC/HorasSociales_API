package API_SHMS.API_Expo.Entities;

import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Getter @Setter @ToString
@EqualsAndHashCode
@Table(name = "TBMOVIMIENTOS")
public class MovimientosEntity {

    @Id
    @Column(name = "ID_MOVIMIENTOS", nullable = false, columnDefinition = "RAW(16)")
    private UUID id;

    @ManyToOne
    @JoinColumn(name = "ID_USUARIO", nullable = false, columnDefinition = "RAW(16)")
    private UsuariosEntity usuario;

    @Column(name = "DESCRIPCION")
    private String descripcion;

    @Column(name = "FECHA_HORA_BITACORA")
    private LocalDateTime fecha_hora_bitacora;

    @Column(name = "CATEGORIA")
    private String categoria;
}
