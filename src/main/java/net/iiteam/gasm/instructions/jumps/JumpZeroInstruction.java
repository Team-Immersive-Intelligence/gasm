package net.iiteam.gasm.instructions.jumps;

import net.iiteam.gasm.GasmCPU;

/**
 * Jump if sign instruction. Jump to label if CPU zero flag is set (last operation set zero flag).
 * @author Gabriel (gabriel@iiteam.net)
 * @since 1.0.0
 */
public class JumpZeroInstruction extends BaseJumpInstruction {
    @Override
    boolean jumpCondition(GasmCPU cpu) {
        return cpu.hasFlag(GasmCPU.FLAGS.ZERO);
    }
}
