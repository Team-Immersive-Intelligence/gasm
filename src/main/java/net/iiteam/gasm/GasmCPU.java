package net.iiteam.gasm;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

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
    private int eip = 0;
    private int flags = 0;
    private boolean running = false;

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

    public static boolean isValidRegister(String register) {
        final List<String> regs = new ArrayList<String>() {{add("eax");add("ebx");add("ecx");add("edx");}};
        return regs.contains(register);
    }
}
