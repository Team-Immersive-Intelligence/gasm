package net.iiteam.gasm.instruction;

import net.iiteam.gasm.instruction.flow.JMP;
import net.iiteam.gasm.instruction.flow.JSR;
import net.iiteam.gasm.instruction.flow.RTI;
import net.iiteam.gasm.instruction.flow.RTS;
import net.iiteam.gasm.instruction.misc.NOP;
import net.iiteam.gasm.instruction.reg.*;

import java.util.HashMap;
import java.util.Map;

/**
 * Class used for parsing instructions.
 * @author Gabriel (gabriel@iiteam.net)
 * @since 2.0.0
 * @version 1.0.0
 */
public class InstructionParser {
    public static Map<String, InstructionRegistry> REGISTRIES = new HashMap<String, InstructionRegistry>(){{
        /* Load/Store Instructions */
        put("lda", LDA.Variants);
        put("ldy", LDY.Variants);
        put("ldx", LDX.Variants);
        put("sta", STA.Variants);
        put("sty", STY.Variants);
        put("stx", STX.Variants);

        /* Stack Instructions */
        put("pha", PHA.Variants);
        put("php", PHP.Variants);
        put("pla", PLA.Variants);
        put("plp", PLP.Variants);

        /* Control Flow Instructions */
        put("jmp", JMP.Variants);
        put("jsr", JSR.Variants);
        put("rts", RTS.Variants);
        put("rti", RTI.Variants);

        /* Misc */
        put("nop", NOP.Variants);
    }};

    public static BaseInstruction findInstruction(byte opcode) {
        BaseInstruction instruction = null;
        for (InstructionRegistry r : REGISTRIES.values()) {
            instruction = r.get(opcode);
            if (instruction != null) break;
        }
        return instruction;
    }

    public static InstructionRegistry getRegistry(String instruction) {
        return REGISTRIES.get(instruction);
    }
}
