package net.iiteam.gasm.instructions;

import net.iiteam.gasm.GasmCPU;
import net.iiteam.gasm.exceptions.InvalidLineException;

import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Used for parsing GASM code. Handles instructions one line at a time.
 * @author Gabriel (gabriel@iiteam.net)
 * @since 1.0.0
 */
public class InstructionParser {
    private enum State {
        RUNNING, LABEL, FUNCTION
    }

    private static final Pattern MEMORY_ACCESS_PATTERN = Pattern.compile("^\\[0x(?<address>[0-9]*):?(?<len>[0-9]*)\\]$", Pattern.CASE_INSENSITIVE);
    private static final Pattern IODEV_ACCESS_PATTERN = Pattern.compile("^\\[io:(?<address>[0-9]*)\\]$", Pattern.CASE_INSENSITIVE);

    private static final Pattern LABEL_PATTERN = Pattern.compile("^(?<label>.*):$", Pattern.CASE_INSENSITIVE);
    private static final Pattern FUNCTION_PATTERN = Pattern.compile("^fn (?<fnname>.*):$", Pattern.CASE_INSENSITIVE);
    private static final Pattern INSTRUCTION_PATTERN = Pattern.compile("^(?<opcode>[a-z]{2,4})(?<args>.*)$", Pattern.CASE_INSENSITIVE);

    private InstructionSet instructionSet = new InstructionSet();
    private State currentState = State.RUNNING;

    public static MemoryAccessMatch isMemoryValueAccess(String arg) {
        Matcher match = MEMORY_ACCESS_PATTERN.matcher(arg);
        if (!match.matches()) return new MemoryAccessMatch(0,0,false);
        String address = match.group("address");
        String length = match.group("len");
        if (address.isEmpty()) return new MemoryAccessMatch(0,0,false);
        return new MemoryAccessMatch(Integer.parseInt(address), length.isEmpty() ? 0 : Integer.parseInt(length), true);
    }

    public static Integer isIODeviceAccess(String arg) {
        Matcher match = IODEV_ACCESS_PATTERN.matcher(arg);
        if (!match.matches()) return -1;
        return Integer.parseInt(match.group("address"));
    }

    public void runLine(String line, GasmCPU cpu) {
        try {
            if (line.isEmpty()) {
                cpu.eip++;
                return;
            }

            if (currentState == State.FUNCTION && !line.startsWith("ret")) {
                cpu.eip++;
                return;
            }

            if (currentState == State.FUNCTION && line.startsWith("ret")) {
                cpu.eip++;
                currentState = State.RUNNING;
                return;
            }

            Matcher functionMatch = FUNCTION_PATTERN.matcher(line);
            if (functionMatch.matches()) {
                String fnName = functionMatch.group("fnname");
                cpu.addFunction(fnName);
                cpu.eip++;
                currentState = State.FUNCTION;
                return;
            }

            Matcher labelMatch = LABEL_PATTERN.matcher(line);
            if (labelMatch.matches()) {
                String label = labelMatch.group("label");
                cpu.addLabel(label);
                cpu.eip++;
                return;
            }

            Matcher instructionMatch = INSTRUCTION_PATTERN.matcher(line);
            if (!instructionMatch.matches()) {
                throw new InvalidLineException(line);
            }
            String opcode = instructionMatch.group("opcode").trim();
            String[] args = instructionMatch.group("args").split(" ");

            String[] parsedArgs = Arrays.copyOfRange(args, 1, args.length);

            BaseInstruction instruction = instructionSet.getInstruction(opcode);
            instruction.execute(cpu, parsedArgs);
            cpu.eip++;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void runProgram(String[] program, GasmCPU cpu) {
        for (int line = 0; line < program.length; line++) {
            try {
                runLine(program[line], cpu);
            } catch (Exception e) {
                throw new InvalidLineException("GASM Error on line: "+line+". "+e);
            }
        }
    }
}
