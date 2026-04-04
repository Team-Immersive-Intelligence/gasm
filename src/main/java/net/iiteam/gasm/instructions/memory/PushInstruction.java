package net.iiteam.gasm.instructions.memory;

import net.iiteam.gasm.GasmCPU;
import net.iiteam.gasm.exceptions.InvalidArgumentException;
import net.iiteam.gasm.instructions.BaseInstruction;
import net.iiteam.gasm.instructions.BaseSrcInstruction;

public class PushInstruction extends BaseSrcInstruction {
    @Override
    protected void run(GasmCPU cpu, String[] args) {
        cpu.push(getSourceValue(cpu));
    }
}
