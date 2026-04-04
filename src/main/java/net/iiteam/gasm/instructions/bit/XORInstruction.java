package net.iiteam.gasm.instructions.bit;

import net.iiteam.gasm.GasmCPU;
import net.iiteam.gasm.exceptions.InvalidArgumentException;
import net.iiteam.gasm.instructions.BaseInstruction;

public class XORInstruction implements BaseInstruction {
    @Override
    public void execute(GasmCPU cpu, String[] args) {
        String value = args[1].trim();
        String dst = args[0].trim();

        if (!GasmCPU.isValidRegister(dst))
            throw new InvalidArgumentException("Destination is not a register.");

        int dstValue = cpu.getRegisterValue(dst);

        // If source isn't a register just get value
        int result;
        if (!GasmCPU.isValidRegister(value)) {
            result = dstValue ^ Integer.parseInt(value);
        } else {
            result = dstValue ^ cpu.getRegisterValue(value);
        }

        cpu.setRegisterValue(dst, result);
        if (result < 0) {
            cpu.setFlag(GasmCPU.FLAGS.SIGN);
        } else if (result == 0) {
            cpu.setFlag(GasmCPU.FLAGS.ZERO);
        }
    }
}
