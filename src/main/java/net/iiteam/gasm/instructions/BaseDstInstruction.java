package net.iiteam.gasm.instructions;

import net.iiteam.gasm.GasmCPU;
import net.iiteam.gasm.exceptions.InvalidArgumentException;

import java.nio.ByteBuffer;

/**
 * Base instruction class for instructions that take an output
 * (for example pop which pops a value from the stack and puts it into destination)
 * @author Gabriel (gabriel@iiteam.net)
 * @since 1.0.0
 */
public abstract class BaseDstInstruction implements BaseInstruction {
    protected String dst;
    protected int dstAddress;
    protected int dstIO;

    @Override
    public void execute(GasmCPU cpu, String[] args) {
        dst = args[0].trim();
        MemoryAccessMatch match = InstructionParser.isMemoryValueAccess(dst);
        dstAddress = match.match ? match.address : -1;
        dstIO = InstructionParser.isIODeviceAccess(dst);

        if (!GasmCPU.isValidRegister(dst) && dstAddress == -1 && dstIO == -1)
            throw new InvalidArgumentException("Source is not a register, memory address or an IO Device.");

        run(cpu, args);
    }

    protected abstract void run(GasmCPU cpu, String[] args);
}
