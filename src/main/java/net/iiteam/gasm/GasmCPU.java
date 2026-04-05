package net.iiteam.gasm;

import net.iiteam.gasm.api.IODevice;
import net.iiteam.gasm.exceptions.AddressOOBException;
import net.iiteam.gasm.exceptions.InvalidArgumentException;
import net.iiteam.gasm.memory.ExternalMemory;
import net.iiteam.gasm.memory.Register;

import java.nio.ByteBuffer;
import java.util.*;

/**
 * Main processing class for GASM.
 * Contains registers, accesses external memory and I/O devices.
 * @author Gabriel (gabriel@iiteam.net)
 * @since 1.0.0
 */
public class GasmCPU {
    public enum FLAGS {
        ZERO(1<<0),
        SIGN(1<<1),
        OVERFLOW(1<<2);

        private final int bit;

        FLAGS(int bit) {
            this.bit = bit;
        }

        public int getBit() {
            return bit;
        }
    }

    private static List<String> VALID_REGISTERS = new ArrayList<String>() {{add("eax");add("ebx");add("ecx");add("edx");}};

    // Registers
    private HashMap<String, Register> registers = new HashMap<String, Register>() {{
        put("eax", new Register("eax"));
        put("ebx", new Register("ebx"));
        put("ecx", new Register("ecx"));
        put("edx", new Register("edx"));
    }};
    // Instruction Pointer (IP)
    public int eip = 0;
    private Stack<byte[]> stack = new Stack<>();
    private int flags = 0;
    private HashMap<String, Integer> labels = new HashMap<>();
    private HashMap<String, Integer> functions = new HashMap<>();
    private ExternalMemory externalMemory;
    private List<IODevice> ioDevices = new ArrayList<>();

    /**
     * Get a CPU register
     * @param name Name of the register
     * @return register that can be used
     * @throws InvalidArgumentException if register name is invalid
     */
    public Register getRegister(String name) {
        if (!isValidRegister(name)) throw new InvalidArgumentException("Cannot get register \""+name+"\"");
        return registers.get(name);
    }

    /**
     * Used to check if specific CPU flag is set
     * @param flag Flag to check
     * @return Whether flag is set
     */
    public boolean hasFlag(FLAGS flag) {
        return (flags & flag.bit) != 0;
    }

    /**
     * Clears CPU flag
     * @param flag Flag to clear
     */
    public void clearFlag(FLAGS flag) {
        flags &= ~flag.bit;
    }

    /**
     * Sets CPU flag
     * @param flag Flag to set
     */
    public void setFlag(FLAGS flag) {
        flags |= flag.bit;
    }

    /**
     * Adds a label (jump instructions reference those)
     * @param name Name of the label
     */
    public void addLabel(String name) {
        labels.put(name, eip);
    }

    /**
     * Get instruction pointer of the label
     * @param name Name of the label
     * @return EIP (instruction pointer) of the label or -1 if label doesn't exist
     */
    public int getLabel(String name) {
        return labels.getOrDefault(name, -1);
    }

    public void clearLabels() {
        labels.clear();
    }

    /**
     * Add a function (referenced by the call instruction)
     * @param name Name of the function
     */
    public void addFunction(String name) {
        functions.put(name, eip);
    }

    /**
     * Get instruction pointer of the function
     * @param name Name of the function
     * @return EIP (instruction pointer) of the function or -1 if function doesn't exist
     */
    public int getFunction(String name) {
        return functions.getOrDefault(name, -1);
    }

    public void clearFunctions() {
        functions.clear();
    }

    /**
     * Push data onto the stack (limit is 4 bytes as registers can take at most 4 bytes of data).
     * WARNING: If data exceeds 4 bytes ONLY first 4 bytes will be pushed onto the stack.
     * @param value Data to push
     */
    public void push(byte[] value) {
        stack.push(ByteBuffer.allocate(4).put(value,0,4).array());
    }

    /**
     * Pops data from stack.
     * @return Data from stack (max 4 bytes)
     */
    public byte[] pop() {
        return stack.pop();
    }

    public ExternalMemory externalMemory() {
        return externalMemory;
    }

    public int installIODevice(IODevice device) {
        ioDevices.add(device);
        return ioDevices.size()-1;
    }

    public IODevice getDevice(int address) {
        if (address < 0 || address >= ioDevices.size()) throw new AddressOOBException("IO Device address is outside permitted range");
        return ioDevices.get(address);
    }

    public void uninstallDevices() {
        ioDevices.clear();
    }

    public void reset() {
        clearLabels();
        clearFunctions();
        uninstallDevices();
        flags = 0;
        eip = 0;
        for (Register reg : registers.values()) {
            reg.clear();
        }
    }

    public void printRegisters() {
        Logger.Info("Registers:");
        for (Map.Entry<String, Register> register : registers.entrySet()) {
            Logger.Info("Register \""+register.getKey()+"\" = "+ByteUtil.byteArrayToString(register.getValue().getBytes()));
        }
    }

    public static boolean isValidRegister(String register) {
        return VALID_REGISTERS.contains(register);
    }

    public GasmCPU() {
        externalMemory = new ExternalMemory(1024);
    }

    public GasmCPU(int size) {
        externalMemory = new ExternalMemory(size);
    }
}
