package net.iiteam.gasm.instructions;

import net.iiteam.gasm.GasmCPU;
import net.iiteam.gasm.exceptions.InvalidArgumentException;

import java.nio.ByteBuffer;

public abstract class BaseSrcDstInstruction implements BaseInstruction {
    protected String src;
    protected String dst;
    protected int dstAddress;
    protected int dstIO;
    protected int srcAddress;
    protected int srcIO;

    protected void setDestinationValue(GasmCPU cpu, int value) {
        if (dstAddress != -1) {
            cpu.ExternalMemory().putInt(dstAddress, value);
        } else if (dstIO != -1) {
            cpu.getDevice(dstIO).onDataSent(ByteBuffer.allocate(4).putInt(value).array());
        } else {
            cpu.setRegisterValue(dst, value);
        }
    }

    protected int getDestinationValue(GasmCPU cpu) {
        if (dstAddress != -1) {
            return cpu.ExternalMemory().getInt(dstAddress);
        } else if (dstIO != -1) {
            return ByteBuffer.wrap(cpu.getDevice(dstIO).onDataRequested()).getInt();
        } else {
            return cpu.getRegisterValue(dst);
        }
    }

    protected int getSourceValue(GasmCPU cpu) {
        if (srcAddress != -1) {
            return cpu.ExternalMemory().getInt(srcAddress);
        } else if (srcIO != -1) {
            return ByteBuffer.wrap(cpu.getDevice(srcIO).onDataRequested()).getInt();
        } else if (GasmCPU.isValidRegister(src)) {
            return cpu.getRegisterValue(src);
        } else {
            return Integer.parseInt(src);
        }
    }

    @Override
    public void execute(GasmCPU cpu, String[] args) {
        src = args[1].trim();
        dst = args[0].trim();

        dstAddress = InstructionParser.isMemoryValueAccess(dst);
        dstIO = InstructionParser.isIODeviceAccess(dst);
        if (!GasmCPU.isValidRegister(dst) && dstAddress == -1 && dstIO == -1)
            throw new InvalidArgumentException("Destination is not a register, memory address or an IO Device.");

        srcAddress = InstructionParser.isMemoryValueAccess(src);
        srcIO = InstructionParser.isIODeviceAccess(src);
        boolean validNumber = true;
        try {
            Integer.parseInt(src);
        } catch (NumberFormatException e) {
            validNumber = false;
        }
        if (!GasmCPU.isValidRegister(src) && srcAddress == -1 && srcIO == -1 && !validNumber)
            throw new InvalidArgumentException("Source is not a register, raw value, memory address or an IO Device.");

        run(cpu, args);
    }

    protected abstract void run(GasmCPU cpu, String[] args);
}
