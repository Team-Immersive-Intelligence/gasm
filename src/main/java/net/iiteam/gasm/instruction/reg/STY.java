package net.iiteam.gasm.instruction.reg;

import net.iiteam.gasm.Bus;
import net.iiteam.gasm.api.AddressingMode;
import net.iiteam.gasm.devices.CPU;
import net.iiteam.gasm.instruction.BaseInstruction;
import net.iiteam.gasm.instruction.InstructionRegistry;

public final class STY {
    public static class STYAbsolute extends BaseInstruction {

        @Override
        public byte opcode() {
            return (byte)0x8c;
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
            byte val = cpu.getY();

            short address = args[1];
            address <<= 8;
            address |= args[0];

            Bus.putOntoBus(address, val);
        }
    }

    public static final InstructionRegistry Variants = new InstructionRegistry() {{
        register(new STYAbsolute());
    }};

}
