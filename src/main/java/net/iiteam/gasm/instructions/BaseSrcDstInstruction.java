package net.iiteam.gasm.instructions;

import net.iiteam.gasm.GasmCPU;
import net.iiteam.gasm.exceptions.InvalidArgumentException;

import java.nio.ByteBuffer;

/**
 * Base instruction class for instructions that take both input and output
 * (for example move which takes a source and destination)
 * @author Gabriel (gabriel@iiteam.net)
 * @since 1.0.0
 */
public abstract class BaseSrcDstInstruction implements BaseInstruction {
    protected String src;
    protected String dst;
    protected int dstAddress;
    protected int dstIO;
    protected int srcAddress;
    protected int srcLength;
    protected int srcIO;
    protected ByteBuffer data;

    @Override
    public void execute(GasmCPU cpu, String[] args) {
        src = args[1].trim();
        dst = args[0].trim();

        MemoryAccessMatch dstMatch = InstructionParser.isMemoryValueAccess(dst);
        dstAddress = dstMatch.match ? dstMatch.address : -1;
        dstIO = InstructionParser.isIODeviceAccess(dst);
        if (!GasmCPU.isValidRegister(dst) && dstAddress == -1 && dstIO == -1)
            throw new InvalidArgumentException("Destination is not a register, memory address or an IO Device.");

        MemoryAccessMatch srcMatch = InstructionParser.isMemoryValueAccess(src);
        srcAddress = srcMatch.match ? srcMatch.address : -1;
        srcLength = srcMatch.match ? srcMatch.length : 0;
        srcIO = InstructionParser.isIODeviceAccess(src);
        boolean validNumber = true;
        try {
            Integer.parseInt(src);
        } catch (NumberFormatException e) {
            validNumber = false;
        }
        if (!GasmCPU.isValidRegister(src) && srcAddress == -1 && srcIO == -1 && !validNumber)
            throw new InvalidArgumentException("Source is not a register, raw value, memory address or an IO Device.");

        // Parse input.
        data = ByteBuffer.allocate(4);
        if (srcAddress != -1) {
            if (srcLength == 0) {
                data.put(0, cpu.externalMemory().getByte(srcAddress));
            } else {
                // Create new resized buffer
                data = ByteBuffer.allocate(srcLength);
                data.put(cpu.externalMemory().getBytes(srcAddress, srcLength), 0, srcLength);
            }
        } else if (srcIO != -1) {
            byte[] req = cpu.getDevice(srcIO).onDataRequested();
            data = ByteBuffer.allocate(req.length);
            data.put(req,0,req.length);
        } else if (GasmCPU.isValidRegister(src)) {
            data.put(cpu.getRegister(src).getBytes());
        } else {
            data.putInt(0, Integer.parseInt(src));
        }

        run(cpu, args);
    }

    protected abstract void run(GasmCPU cpu, String[] args);
}
