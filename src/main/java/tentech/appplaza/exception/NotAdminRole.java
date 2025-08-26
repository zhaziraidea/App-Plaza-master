package tentech.appplaza.exception;

public class NotAdminRole extends RuntimeException {
    public NotAdminRole(String message) {
        super(message);
    }
}
