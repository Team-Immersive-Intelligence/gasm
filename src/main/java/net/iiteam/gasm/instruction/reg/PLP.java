package net.iiteam.gasm.instruction.reg;

import net.iiteam.gasm.api.AddressingMode;
import net.iiteam.gasm.devices.CPU;
import net.iiteam.gasm.instruction.BaseInstruction;
import net.iiteam.gasm.instruction.InstructionRegistry;

public final class PLP {
    public static class PLPImpl extends BaseInstruction {
        @Override
        public byte opcode() {
            return 0x28;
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
            cpu.storeSReg(cpu.pop());
        }
    }

    public static final InstructionRegistry Variants = new InstructionRegistry(){{
        register(new PLPImpl());
    }};
}
