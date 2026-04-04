package net.iiteam.gasm.instructions;

import net.iiteam.gasm.GasmCPU;
import net.iiteam.gasm.exceptions.InvalidArgumentException;

import java.nio.ByteBuffer;

public abstract class BaseDstInstruction implements BaseInstruction {
    protected String dst;
    protected int dstAddress;
    protected int dstIO;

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

    @Override
    public void execute(GasmCPU cpu, String[] args) {
        dst = args[0].trim();
        dstAddress = InstructionParser.isMemoryValueAccess(dst);
        dstIO = InstructionParser.isIODeviceAccess(dst);

        if (!GasmCPU.isValidRegister(dst) && dstAddress == -1 && dstIO == -1)
            throw new InvalidArgumentException("Source is not a register, memory address or an IO Device.");

        run(cpu, args);
    }

    protected abstract void run(GasmCPU cpu, String[] args);
}
