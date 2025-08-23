package API_SHMS.API_Expo.Entities;

import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name = "TBHORAS_SOCIALES")
@Getter @Setter @ToString
@EqualsAndHashCode
public class HorasSocialesEntity {

    @Id
    @Column(name = "ID_HORAS", columnDefinition = "RAW(16)", nullable = false)
    private UUID id;

    @Column(name = "NUMERO_HORAS", nullable = false)
    private Integer horas;

    @Column(name = "PORCENTAJE_HORAS", nullable = false, columnDefinition = "NUMBER(5,2)")
    private BigDecimal porcentaje;

    @OneToOne
    @JoinColumn(name = "CODIGO_ESTUDIANTE", columnDefinition = "RAW(16)", nullable = false)
    private EstudiantesEntity estudiante;
}
