package minicomputer.hardware;

import java.util.ArrayList;

public class RAM {
    private final int totalMB;
    private int usedMB;
    private int programMemoryMB;
    private ArrayList<Instruction> instructions = new ArrayList<>();
    private final ArrayList<Integer> addresses = new ArrayList<>();
    private final ArrayList<Integer> values = new ArrayList<>();

    public RAM(int totalMB) {
        if (totalMB <= 0) {
            totalMB = 1;
        }
        this.totalMB = totalMB;
    }

    public int getTotalMB() {
        return totalMB;
    }

    public int getUsedMB() {
        return usedMB;
    }

    public int getAvailableMB() {
        return totalMB - usedMB;
    }

    public boolean allocate(int amountMB) {
        if (amountMB <= 0 || amountMB > getAvailableMB()) {
            return false;
        }
        usedMB += amountMB;
        return true;
    }

    public boolean release(int amountMB) {
        if (amountMB <= 0 || amountMB > usedMB - programMemoryMB) {
            return false;
        }
        usedMB -= amountMB;
        return true;
    }

    public void loadProgram(Program program)
            throws InsufficientMemoryException, InvalidInstructionException {
        if (programMemoryMB != 0) {
            throw new InvalidInstructionException("Another program is already loaded.");
        }
        ArrayList<Instruction> code = program.getInstructions();
        int required = program.getRequiredMemoryMB();
        if (code.isEmpty() || required < code.size()) {
            throw new InvalidInstructionException(
                    "A program needs at least one instruction and one memory slot per instruction.");
        }
        if (!allocate(required)) {
            throw new InsufficientMemoryException("Program needs " + required
                    + " MB, but only " + getAvailableMB() + " MB is available.");
        }
        programMemoryMB = required;
        instructions = code;
    }

    public Instruction fetchInstruction(int pc) throws InvalidInstructionException {
        if (pc < 0 || pc >= instructions.size()) {
            throw new InvalidInstructionException("Program ended without HALT (PC = " + pc + ").");
        }
        return instructions.get(pc);
    }

    public void writeData(int address, int value) throws InvalidMemoryAddressException {
        checkAddress(address);
        int index = addresses.indexOf(address);
        if (index == -1) {
            addresses.add(address);
            values.add(value);
        } else {
            values.set(index, value);
        }
    }

    public int readData(int address) throws InvalidMemoryAddressException {
        checkAddress(address);
        int index = addresses.indexOf(address);
        if (index == -1) {
            return 0;
        }
        return values.get(index);
    }

    public ArrayList<Integer> getWrittenAddresses() {
        return new ArrayList<>(addresses);
    }

    private void checkAddress(int address) throws InvalidMemoryAddressException {
        int first = instructions.size();
        if (address < first || address >= programMemoryMB) {
            String range = "none";
            if (first < programMemoryMB) {
                range = first + " to " + (programMemoryMB - 1);
            }
            throw new InvalidMemoryAddressException(
                    "Invalid RAM address " + address + ". Data addresses: " + range + ".");
        }
    }

    public void releaseProgram() {
        int reserved = programMemoryMB;
        programMemoryMB = 0;
        instructions.clear();
        addresses.clear();
        values.clear();
        release(reserved);
    }
}
