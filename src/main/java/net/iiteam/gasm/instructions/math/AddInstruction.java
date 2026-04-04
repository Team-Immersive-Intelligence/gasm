package net.iiteam.gasm.instructions.math;

import net.iiteam.gasm.GasmCPU;
import net.iiteam.gasm.exceptions.InvalidArgumentException;
import net.iiteam.gasm.instructions.BaseInstruction;

//TODO: Fixup instruction to accept external memory address
public class AddInstruction implements BaseInstruction {
    @Override
    public void execute(GasmCPU cpu, String[] args) {
        String value = args[1].trim();
        String dst = args[0].trim();

        if (!GasmCPU.isValidRegister(dst))
            throw new InvalidArgumentException("Destination is not a register.");

        int dstValue = cpu.getRegisterValue(dst);

        // If source isn't a register just get value
        int val;
        if (!GasmCPU.isValidRegister(value)) {
            val = Integer.parseInt(value);
        } else {
            val = cpu.getRegisterValue(value);
        }

        int result = 0;
        try {
            result = Math.addExact(dstValue, val);
        } catch (ArithmeticException e) {
            cpu.setFlag(GasmCPU.FLAGS.OVERFLOW);
        }

        cpu.setRegisterValue(dst, result);
        if (result < 0) {
            cpu.setFlag(GasmCPU.FLAGS.SIGN);
        } else if (result == 0) {
            cpu.setFlag(GasmCPU.FLAGS.ZERO);
        }
    }
}
