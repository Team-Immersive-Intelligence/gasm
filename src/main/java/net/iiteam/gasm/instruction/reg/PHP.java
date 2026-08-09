package net.iiteam.gasm.instruction.reg;

import net.iiteam.gasm.api.AddressingMode;
import net.iiteam.gasm.devices.CPU;
import net.iiteam.gasm.instruction.BaseInstruction;
import net.iiteam.gasm.instruction.InstructionRegistry;

public final class PHP {
    public static class PHPImpl extends BaseInstruction {
        @Override
        public byte opcode() {
            return 0x08;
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
            cpu.push(cpu.getSReg());
        }
    }

    public static final InstructionRegistry Variants = new InstructionRegistry(){{
        register(new PHPImpl());
    }};
}
