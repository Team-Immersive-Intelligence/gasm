package net.iiteam.gasm.instructions.jumps;

import net.iiteam.gasm.GasmCPU;

public class JumpNotSignInstruction extends BaseJumpInstruction {
    @Override
    boolean jumpCondition(GasmCPU cpu) {
        return !cpu.hasFlag(GasmCPU.FLAGS.SIGN);
    }
}
