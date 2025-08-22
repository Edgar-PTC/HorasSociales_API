package API_SHMS.API_Expo.Exceptions.Message;

import org.hibernate.validator.constraints.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class MensajeNotFoundException extends RuntimeException {
    public MensajeNotFoundException(java.util.UUID message) {
        super();
    }

    public MensajeNotFoundException(UUID mensajeId) {
        super("Mensaje no encontrado con ID: " + mensajeId);
    }
}
