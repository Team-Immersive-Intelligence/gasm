package net.iiteam.gasm.instructions.functions;

import net.iiteam.gasm.ByteUtil;
import net.iiteam.gasm.GasmCPU;
import net.iiteam.gasm.exceptions.InvalidArgumentException;
import net.iiteam.gasm.instructions.BaseInstruction;

import java.nio.ByteBuffer;

/**
 * Call instruction. Pushes instruction pointer onto the stack and jumps into the function.
 * @author Gabriel (gabriel@iiteam.net)
 * @since 1.0.0
 */
public class CallInstruction implements BaseInstruction {
    @Override
    public void execute(GasmCPU cpu, String[] args) {
        String fn = args[0].trim();

        int fnEip = cpu.getFunction(fn);
        if (fnEip < 0) throw new InvalidArgumentException("Function \""+fn+"\" is not defined");

        cpu.push(ByteUtil.intToByteArray(cpu.eip));
        cpu.eip = fnEip;
    }
}
