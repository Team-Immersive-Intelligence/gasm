package net.iiteam.gasm;

import net.iiteam.gasm.api.IODevice;
import net.iiteam.gasm.exceptions.AddressOOBException;
import net.iiteam.gasm.exceptions.InvalidArgumentException;

import java.util.*;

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

    // Registers
    private HashMap<String, Integer> registers = new HashMap<String, Integer>() {{
        put("eax", 0);
        put("ebx", 0);
        put("ecx", 0);
        put("edx", 0);
    }};
    // Instruction Pointer (IP)
    public int eip = 0;
    private Stack<Integer> stack = new Stack<>();
    private int flags = 0;
    private HashMap<String, Integer> labels = new HashMap<>();
    private HashMap<String, Integer> functions = new HashMap<>();
    private Memory externalMemory;
    private List<IODevice> ioDevices = new ArrayList<>();

    public void setRegisterValue(String register, int value) {
        registers.replace(register, value);
    }

    public int getRegisterValue(String register) {
        return registers.get(register);
    }

    public boolean hasFlag(FLAGS flag) {
        return (flags & flag.bit) != 0;
    }

    public void clearFlag(FLAGS flag) {
        flags &= ~flag.bit;
    }

    public void setFlag(FLAGS flag) {
        flags |= flag.bit;
    }

    public void addLabel(String name) {
        labels.put(name, eip);
    }

    public int getLabel(String name) {
        return labels.getOrDefault(name, -1);
    }

    public void clearLabels() {
        labels.clear();
    }

    public void addFunction(String name) {
        functions.put(name, eip);
    }

    public int getFunction(String name) {
        return functions.getOrDefault(name, -1);
    }

    public void clearFunctions() {
        functions.clear();
    }

    public void push(int value) {
        Logger.Debug("Pushing "+value+" onto stack");
        stack.push(value);
    }

    public int pop() {
        int value = stack.pop();
        Logger.Debug("Popping "+value+" from stack");
        return value;
    }

    public Memory ExternalMemory() {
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
        for (String register : registers.keySet())
            setRegisterValue(register, 0);
    }

    public void printRegisters() {
        Logger.Info("Registers:");
        for (Map.Entry<String, Integer> register : registers.entrySet()) {
            Logger.Info("Register \""+register.getKey()+"\" = "+register.getValue());
        }
    }

    public static boolean isValidRegister(String register) {
        final List<String> regs = new ArrayList<String>() {{add("eax");add("ebx");add("ecx");add("edx");}};
        return regs.contains(register);
    }

    public GasmCPU() {
        externalMemory = new Memory(1024);
    }

    public GasmCPU(int size) {
        externalMemory = new Memory(size);
    }
}
