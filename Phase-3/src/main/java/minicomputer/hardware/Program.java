package minicomputer.hardware;

import java.util.ArrayList;

public class Program {
    private final String name;
    private final int requiredMemoryMB;
    private final ArrayList<Instruction> instructions = new ArrayList<>();

    public Program(String name, int requiredMemoryMB) {
        if (name == null || name.trim().isEmpty() || requiredMemoryMB <= 0) {
            throw new IllegalArgumentException("A program needs a name and positive memory.");
        }
        this.name = name;
        this.requiredMemoryMB = requiredMemoryMB;
    }

    public String getName() {
        return name;
    }

    public int getRequiredMemoryMB() {
        return requiredMemoryMB;
    }

    public void addInstruction(Instruction instruction) {
        if (instruction == null) {
            throw new IllegalArgumentException("Instruction is required.");
        }
        instructions.add(instruction);
    }

    public ArrayList<Instruction> getInstructions() {
        return new ArrayList<>(instructions);
    }
}
