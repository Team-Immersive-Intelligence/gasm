package net.iiteam.gasm.instructions;

import net.iiteam.gasm.GasmCPU;
import net.iiteam.gasm.exceptions.InvalidArgumentException;

import java.nio.ByteBuffer;

/**
 * Base instruction class for instructions that take an input
 * (for example push which takes an argument and pushes it onto the stack)
 * @author Gabriel (gabriel@iiteam.net)
 * @since 1.0.0
 */
public abstract class BaseSrcInstruction implements BaseInstruction {
    protected String src;
    protected int srcAddress;
    protected int srcLength;
    protected int srcIO;
    protected ByteBuffer data;

    @Override
    public void execute(GasmCPU cpu, String[] args) {
        src = args[0].trim();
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
                data.put(cpu.externalMemory().getBytes(srcAddress, srcLength), 0, srcLength);
            }
        } else if (srcIO != -1) {
            data.put(cpu.getDevice(srcIO).onDataRequested(),0,4);
        } else if (GasmCPU.isValidRegister(src)) {
            data.put(cpu.getRegister(src).getBytes());
        } else {
            data.putInt(0, Integer.parseInt(src));
        }

        run(cpu, args);
    }

    protected abstract void run(GasmCPU cpu, String[] args);
}
