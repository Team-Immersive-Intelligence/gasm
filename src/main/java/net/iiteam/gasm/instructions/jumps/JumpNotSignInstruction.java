package net.iiteam.gasm.instructions.jumps;

import net.iiteam.gasm.GasmCPU;

/**
 * Jump if not sign instruction. Jump to label if CPU sign flag is not set (last operation did not set sign flag).
 * @author Gabriel (gabriel@iiteam.net)
 * @since 1.0.0
 */
public class JumpNotSignInstruction extends BaseJumpInstruction {
    @Override
    boolean jumpCondition(GasmCPU cpu) {
        return !cpu.hasFlag(GasmCPU.FLAGS.SIGN);
    }
}
