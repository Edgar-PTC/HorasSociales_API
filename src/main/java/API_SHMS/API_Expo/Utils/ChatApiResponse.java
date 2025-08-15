package API_SHMS.API_Expo.Utils;

import lombok.Data;

@Data
public class ChatApiResponse<T> {
    private boolean success;
    private String message;
    private T data;

    public static <T> ChatApiResponse<T> success(T data) {
        ChatApiResponse<T> response = new ChatApiResponse<>();
        response.setSuccess(true);
        response.setMessage("Operación exitosa");
        response.setData(data);
        return response;
    }

    public static <T> ChatApiResponse<T> error(String message) {
        ChatApiResponse<T> response = new ChatApiResponse<>();
        response.setSuccess(false);
        response.setMessage(message);
        return response;
    }
}