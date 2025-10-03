package API_SHMS.API_Expo.Entities;

import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "TBCATEGORIAS_PROYECTOS")
@Getter @Setter @ToString @EqualsAndHashCode
public class CategoriaProyectoEntity {
    @Id
    @Column(name = "ID_CATEGORIA")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sq_Categorias")
    @SequenceGenerator(name = "sq_Categorias", sequenceName = "sq_Categorias", allocationSize = 1)
    private Integer id;

    @Column(name = "NOMBRE_CATEGORIA", nullable = false, length = 100)
    private String nombre;

    @Column(name = "CONCEPTO_CATEGORIA", nullable = false, length = 200)
    private String concepto;
}
