package net.iiteam.gasm.instructions;

import net.iiteam.gasm.GasmCPU;

import java.nio.ByteBuffer;

/**
 * Base instruction interface. Base of all instructions.
 * @author Gabriel (gabriel@iiteam.net)
 * @since 1.0.0
 */
public interface BaseInstruction {
    void execute(GasmCPU cpu, String[] args);
}
