package net.iiteam.gasm.instructions.memory;

import net.iiteam.gasm.GasmCPU;
import net.iiteam.gasm.instructions.BaseDstInstruction;

public class PopInstruction extends BaseDstInstruction {
    @Override
    protected void run(GasmCPU cpu, String[] args) {
        setDestinationValue(cpu, cpu.pop());
    }
}
