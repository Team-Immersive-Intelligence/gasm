package net.iiteam.gasm.instruction.misc;

import net.iiteam.gasm.api.AddressingMode;
import net.iiteam.gasm.devices.CPU;
import net.iiteam.gasm.instruction.BaseInstruction;
import net.iiteam.gasm.instruction.InstructionRegistry;

public final class NOP {
    public static class NOPImplied extends BaseInstruction {
        @Override
        public byte opcode() {
            return (byte)0xea;
        }

        @Override
        public AddressingMode addressing() {
            return AddressingMode.IMPLIED;
        }

        @Override
        public int argCount() {
            return 0;
        }

        @Override
        public void execute(CPU cpu, byte[] args) {
            // We literally do nothing so we waste the CPU's cycle
        }
    }

    public static final InstructionRegistry Variants = new InstructionRegistry(){{
        register(new NOPImplied());
    }};
}
