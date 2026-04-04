package net.iiteam.gasm.instructions;

import net.iiteam.gasm.GasmCPU;
import net.iiteam.gasm.exceptions.InvalidArgumentException;

public class MoveInstruction implements BaseInstruction{
    @Override
    public void execute(GasmCPU cpu, String[] args) {
        String src = args[1].trim();
        String dst = args[0].trim();

        int dstAddress = InstructionParser.isMemoryValueAccess(dst);
        if (!GasmCPU.isValidRegister(dst) && dstAddress == -1)
            throw new InvalidArgumentException("Destination is not a register or memory address.");

        int srcAddress = InstructionParser.isMemoryValueAccess(src);

        int value;

        if (srcAddress != -1) {
            value = cpu.ExternalMemory().getInt(srcAddress);
        } else if (GasmCPU.isValidRegister(src)) {
            value = cpu.getRegisterValue(src);
        } else {
            value = Integer.parseInt(src);
        }

        if (dstAddress != -1) {
            cpu.ExternalMemory().putInt(dstAddress, value);
        } else {
            cpu.setRegisterValue(dst, value);
        }
    }
}
