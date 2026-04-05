package net.iiteam.gasm.instructions.math;

import net.iiteam.gasm.GasmCPU;
import net.iiteam.gasm.exceptions.InvalidArgumentException;
import net.iiteam.gasm.instructions.BaseSrcDstInstruction;

/**
 * Comparison instruction. Compare dst with src by subtracting src from dst.
 * @author Gabriel (gabriel@iiteam.net)
 * @since 1.0.0
 */
public class CompareInstruction extends BaseSrcDstInstruction {
    @Override
    protected void run(GasmCPU cpu, String[] args) {
        if (!GasmCPU.isValidRegister(dst))
            throw new InvalidArgumentException("Destination is not a register.");

        int dstValue = cpu.getRegister(dst).getInt();

        int result = dstValue - data.getInt(0);

        if (result < 0) {
            cpu.setFlag(GasmCPU.FLAGS.SIGN);
        } else if (result == 0) {
            cpu.setFlag(GasmCPU.FLAGS.ZERO);
        }
    }
}
