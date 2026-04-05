package net.iiteam.gasm.instructions.jumps;

import net.iiteam.gasm.GasmCPU;

/**
 * Jump if not zero instruction. Jump to label if CPU zero flag is not set (last operation did not set zero flag).
 * @author Gabriel (gabriel@iiteam.net)
 * @since 1.0.0
 */
public class JumpNotZeroInstruction extends BaseJumpInstruction {
    @Override
    boolean jumpCondition(GasmCPU cpu) {
        return !cpu.hasFlag(GasmCPU.FLAGS.ZERO);
    }
}
