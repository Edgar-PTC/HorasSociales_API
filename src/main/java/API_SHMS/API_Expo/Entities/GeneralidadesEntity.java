package API_SHMS.API_Expo.Entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.UUID;

@Entity
@Table(name = "TBGENERALIDADES")
@Getter @Setter @ToString
@EqualsAndHashCode
public class GeneralidadesEntity {

    @Id
    @Column(name = "ID_GENERALIDAD")
    private Integer id;

    @Column(name = "NOMBRE_GENERALIDAD")
    private String nombre;

    @Column(name = "VALOR_GENERALIDAD")
    private String valor;
}
