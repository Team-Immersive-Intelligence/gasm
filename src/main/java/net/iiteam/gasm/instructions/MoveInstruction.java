package net.iiteam.gasm.instructions;

import net.iiteam.gasm.GasmCPU;
import net.iiteam.gasm.exceptions.InvalidArgumentException;

public class MoveInstruction implements BaseInstruction{
    @Override
    public void execute(GasmCPU cpu, String[] args) {
        String src = args[1].trim();
        String dst = args[0].trim();

        if (!GasmCPU.isValidRegister(dst))
            throw new InvalidArgumentException("Destination is not a register.");

        // If source isn't a register just get value
        if (!GasmCPU.isValidRegister(src)) {
            cpu.setRegisterValue(dst, Integer.parseInt(src));
        } else {
            cpu.setRegisterValue(dst, cpu.getRegisterValue(src));
        }
    }
}
