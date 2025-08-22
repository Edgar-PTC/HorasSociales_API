package API_SHMS.API_Expo.Exceptions.Roles;

public class ExceptionRolNoCreado extends RuntimeException {
    private static final long serialVersionUID = 1L;
    public ExceptionRolNoCreado(String nombreRol) {
        super("No se pudo crear el rol: " + nombreRol);
    }
}
