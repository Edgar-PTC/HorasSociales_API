package API_SHMS.API_Expo.Models.DTO;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import jakarta.validation.constraints.*;
import lombok.Data;

import java.util.UUID;

@Data
public class SendMessageRequest {
    @NotBlank(message = "El contenido del mensaje no puede estar vacío")
    @Size(max = 4000, message = "El mensaje no puede exceder los 4000 caracteres")
    private String content;

    @Size(max = 200, message = "La URL de la imagen no puede exceder los 200 caracteres")
    @Pattern(regexp = "^(http|https)://.*", message = "La URL de la imagen debe comenzar con http:// o https://")
    private String imageUrl;

    @NotNull(message = "El ID del destinatario es requerido")
    private UUID recipientId;
}
