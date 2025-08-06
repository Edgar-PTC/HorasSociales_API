package Exceptions;

public class ExceptionCalendarioNoEncontrado extends RuntimeException {
    public ExceptionCalendarioNoEncontrado(String id) {
        super("No se encontró la actividad con ID: " + id);
    }
}