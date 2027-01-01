package minicomputer.hardware;

public class ComputerPoweredOffException extends ComputerException {
    private static final long serialVersionUID = 1L;

    public ComputerPoweredOffException(String message) {
        super(message);
    }
}
