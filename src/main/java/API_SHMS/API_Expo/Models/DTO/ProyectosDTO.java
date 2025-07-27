package API_SHMS.API_Expo.Models.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.UUID;

@Getter @Setter @ToString @EqualsAndHashCode
public class ProyectosDTO {

    //Atirbutos

    private UUID id;

    //Validacion para que el nombre del proyecto no este vacio
    @NotBlank(message = "El nombre del proyecto es obligatorio")
    private String nombre;

    //Validacion para que el concepto del proyecto no este vacio
    @NotBlank(message = "El concepto del proyecto es obligatorio")
    private String concepto;

    //Validacion para que el numero de vigencia del proyecto no sea menor de 0
    @Getter @Setter @Positive(message = "El numero debe ser positivo")
    private int vigencia;

    //Validacion para que el numero de cupos del proyecto no sea menor de 0
    @Getter @Setter @Positive(message = "El numero debe ser positivo")
    private int cupos;

    private String icono;

    private String img_muestra;
}
