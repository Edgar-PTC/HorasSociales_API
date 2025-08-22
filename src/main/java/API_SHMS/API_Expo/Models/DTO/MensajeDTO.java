package API_SHMS.API_Expo.Models.DTO;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.UUID;
import java.util.Date;

@Getter
@Setter
@EqualsAndHashCode
@ToString
public class MensajeDTO {

    private UUID idMensaje;

    @NotNull(message = "La fecha y hora no pueden quedar en blanco")
    private Date fechaHoraMensaje;

    @NotBlank(message = "El mensaje no puede quedar vacío")
    @Size(max = 4000, message = "El mensaje no puede exceder los 4000 caracteres")
    private String mensaje;

    @NotNull(message = "El remitente no puede quedar en blanco")
    private UUID remitente;

    @NotNull(message = "El destinatario no puede quedar en blanco")
    private UUID destinatario;

    @NotNull(message = "El estado del mensaje no puede quedar en blanco")
    private Integer estadoMensaje;

    @NotNull(message = "El chat no puede quedar en blanco")
    private UUID chat;

    private String nombreRemitente;
    private String nombreDestinatario;
}
