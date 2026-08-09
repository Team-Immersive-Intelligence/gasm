package net.iiteam.gasm.instruction.flow;

import net.iiteam.gasm.api.AddressingMode;
import net.iiteam.gasm.devices.CPU;
import net.iiteam.gasm.instruction.BaseInstruction;
import net.iiteam.gasm.instruction.InstructionRegistry;
import net.iiteam.gasm.util.BitUtil;

public final class RTI {
    public static class RTIImplied extends BaseInstruction {

        @Override
        public byte opcode() {
            return (byte)0x40;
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
            byte status = cpu.pop();
            byte[] pc = new byte[2];
            pc[0] = cpu.pop();
            pc[1] = cpu.pop();
            short address = BitUtil.assembleAddress(pc);

            cpu.storeSReg(status);
            cpu.setPC(address);
        }
    }

    public static InstructionRegistry Variants =  new InstructionRegistry() {{
        register(new RTIImplied());
    }};
}
