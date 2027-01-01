package minicomputer.hardware;

import java.util.Locale;

public class Instruction {
    private final String opcode;
    private final String operand;

    public Instruction(String text) {
        String[] parts = text.trim().split("\\s+", 2);
        opcode = parts[0].toUpperCase(Locale.ROOT);
        operand = parts.length == 2 ? parts[1] : "";
    }

    public String getOpcode() {
        return opcode;
    }

    public boolean hasOperand() {
        return !operand.isEmpty();
    }

    public int getOperand() throws InvalidInstructionException {
        try {
            return Integer.parseInt(operand);
        } catch (NumberFormatException ex) {
            throw new InvalidInstructionException(opcode + " needs one integer operand.");
        }
    }
}
