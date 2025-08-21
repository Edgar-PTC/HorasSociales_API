package API_SHMS.API_Expo.Models.DTO;

import jakarta.validation.constraints.*;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
public class MessageDTO {
    private UUID id;
    private LocalDateTime timestamp;

    @Size(max = 4000, message = "El mensaje no puede exceder los 4000 caracteres")
    private String content;

    @Size(max = 200, message = "La URL de la imagen no puede exceder los 200 caracteres")
    private String imageUrl;

    @NotNull(message = "El remitente es requerido")
    private UUID senderId;

    @NotNull(message = "El destinatario es requerido")
    private UUID recipientId;

    @Min(0) @Max(1)
    private Integer status;
}

// SendMessageRequest.java
