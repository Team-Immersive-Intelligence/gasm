package net.iiteam.gasm.compiler;

import net.iiteam.gasm.instruction.InstructionParser;
import net.iiteam.gasm.logging.Logger;
import net.iiteam.gasm.api.AddressingMode;
import net.iiteam.gasm.instruction.BaseInstruction;
import net.iiteam.gasm.instruction.InstructionRegistry;
import net.iiteam.gasm.logging.LoggingScope;

import java.util.Map;

/**
 * Class used to map assembly instructions to opcodes.
 * @author Gabriel (gabriel@iiteam.net)
 * @since 2.0.0
 * @version 1.0.0
 */
public class InstructionMapper {
    private static LoggingScope SCOPE = new LoggingScope("InstructionMapper");

    public static MappedInstruction map(String[] args, Map<String, Integer> labels) {
        String instruction = args[0];
        Logger.info("Mapping %s", SCOPE, instruction);

        InstructionRegistry registry = InstructionParser.getRegistry(instruction);
        AddressingMode mode = AddressingMode.IMPLIED;
        String value = null;

        if (args.length > 1) {
            value = args[1];
            if (value.startsWith("#")) {
                value = value.substring(2);
                mode = AddressingMode.IMMEDIATE;
            } else if (value.startsWith("$")) {
                value = value.substring(1);
                mode = value.length() == 4 ? AddressingMode.ABSOLUTE : AddressingMode.RELATIVE;
            } else {
                int addr = labels.get(value);
                value = String.format("%04X", (short)addr);
                mode = AddressingMode.ABSOLUTE;
            }
        }

        BaseInstruction inst = registry.get(mode);
        if (inst == null) {
            throw new IllegalStateException("Cannot find instruction "+instruction+" for mode "+ mode);
        }
        return new MappedInstruction(inst, value);
    }
}
