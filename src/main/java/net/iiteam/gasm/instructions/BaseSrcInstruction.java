package net.iiteam.gasm.instructions;

import net.iiteam.gasm.GasmCPU;
import net.iiteam.gasm.exceptions.InvalidArgumentException;

import java.nio.ByteBuffer;

public abstract class BaseSrcInstruction implements BaseInstruction {
    protected String src;
    protected int srcAddress;
    protected int srcIO;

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
        src = args[0].trim();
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
