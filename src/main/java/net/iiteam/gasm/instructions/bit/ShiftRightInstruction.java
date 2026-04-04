package net.iiteam.gasm.instructions.bit;

import net.iiteam.gasm.GasmCPU;
import net.iiteam.gasm.exceptions.InvalidArgumentException;
import net.iiteam.gasm.instructions.BaseInstruction;
import net.iiteam.gasm.instructions.InstructionParser;
import net.iiteam.gasm.instructions.RegisterAccessMatch;

public class ShiftRightInstruction implements BaseInstruction {
    @Override
    public void execute(GasmCPU cpu, String[] args) {
        String count = args[1].trim();
        String dst = args[0].trim();

        if (!GasmCPU.isValidRegister(dst))
            throw new InvalidArgumentException("Destination is not a register.");

        int dstValue = cpu.getRegisterValue(dst);
        int countValue;

        try {
            RegisterAccessMatch registerAccess = InstructionParser.isRegisterValueAccess(count);
            if (registerAccess.match) {
                countValue = cpu.getRegisterValue(registerAccess.registry);
            } else {
                countValue = Integer.parseInt(count);
            }

            int newVal = dstValue >> countValue;
            cpu.setRegisterValue(dst, newVal);
            if (newVal == 0) cpu.setFlag(GasmCPU.FLAGS.ZERO);
        } catch (NumberFormatException e) {
            throw new InvalidArgumentException("Count is not a valid integer");
        }
    }
}
