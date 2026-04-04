package net.iiteam.gasm.instructions.memory;

import net.iiteam.gasm.GasmCPU;
import net.iiteam.gasm.exceptions.InvalidArgumentException;
import net.iiteam.gasm.instructions.BaseInstruction;

public class PushInstruction implements BaseInstruction {
    @Override
    public void execute(GasmCPU cpu, String[] args) {
        String dst = args[0].trim();

        int value;

        if (!GasmCPU.isValidRegister(dst))
            value = Integer.parseInt(dst);
        else
            value = cpu.getRegisterValue(dst);

        cpu.push(value);
    }
}
