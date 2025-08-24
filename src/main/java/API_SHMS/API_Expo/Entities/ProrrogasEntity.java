package API_SHMS.API_Expo.Entities;

import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "TBPRORROGAS")
@Getter @Setter @ToString
@EqualsAndHashCode
public class ProrrogasEntity {
    @Id
    @Column(name = "ID_PRORROGA", nullable = false)
    private UUID id;

    @ManyToOne
    @JoinColumn(name = "ID_EVENTO", nullable = false)
    private EventosEntity evento;

    @ManyToOne
    @JoinColumn(name = "ID_COORDINADOR", nullable = false)
    private AdministradoresEntity coordinador;

    @Column(name = "FECHA_HORA_PETICION", nullable = false)
    private LocalDateTime fecha_hora_peticion;

    @Column(name = "APROBACION", nullable = false)
    private Boolean aprobacion;
}
