package API_SHMS.API_Expo.Models.DTO;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.Column;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter @Setter @ToString
@EqualsAndHashCode
public class MovimientosDTO {

    private UUID id;

    @NotNull(message = "No puedes dejar el id del usuario vacio")
    @NotBlank(message = "No puedes dejar en blanco el id del usuario")
    private UUID idusuario;

    private String correo;

    private String rol;

    @NotNull(message = "No se puede quedar vacio la descripcion de la bitacora")
    @NotBlank(message = "No se puede quedar en blanco la descripcion de la bitacora")
    @Size(max = 100, message = "Solo se te permiten 100 caracteres en la descripcion de la bitacora")
    private String descripcion;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @NotNull(message = "No se pueden quedar vacios la hora de la bitacora")
    @PastOrPresent(message = "La bitacora no puede ser de un momento en el futuro")
    private LocalDateTime fecha_hora_bitacora;

    @NotNull(message = "No se pueden quedar vacio la categoria de la bitacora")
    @NotBlank(message = "No se pueden quedar en blanco la categoria de la bitacora")
    @Size(max = 30, message = "La categoria solo puede tener 30 caracteres maximo")
    private String categoria;

}
