package minicomputer.hardware;

public class InsufficientMemoryException extends ComputerException {
    private static final long serialVersionUID = 1L;

    public InsufficientMemoryException(String message) {
        super(message);
    }
}
