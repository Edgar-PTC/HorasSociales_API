package API_SHMS.API_Expo.Exceptions.Roles;

public class ExceptionRolNoEncontrado extends RuntimeException {
    public ExceptionRolNoEncontrado(String message) {
        super(message);
    }
    public ExceptionRolNoEncontrado(String message, Throwable cause) {
        super(message, cause);
    }
    public ExceptionRolNoEncontrado(Throwable cause) {
        super(cause);
    }
    public ExceptionRolNoEncontrado() {
        super("Rol no encontrado");
    }

    private static final long serialVersionUID = 1L;
}