package Exceptions;

public class ExceptionTableroNoEncontrado extends RuntimeException {
    public ExceptionTableroNoEncontrado(String id) {
        super("Publicación con ID " + id + " no encontrada.");
    }
}
