package API_SHMS.API_Expo.Models.DTO;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Data
public class ChatDTO {
    private UUID id;

    @NotNull(message = "El id del usuario no puede quedar vacio")
    private UUID usuario1Id;

    @NotNull(message = "El id del usuario no puede quedar vacio")
    private UUID usuario2Id;

    @NotNull(message = "El estado del chat no puede quedar vacio")
    private Boolean activo;

    private List<MessageDTO> mensajes;
}

