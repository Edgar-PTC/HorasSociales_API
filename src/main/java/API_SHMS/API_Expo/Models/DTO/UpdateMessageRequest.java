package API_SHMS.API_Expo.Models.DTO;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class UpdateMessageRequest {
    @Size(max = 4000, message = "El contenido no puede exceder 4000 caracteres")
    private String content;

    @Size(max = 200, message = "La URL de imagen no puede exceder 200 caracteres")
    private String imageUrl;

    @Min(value = 0, message = "Estado mínimo es 0 (no leído)")
    @Max(value = 1, message = "Estado máximo es 1 (leído)")
    private Integer status;
}
