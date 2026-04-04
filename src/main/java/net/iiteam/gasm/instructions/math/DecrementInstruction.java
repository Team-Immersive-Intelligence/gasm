package net.iiteam.gasm.instructions.math;

import net.iiteam.gasm.GasmCPU;
import net.iiteam.gasm.exceptions.InvalidArgumentException;
import net.iiteam.gasm.instructions.BaseInstruction;

public class DecrementInstruction implements BaseInstruction {
    @Override
    public void execute(GasmCPU cpu, String[] args) {
        String dst = args[0].trim();

        if (!GasmCPU.isValidRegister(dst))
            throw new InvalidArgumentException("Destination is not a register.");

        int result = cpu.getRegisterValue(dst)-1;

        cpu.setRegisterValue(dst, result);
        if (result < 0) {
            cpu.setFlag(GasmCPU.FLAGS.SIGN);
        } else if (result == 0) {
            cpu.setFlag(GasmCPU.FLAGS.ZERO);
        }
    }
}
