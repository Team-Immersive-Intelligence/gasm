package net.iiteam.gasm.instructions;

import net.iiteam.gasm.GasmCPU;
import net.iiteam.gasm.exceptions.InvalidArgumentException;

public class SubInstruction implements BaseInstruction{
    @Override
    public void execute(GasmCPU cpu, String[] args) {
        String value = args[1].trim();
        String dst = args[0].trim();

        if (!GasmCPU.isValidRegister(dst))
            throw new InvalidArgumentException("Destination is not a register.");

        int dstValue = cpu.getRegisterValue(dst);

        // If source isn't a register just get value
        if (!GasmCPU.isValidRegister(value)) {
            cpu.setRegisterValue(dst, dstValue-Integer.parseInt(value));
        } else {
            cpu.setRegisterValue(dst, dstValue-cpu.getRegisterValue(value));
        }

        int result = cpu.getRegisterValue(dst);
        if (result < 0) {
            cpu.setFlag(GasmCPU.FLAGS.SIGN);
        } else if (result == 0) {
            cpu.setFlag(GasmCPU.FLAGS.ZERO);
        }
    }
}
