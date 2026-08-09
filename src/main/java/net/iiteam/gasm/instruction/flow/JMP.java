package net.iiteam.gasm.instruction.flow;

import net.iiteam.gasm.api.AddressingMode;
import net.iiteam.gasm.devices.CPU;
import net.iiteam.gasm.instruction.BaseInstruction;
import net.iiteam.gasm.instruction.InstructionRegistry;

public final class JMP {
    public static class JMPAbsolute extends BaseInstruction {
        @Override
        public byte opcode() {
            return (byte)0x4c;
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
            short address = args[1];
            address <<= 8;
            address |= args[0];

            cpu.setPC(address);
        }
    }

    public static InstructionRegistry Variants = new InstructionRegistry(){{
        register(new JMPAbsolute());
    }};
}
