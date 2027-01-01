package minicomputer.hardware;

public class InvalidInstructionException extends ComputerException {
    private static final long serialVersionUID = 1L;

    public InvalidInstructionException(String message) {
        super(message);
    }
}
