package net.iiteam.gasm.instructions;

import net.iiteam.gasm.exceptions.InvalidOpcodeException;
import net.iiteam.gasm.instructions.bit.*;
import net.iiteam.gasm.instructions.functions.CallInstruction;
import net.iiteam.gasm.instructions.functions.RetInstruction;
import net.iiteam.gasm.instructions.jumps.JumpNotSignInstruction;
import net.iiteam.gasm.instructions.jumps.JumpNotZeroInstruction;
import net.iiteam.gasm.instructions.jumps.JumpSignInstruction;
import net.iiteam.gasm.instructions.jumps.JumpZeroInstruction;
import net.iiteam.gasm.instructions.math.*;
import net.iiteam.gasm.instructions.memory.MoveInstruction;
import net.iiteam.gasm.instructions.memory.PopInstruction;
import net.iiteam.gasm.instructions.memory.PushInstruction;

import java.util.HashMap;

/**
 * Class containing all GASM instructions. Used for lookup
 * @author Gabriel (gabriel@iiteam.net)
 * @since 1.0.0
 */
public class InstructionSet {
    private HashMap<String, BaseInstruction> instructions = new HashMap<String, BaseInstruction>(){{
        /* Arithmetic Instructions */
        put("add", new AddInstruction());
        put("sub", new SubInstruction());
        put("cmp", new CompareInstruction());
        put("inc", new IncrementInstruction());
        put("dec", new DecrementInstruction());
        put("div", new DivideInstruction());
        put("mul", new MultiplyInstruction());
        /* Jump Instructions */
        put("jnz", new JumpNotZeroInstruction());
        put("jz", new JumpZeroInstruction());
        put("jns", new JumpNotSignInstruction());
        put("js", new JumpSignInstruction());
        /* Memory Instructions */
        put("mov", new MoveInstruction());
        put("push", new PushInstruction());
        put("pop", new PopInstruction());
        /* Function Instructions */
        put("call", new CallInstruction());
        put("ret", new RetInstruction());
        put("end", new EndInstruction());
        /* Bit Instructions */
        put("xor", new XORInstruction());
        put("or", new ORInstruction());
        put("shl", new ShiftLeftInstruction());
        put("shr", new ShiftRightInstruction());
        put("and", new ANDInstruction());
    }};

    public BaseInstruction getInstruction(String opcode) throws InvalidOpcodeException {
        if (!instructions.containsKey(opcode)) throw new InvalidOpcodeException(opcode);
        return instructions.get(opcode);
    }
}
