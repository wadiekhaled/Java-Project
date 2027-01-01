package minicomputer.hardware;

public class InvalidMemoryAddressException extends ComputerException {
    private static final long serialVersionUID = 1L;

    public InvalidMemoryAddressException(String message) {
        super(message);
    }
}
