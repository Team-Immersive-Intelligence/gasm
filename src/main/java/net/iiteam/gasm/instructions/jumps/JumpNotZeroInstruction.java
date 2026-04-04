package net.iiteam.gasm.instructions.jumps;

import net.iiteam.gasm.GasmCPU;

public class JumpNotZeroInstruction extends BaseJumpInstruction {
    @Override
    boolean jumpCondition(GasmCPU cpu) {
        return !cpu.hasFlag(GasmCPU.FLAGS.ZERO);
    }
}
