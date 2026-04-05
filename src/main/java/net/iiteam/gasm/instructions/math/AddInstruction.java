package net.iiteam.gasm.instructions.math;

import net.iiteam.gasm.GasmCPU;
import net.iiteam.gasm.exceptions.InvalidArgumentException;
import net.iiteam.gasm.instructions.BaseSrcDstInstruction;
import net.iiteam.gasm.memory.Register;

/**
 * Addition instruction. Add src to dst.
 * @author Gabriel (gabriel@iiteam.net)
 * @since 1.0.0
 */
public class AddInstruction extends BaseSrcDstInstruction {
    @Override
    protected void run(GasmCPU cpu, String[] args) {
        if (!GasmCPU.isValidRegister(dst))
            throw new InvalidArgumentException("Destination is not a register.");

        int value;
        if (!GasmCPU.isValidRegister(src) && srcAddress == -1)
        {
            try {
                value = Integer.parseInt(src);
            } catch (NumberFormatException e) {
                throw new InvalidArgumentException("Source is not a register, raw value or memory address.");
            }
        } else if (srcAddress != -1) {
            value = cpu.externalMemory().getInt(srcAddress);
        } else {
            Register srcReg = cpu.getRegister(src);
            value = srcReg.getInt();
        }

        Register dstReg = cpu.getRegister(dst);

        // If source isn't a register just get value
        int result;
        try {
            result = Math.addExact(dstReg.getInt(), value);
        } catch (ArithmeticException e) {
            result = 0;
            cpu.setFlag(GasmCPU.FLAGS.OVERFLOW);
        }

        dstReg.setInt(result);
        if (result < 0) {
            cpu.setFlag(GasmCPU.FLAGS.SIGN);
        } else if (result == 0) {
            cpu.setFlag(GasmCPU.FLAGS.ZERO);
        }
    }
}
