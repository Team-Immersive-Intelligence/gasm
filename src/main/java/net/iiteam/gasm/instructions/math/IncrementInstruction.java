package net.iiteam.gasm.instructions.math;

import net.iiteam.gasm.GasmCPU;
import net.iiteam.gasm.exceptions.InvalidArgumentException;
import net.iiteam.gasm.instructions.BaseInstruction;
import net.iiteam.gasm.memory.Register;

/**
 * Increment instruction. Increment dst by one
 * @author Gabriel (gabriel@iiteam.net)
 * @since 1.0.0
 */
public class IncrementInstruction implements BaseInstruction {
    @Override
    public void execute(GasmCPU cpu, String[] args) {
        String dst = args[0].trim();

        if (!GasmCPU.isValidRegister(dst))
            throw new InvalidArgumentException("Destination is not a register.");

        Register reg = cpu.getRegister(dst);

        int result = reg.getInt()+1;

        reg.setInt(result);
        if (result < 0) {
            cpu.setFlag(GasmCPU.FLAGS.SIGN);
        } else if (result == 0) {
            cpu.setFlag(GasmCPU.FLAGS.ZERO);
        }
    }
}
