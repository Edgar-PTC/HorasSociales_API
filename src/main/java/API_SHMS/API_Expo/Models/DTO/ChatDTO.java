package API_SHMS.API_Expo.Models.DTO;

import jakarta.validation.constraints.NotNull;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.UUID;

@Getter
@Setter
@EqualsAndHashCode
@ToString
public class ChatDTO {

    private UUID idChat;

    @NotNull(message = "El primer usuario no puede quedar en blanco")
    private UUID usuario1;

    @NotNull(message = "El segundo usuario no puede quedar en blanco")
    private UUID usuario2;

    @NotNull(message = "El estado del chat no puede quedar en blanco")
    private Integer estadoChat;

    private String nombreUsuario1;
    private String nombreUsuario2;
}
