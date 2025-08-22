package API_SHMS.API_Expo.Exceptions.Chats;

import org.hibernate.validator.constraints.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class ChatNotFoundException extends RuntimeException {
    public ChatNotFoundException(java.util.UUID message) {
        super(String.valueOf(message));
    }

    public ChatNotFoundException(UUID chatId) {
        super("Chat no encontrado con ID: " + chatId);
    }
}