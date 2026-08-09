package net.iiteam.gasm.instruction;

import net.iiteam.gasm.api.AddressingMode;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class InstructionRegistry {
    private Map<Byte, BaseInstruction> registry = new HashMap<Byte, BaseInstruction>();

    public void register(BaseInstruction instruction) {
        registry.put(instruction.opcode(), instruction);
    }

    public BaseInstruction get(byte opcode) {
        if (registry.containsKey(opcode))
            return registry.get(opcode);
        return null;
    }

    public BaseInstruction get(AddressingMode addressing) {
        for (BaseInstruction instruction : registry.values()) {
            if (instruction.addressing() == addressing) return instruction;
        }
        return null;
    }

    public Collection<BaseInstruction> getContents() {
        return registry.values();
    }
}
