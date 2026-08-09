package net.iiteam.gasm.instruction.reg;

import net.iiteam.gasm.Bus;
import net.iiteam.gasm.api.AddressingMode;
import net.iiteam.gasm.devices.CPU;
import net.iiteam.gasm.instruction.BaseInstruction;
import net.iiteam.gasm.instruction.InstructionRegistry;
import net.iiteam.gasm.util.BitUtil;

public final class LDY {
    public static class LDYImmediate extends BaseInstruction {

        @Override
        public byte opcode() {
            return (byte)0xa0;
        }

        @Override
        public AddressingMode addressing() {
            return AddressingMode.IMMEDIATE;
        }

        @Override
        public int argCount() {
            return 1;
        }

        @Override
        public void execute(CPU cpu, byte[] args) {
            cpu.storeY(args[0]);
        }
    }

    public static class LDYAbsolute extends BaseInstruction {
        @Override
        public byte opcode() {
            return (byte)0xac;
        }

        @Override
        public AddressingMode addressing() {
            return AddressingMode.ABSOLUTE;
        }

        @Override
        public int argCount() {
            return 2;
        }

        @Override
        public void execute(CPU cpu, byte[] args) {
            short address = BitUtil.assembleAddress(args);
            if ((address ^ 0xFFFF) == 0x0000) return;
            cpu.storeY(Bus.getFromBus(address));
        }
    }

    public static final InstructionRegistry Variants = new InstructionRegistry() {{
        register(new LDYImmediate());
        register(new LDYAbsolute());
    }};

}
