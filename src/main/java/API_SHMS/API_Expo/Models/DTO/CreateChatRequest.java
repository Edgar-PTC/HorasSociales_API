package API_SHMS.API_Expo.Models.DTO;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.UUID;

// CreateChatRequest.java
@Data
public class CreateChatRequest {
    @NotNull
    private UUID usuario2Id;
}
