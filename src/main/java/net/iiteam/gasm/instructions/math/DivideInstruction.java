package net.iiteam.gasm.instructions.math;

import net.iiteam.gasm.GasmCPU;
import net.iiteam.gasm.exceptions.InvalidArgumentException;
import net.iiteam.gasm.instructions.BaseSrcDstInstruction;

public class DivideInstruction extends BaseSrcDstInstruction {
    @Override
    protected void run(GasmCPU cpu, String[] args) {
        if (!GasmCPU.isValidRegister(dst))
            throw new InvalidArgumentException("Destination is not a register.");

        int dstValue = cpu.getRegisterValue(dst);

        // If source isn't a register just get value
        int divider;
        if (!GasmCPU.isValidRegister(src)) {
            divider = Integer.parseInt(src);
        } else {
            divider = cpu.getRegisterValue(src);
        }

        if (divider == 0) {
            cpu.setFlag(GasmCPU.FLAGS.ZERO);
            return;
        }

        int result = dstValue / divider;

        cpu.setRegisterValue(dst, result);
        if (result < 0) {
            cpu.setFlag(GasmCPU.FLAGS.SIGN);
        } else if (result == 0) {
            cpu.setFlag(GasmCPU.FLAGS.ZERO);
        }
    }
}