package net.iiteam.gasm.instruction.flow;

import net.iiteam.gasm.api.AddressingMode;
import net.iiteam.gasm.devices.CPU;
import net.iiteam.gasm.instruction.BaseInstruction;
import net.iiteam.gasm.instruction.InstructionRegistry;

public final class RTS {
    public static class RTSImplied extends BaseInstruction {

        @Override
        public byte opcode() {
            return (byte)0x60;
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
            short address = cpu.pop();
            address <<= 8;
            address |= cpu.pop();

            cpu.setPC(address);
        }
    }

    public static InstructionRegistry Variants =  new InstructionRegistry() {{
        register(new RTSImplied());
    }};
}
