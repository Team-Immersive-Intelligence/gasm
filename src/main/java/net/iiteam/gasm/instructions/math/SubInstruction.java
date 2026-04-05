package net.iiteam.gasm.instructions.math;

import net.iiteam.gasm.GasmCPU;
import net.iiteam.gasm.exceptions.InvalidArgumentException;
import net.iiteam.gasm.instructions.BaseInstruction;
import net.iiteam.gasm.instructions.BaseSrcDstInstruction;
import net.iiteam.gasm.memory.Register;

/**
 * Subtract instruction. Subtract src from dst.
 * @author Gabriel (gabriel@iiteam.net)
 * @since 1.0.0
 */
public class SubInstruction extends BaseSrcDstInstruction {
    @Override
    public void run(GasmCPU cpu, String[] args) {
        if (!GasmCPU.isValidRegister(dst))
            throw new InvalidArgumentException("Destination is not a register.");

        int value;
        if (!GasmCPU.isValidRegister(src))
        {
            try {
                value = Integer.parseInt(src);
            } catch (NumberFormatException e) {
                throw new InvalidArgumentException("Source is not a register or raw value.");
            }
        } else {
            Register srcReg = cpu.getRegister(src);
            value = srcReg.getInt();
        }

        Register dstReg = cpu.getRegister(dst);

        // If source isn't a register just get value
        int result = dstReg.getInt() - value;

        dstReg.setInt(result);
        if (result < 0) {
            cpu.setFlag(GasmCPU.FLAGS.SIGN);
        } else if (result == 0) {
            cpu.setFlag(GasmCPU.FLAGS.ZERO);
        }
    }
}
