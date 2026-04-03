package net.iiteam.gasm.instructions;

import net.iiteam.gasm.GasmCPU;
import net.iiteam.gasm.Logger;
import net.iiteam.gasm.exceptions.InvalidLineException;

import javax.sound.midi.SysexMessage;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class InstructionParser {
    private static final Pattern INSTRUCTION_PATTERN = Pattern.compile("^(?<opcode>.{3}) (?<args>.*)$", Pattern.CASE_INSENSITIVE);
    private InstructionSet instructionSet = new InstructionSet();

    public void runLine(String line, GasmCPU cpu) {
        try {
            Matcher match = INSTRUCTION_PATTERN.matcher(line);
            if (!match.matches()) {
                throw new InvalidLineException(line);
            }
            String opcode = match.group("opcode");
            String[] args = match.group("args").split(",");

            BaseInstruction instruction = instructionSet.getInstruction(opcode);
            instruction.execute(cpu, args);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
