package API_SHMS.API_Expo.Exceptions.Message;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class MensajeValidationException extends RuntimeException {
    public MensajeValidationException(String message) {
        super(message);
    }
}
