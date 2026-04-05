package net.iiteam.gasm.instructions.functions;

import net.iiteam.gasm.ByteUtil;
import net.iiteam.gasm.GasmCPU;
import net.iiteam.gasm.exceptions.InvalidArgumentException;
import net.iiteam.gasm.instructions.BaseInstruction;

import java.nio.ByteBuffer;

/**
 * Return instruction. Pops instruction pointer from the stack and jumps into the pointer.
 * @author Gabriel (gabriel@iiteam.net)
 * @since 1.0.0
 */
public class RetInstruction implements BaseInstruction {
    @Override
    public void execute(GasmCPU cpu, String[] args) {
        cpu.eip = ByteUtil.byteArrayToInt(cpu.pop());
    }
}
