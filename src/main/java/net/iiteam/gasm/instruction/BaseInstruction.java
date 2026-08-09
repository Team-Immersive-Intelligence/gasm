package net.iiteam.gasm.instruction;

import net.iiteam.gasm.api.AddressingMode;
import net.iiteam.gasm.devices.CPU;

/**
 * Base class for any instruction that the CPU will run
 */
public abstract class BaseInstruction
{
    public abstract byte opcode();

    public abstract AddressingMode addressing();

    public abstract int argCount();

    public abstract void execute(CPU cpu, byte[] args);
}
