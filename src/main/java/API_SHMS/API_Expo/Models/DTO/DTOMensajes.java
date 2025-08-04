package API_SHMS.API_Expo.Models.DTO;
import jakarta.validation.constraints.*;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
public class DTOMensajes {
    @Null(message = "El ID debe ser generado por el sistema")
    private UUID id;

    @Null(message = "La fecha/hora debe ser generada por el sistema")
    private LocalDateTime timestamp;

    @Size(max = 4000000, message = "El mensaje no puede exceder los 4,000,000 caracteres")
    private String content;

    @Size(max = 200, message = "La URL de la imagen no puede exceder los 200 caracteres")
    @Pattern(regexp = "^(http|https)://.*", message = "La URL de la imagen debe comenzar con http:// o https://")
    private String imageUrl;

    @NotNull(message = "El ID del remitente es requerido")
    private UUID senderId;

    @Email(message = "El email del remitente debe ser válido")
    private String senderEmail;

    @NotNull(message = "El ID del destinatario es requerido")
    private UUID recipientId;

    @Email(message = "El email del destinatario debe ser válido")
    private String recipientEmail;

    @Min(value = 0, message = "El estado mínimo es 0")
    @Max(value = 1, message = "El estado máximo es 1")
    private Integer status;
}

