package net.iiteam.gasm.instruction.flow;

import net.iiteam.gasm.api.AddressingMode;
import net.iiteam.gasm.devices.CPU;
import net.iiteam.gasm.instruction.BaseInstruction;
import net.iiteam.gasm.instruction.InstructionRegistry;

public final class JSR {
    public static class JSRAbsolute extends BaseInstruction {

        @Override
        public byte opcode() {
            return (byte)0x20;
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

            // PC currently points at next opcode we will execute
            // so we just push it onto the stack
            short pc = cpu.getPC();
            cpu.push((byte)(pc & 0xFF));
            cpu.push((byte)((pc >> 8) & 0xFF));

            cpu.setPC(address);
        }
    }

    public static InstructionRegistry Variants =  new InstructionRegistry() {{
        register(new JSRAbsolute());
    }};
}
