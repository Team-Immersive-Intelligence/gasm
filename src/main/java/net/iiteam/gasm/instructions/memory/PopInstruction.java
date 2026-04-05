package net.iiteam.gasm.instructions.memory;

import net.iiteam.gasm.GasmCPU;
import net.iiteam.gasm.exceptions.InvalidArgumentException;
import net.iiteam.gasm.instructions.BaseDstInstruction;

/**
 * Pop instruction. Pop top of the stack into destination
 * @author Gabriel (gabriel@iiteam.net)
 * @since 1.0.0
 */
public class PopInstruction extends BaseDstInstruction {
    @Override
    protected void run(GasmCPU cpu, String[] args) {
        if (!GasmCPU.isValidRegister(dst)) throw new InvalidArgumentException("Destination HAS to be a register.");

        cpu.getRegister(dst).setBytes(cpu.pop());
    }
}
