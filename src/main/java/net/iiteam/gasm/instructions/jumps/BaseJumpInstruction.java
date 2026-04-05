package net.iiteam.gasm.instructions.jumps;

import net.iiteam.gasm.GasmCPU;
import net.iiteam.gasm.exceptions.InvalidArgumentException;
import net.iiteam.gasm.instructions.BaseInstruction;

/**
 * Base jump instruction. Base for all jump instructions based on conditions.
 * @author Gabriel (gabriel@iiteam.net)
 * @since 1.0.0
 */
public abstract class BaseJumpInstruction implements BaseInstruction {
    abstract boolean jumpCondition(GasmCPU cpu);

    @Override
    public void execute(GasmCPU cpu, String[] args) {
        String dst = args[0].trim();

        int targetEip = cpu.getLabel(dst);
        if (targetEip == -1) throw new InvalidArgumentException("Label \""+dst+"\" does not exist");

        if (!jumpCondition(cpu)) return;

        cpu.eip = targetEip;
    }
}
