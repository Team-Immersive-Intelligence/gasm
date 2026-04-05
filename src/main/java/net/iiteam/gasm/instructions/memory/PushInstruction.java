package net.iiteam.gasm.instructions.memory;

import net.iiteam.gasm.GasmCPU;
import net.iiteam.gasm.exceptions.InvalidArgumentException;
import net.iiteam.gasm.instructions.BaseInstruction;
import net.iiteam.gasm.instructions.BaseSrcInstruction;

import java.nio.ByteBuffer;

/**
 * Push instruction. Push src onto top of the stack
 * @author Gabriel (gabriel@iiteam.net)
 * @since 1.0.0
 */
public class PushInstruction extends BaseSrcInstruction {
    @Override
    protected void run(GasmCPU cpu, String[] args) {
        cpu.push(data.array());
    }
}
