package net.iiteam.gasm.instructions.functions;

import net.iiteam.gasm.GasmCPU;
import net.iiteam.gasm.exceptions.InvalidArgumentException;
import net.iiteam.gasm.instructions.BaseInstruction;

public class CallInstruction implements BaseInstruction {
    @Override
    public void execute(GasmCPU cpu, String[] args) {
        String fn = args[0].trim();

        int fnEip = cpu.getFunction(fn);
        if (fnEip < 0) throw new InvalidArgumentException("Function \""+fn+"\" is not defined");

        cpu.push(cpu.eip);
        cpu.eip = fnEip;
    }
}
