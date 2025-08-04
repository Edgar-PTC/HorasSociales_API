package API_SHMS.API_Expo.Models.DTO;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class MessageStatusUpdateDTO {
    @NotNull(message = "El nuevo estado es requerido")
    @Min(value = 0, message = "El estado mínimo es 0")
    @Max(value = 1, message = "El estado máximo es 1")
    private Integer status;
}
