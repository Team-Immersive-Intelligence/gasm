package net.iiteam.gasm.instructions.memory;

import net.iiteam.gasm.GasmCPU;
import net.iiteam.gasm.exceptions.InvalidArgumentException;
import net.iiteam.gasm.instructions.BaseInstruction;
import net.iiteam.gasm.instructions.BaseSrcDstInstruction;
import net.iiteam.gasm.instructions.InstructionParser;

import java.nio.ByteBuffer;

public class MoveInstruction extends BaseSrcDstInstruction {
    @Override
    protected void run(GasmCPU cpu, String[] args) {
        setDestinationValue(cpu, getSourceValue(cpu));
    }
}
