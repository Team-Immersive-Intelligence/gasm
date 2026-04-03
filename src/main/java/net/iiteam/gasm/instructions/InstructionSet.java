package net.iiteam.gasm.instructions;

import net.iiteam.gasm.exceptions.InvalidOpcodeException;

import java.util.HashMap;

public class InstructionSet {
    private HashMap<String, BaseInstruction> instructions = new HashMap<String, BaseInstruction>(){{
        put("mov", new MoveInstruction());
        put("add", new AddInstruction());
        put("sub", new SubInstruction());
    }};

    public BaseInstruction getInstruction(String opcode) throws InvalidOpcodeException {
        if (!instructions.containsKey(opcode)) throw new InvalidOpcodeException(opcode);
        return instructions.get(opcode);
    }
}
