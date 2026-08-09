package net.iiteam.gasm.compiler;

import net.iiteam.gasm.api.AddressingMode;
import net.iiteam.gasm.instruction.BaseInstruction;
import net.iiteam.gasm.logging.Logger;

import java.util.ArrayList;
import java.util.List;

/**
 * Class used by the compiler after getting a mapped instruction.
 * @author Gabriel (gabriel@iiteam.net)
 * @since 2.0.0
 * @version 1.0.0
 */
public class MappedInstruction {
    public final BaseInstruction Instruction;
    public final String Value;

    public MappedInstruction(BaseInstruction instruction, String value) {
        this.Instruction = instruction;
        this.Value = value;
        Logger.info("opcode %02X value %s", instruction.opcode(), value);
    }

    public byte[] ToBytes() {
        List<Byte> bytes = new ArrayList<Byte>();

        bytes.add(Instruction.opcode());
        switch (Instruction.addressing()) {
            case ABSOLUTE:
            {
                short address = (short)Integer.parseInt(Value, 16);
                bytes.add((byte)address);
                bytes.add((byte)(address >> 8));
                break;
            }
            case RELATIVE:
            {
                short address = Short.parseShort(Value, 16);
                bytes.add((byte)address);
                break;
            }
            case IMMEDIATE:
            {
                bytes.add((byte)Short.parseShort(Value, 16));
                break;
            }
            /* Ignore anything we don't implement */
            default:
                break;
        }

        byte[] ret = new byte[bytes.size()];
        for (int i = 0; i < bytes.size(); i++) ret[i] = bytes.get(i);
        return ret;
    }
}
