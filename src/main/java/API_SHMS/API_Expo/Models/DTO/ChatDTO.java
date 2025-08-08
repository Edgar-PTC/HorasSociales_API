package API_SHMS.API_Expo.Models.DTO;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Data
public class ChatDTO {
    private UUID id;

    @NotNull
    private UUID usuario1Id;
    private String usuario1Nombre;

    @NotNull
    private UUID usuario2Id;
    private String usuario2Nombre;

    private LocalDateTime fechaCreacion;
    private Boolean activo;
    private List<MessageDTO> mensajes;
}

