package API_SHMS.API_Expo.Exceptions.Tablero;

public class ExceptionTableroNoEncontrado extends RuntimeException {
    public ExceptionTableroNoEncontrado(String id) {
        super("Publicación con ID " + id + " no encontrada.");
    }
}
