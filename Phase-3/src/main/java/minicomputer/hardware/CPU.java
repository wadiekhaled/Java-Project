package minicomputer.hardware;

public class CPU {
    private final String model;
    private final int cores;
    private final int clockMHz;
    private int accumulator;
    private int programCounter;

    public CPU(String model, int cores, int clockMHz) {
        if (model == null || model.trim().equals("")) {
            model = "CPU";
        }
        if (cores <= 0) {
            cores = 1;
        }
        if (clockMHz <= 0) {
            clockMHz = 1;
        }
        this.model = model;
        this.cores = cores;
        this.clockMHz = clockMHz;
        resetRegisters();
    }

    public int getAccumulator() {
        return accumulator;
    }

    public int getProgramCounter() {
        return programCounter;
    }

    public void resetRegisters() {
        accumulator = 0;
        programCounter = 0;
    }

    public void execute(RAM ram) throws InvalidInstructionException, InvalidMemoryAddressException {
        resetRegisters();
        while (true) {
            Instruction instruction = ram.fetchInstruction(programCounter);
            String opcode = instruction.getOpcode();

            switch (opcode) {
                case "LOAD":
                    accumulator = instruction.getOperand();
                    break;
                case "ADD":
                    accumulator += instruction.getOperand();
                    break;
                case "SUB":
                    accumulator -= instruction.getOperand();
                    break;
                case "DIV":
                    int divisor = instruction.getOperand();
                    if (divisor == 0) {
                        throw new InvalidInstructionException("Cannot divide by zero.");
                    }
                    accumulator /= divisor;
                    break;
                case "STORE":
                    ram.writeData(instruction.getOperand(), accumulator);
                    break;
                case "PRINT":
                    checkNoOperand(instruction);
                    System.out.println("Output: " + accumulator);
                    break;
                case "HALT":
                    checkNoOperand(instruction);
                    programCounter++;
                    return;
                default:
                    throw new InvalidInstructionException("Unknown instruction: " + opcode);
            }
            programCounter++;
        }
    }

    private void checkNoOperand(Instruction instruction) throws InvalidInstructionException {
        if (instruction.hasOperand()) {
            throw new InvalidInstructionException(instruction.getOpcode() + " takes no operand.");
        }
    }

    public String getSpecifications() {
        return "CPU: " + model + ", " + cores + " cores, " + clockMHz + " MHz";
    }
}
