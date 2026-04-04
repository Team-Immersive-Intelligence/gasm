package net.iiteam.gasm.instructions;

import net.iiteam.gasm.GasmCPU;
import net.iiteam.gasm.exceptions.InvalidLineException;

import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class InstructionParser {
    private enum State {
        RUNNING, LABEL, FUNCTION
    }

    private static final Pattern REGISTER_ACCESS_PATTERN = Pattern.compile("^\\[(?<register>.{3})\\]$", Pattern.CASE_INSENSITIVE);
    private static final Pattern MEMORY_ACCESS_PATTERN = Pattern.compile("^\\[0x(?<address>[0-9]*)\\]$", Pattern.CASE_INSENSITIVE);
    private static final Pattern IODEV_ACCESS_PATTERN = Pattern.compile("^\\[io:(?<address>[0-9]*)\\]$", Pattern.CASE_INSENSITIVE);

    private static final Pattern LABEL_PATTERN = Pattern.compile("^(?<label>.*):$", Pattern.CASE_INSENSITIVE);
    private static final Pattern FUNCTION_PATTERN = Pattern.compile("^fn (?<fnname>.*):$", Pattern.CASE_INSENSITIVE);
    private static final Pattern INSTRUCTION_PATTERN = Pattern.compile("^(?<opcode>[a-z]{2,4})(?<args>.*)$", Pattern.CASE_INSENSITIVE);

    private InstructionSet instructionSet = new InstructionSet();
    private State currentState = State.RUNNING;

    public static RegisterAccessMatch isRegisterValueAccess(String arg) {
        Matcher match = REGISTER_ACCESS_PATTERN.matcher(arg);
        if (!match.matches()) return new RegisterAccessMatch("", false);
        return new RegisterAccessMatch(match.group("register"), arg.startsWith("[") &&
                arg.endsWith("]") &&
                GasmCPU.isValidRegister(match.group("register")));
    }

    public static Integer isMemoryValueAccess(String arg) {
        Matcher match = MEMORY_ACCESS_PATTERN.matcher(arg);
        if (!match.matches()) return -1;
        return Integer.parseInt(match.group("address"));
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
}
