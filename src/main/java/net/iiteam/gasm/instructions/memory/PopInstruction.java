package net.iiteam.gasm.instructions.memory;

import net.iiteam.gasm.GasmCPU;
import net.iiteam.gasm.exceptions.InvalidArgumentException;
import net.iiteam.gasm.instructions.BaseInstruction;

public class PopInstruction implements BaseInstruction {
    @Override
    public void execute(GasmCPU cpu, String[] args) {
        String dst = args[0].trim();

        if (!GasmCPU.isValidRegister(dst))
            throw new InvalidArgumentException("Destination has to be a register");

        cpu.setRegisterValue(dst, cpu.pop());
    }
}
