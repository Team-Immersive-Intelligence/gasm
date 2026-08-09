package net.iiteam.gasm.instruction.reg;

import net.iiteam.gasm.api.AddressingMode;
import net.iiteam.gasm.devices.CPU;
import net.iiteam.gasm.instruction.BaseInstruction;
import net.iiteam.gasm.instruction.InstructionRegistry;

public final class PHA {
    public static class PHAImpl extends BaseInstruction {
        @Override
        public byte opcode() {
            return 0x48;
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
            cpu.push(cpu.getAcc());
        }
    }

    public static final InstructionRegistry Variants = new InstructionRegistry(){{
        register(new PHAImpl());
    }};
}
