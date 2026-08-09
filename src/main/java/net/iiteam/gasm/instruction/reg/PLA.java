package net.iiteam.gasm.instruction.reg;

import net.iiteam.gasm.api.AddressingMode;
import net.iiteam.gasm.devices.CPU;
import net.iiteam.gasm.instruction.BaseInstruction;
import net.iiteam.gasm.instruction.InstructionRegistry;

public final class PLA {
    public static class PLAImpl extends BaseInstruction {
        @Override
        public byte opcode() {
            return 0x68;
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
            cpu.storeAcc(cpu.pop());
        }
    }

    public static final InstructionRegistry Variants = new InstructionRegistry(){{
        register(new PLAImpl());
    }};
}
