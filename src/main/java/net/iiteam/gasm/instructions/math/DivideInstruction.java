package net.iiteam.gasm.instructions.math;

import net.iiteam.gasm.GasmCPU;
import net.iiteam.gasm.exceptions.InvalidArgumentException;
import net.iiteam.gasm.instructions.BaseInstruction;

public class DivideInstruction implements BaseInstruction {
    @Override
    public void execute(GasmCPU cpu, String[] args) {
        String value = args[1].trim();
        String dst = args[0].trim();

        if (!GasmCPU.isValidRegister(dst))
            throw new InvalidArgumentException("Destination is not a register.");

        int dstValue = cpu.getRegisterValue(dst);

        // If source isn't a register just get value
        int divider;
        if (!GasmCPU.isValidRegister(value)) {
            divider = Integer.parseInt(value);
        } else {
            divider = cpu.getRegisterValue(value);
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