package co.com.crediya.usecase.user;

public class UserNotFoundException extends RuntimeException {
    public UserNotFoundException(String documentoIdentidad) {
        super("No existe un usuario con documento de identidad " + documentoIdentidad);
    }
}
