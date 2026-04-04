package net.iiteam.gasm.instructions.math;

import net.iiteam.gasm.GasmCPU;
import net.iiteam.gasm.instructions.BaseSrcDstInstruction;

public class AddInstruction extends BaseSrcDstInstruction {
    @Override
    protected void run(GasmCPU cpu, String[] args) {
        int value = getSourceValue(cpu);

        int result;
        try {
            if (dstAddress != -1) {
                result = Math.addExact(cpu.ExternalMemory().getInt(dstAddress), value);
            } else {
                result = Math.addExact(cpu.getRegisterValue(dst), value);
            }
        } catch (ArithmeticException e) {
            cpu.setFlag(GasmCPU.FLAGS.OVERFLOW);
            result = 0;
        }

        if (dstAddress != -1) {
            cpu.ExternalMemory().putInt(dstAddress, result);
        } else {
            cpu.setRegisterValue(dst, result);
        }

        if (result == 0) {
            cpu.setFlag(GasmCPU.FLAGS.ZERO);
        } else if (result < 0) {
            cpu.setFlag(GasmCPU.FLAGS.SIGN);
        }
    }
}
