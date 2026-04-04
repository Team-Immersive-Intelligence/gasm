package net.iiteam.gasm.instructions;

import net.iiteam.gasm.GasmCPU;
import net.iiteam.gasm.exceptions.InvalidArgumentException;

public class EndInstruction implements BaseInstruction{
    @Override
    public void execute(GasmCPU cpu, String[] args) {
        cpu.eip = -2;
    }
}
