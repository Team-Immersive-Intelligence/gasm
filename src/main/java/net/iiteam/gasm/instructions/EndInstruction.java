package net.iiteam.gasm.instructions;

import net.iiteam.gasm.GasmCPU;
import net.iiteam.gasm.exceptions.InvalidArgumentException;

/**
 * End instruction. Used to mark end of the program.
 * @author Gabriel (gabriel@iiteam.net)
 * @since 1.0.0
 */
public class EndInstruction implements BaseInstruction{
    @Override
    public void execute(GasmCPU cpu, String[] args) {
        cpu.eip = -2;
    }
}
