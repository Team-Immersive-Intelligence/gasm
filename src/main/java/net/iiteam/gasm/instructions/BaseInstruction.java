package net.iiteam.gasm.instructions;

import net.iiteam.gasm.GasmCPU;

public interface BaseInstruction {
    void execute(GasmCPU cpu, String[] args);
}
