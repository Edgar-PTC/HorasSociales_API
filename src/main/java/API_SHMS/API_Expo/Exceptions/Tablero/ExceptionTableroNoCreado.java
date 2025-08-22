package API_SHMS.API_Expo.Exceptions.Tablero;

public class ExceptionTableroNoCreado extends RuntimeException {
    public ExceptionTableroNoCreado(String mensaje) {
        super("No se pudo crear la publicación: " + mensaje);
    }
}