package net.iiteam.gasm.compiler;

import net.iiteam.gasm.exceptions.CompilerException;
import net.iiteam.gasm.logging.Logger;
import net.iiteam.gasm.logging.LoggingScope;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Class used to compile gasm code into bytes
 *
 * @author Gabriel (gabriel@iiteam.net)
 * @version 1.0.0
 * @since 2.0.0
 */
public class GASMCompiler {

    private static LoggingScope SCOPE = new LoggingScope("Compiler");

    /**
     * Turn the CPU physical address into ROM's virtual address
     *
     * @param physical Physical address (ROM is from 0x8000 to 0xFFFF)
     * @return Virtual address for ROM (so 0x8000 becomes 0x0000, etc.)
     */
    private static short virtualAddress(short physical) {
        return (short) (physical & ~0x8000);
    }

    /**
     * Turn the ROM's "virtual" address into CPU physical address
     *
     * @param virtual ROM's virtual address
     * @return CPU physical address
     */
    private static short physicalAddress(short virtual) {
        return (short) (virtual | 0x8000);
    }

    private static ByteBuffer write(ByteBuffer buf, short address, byte value) {
        short addr = virtualAddress(address);
        Logger.info("Writing %02X at %04X", SCOPE, value, addr);
        return buf.put(addr, value);
    }

    public static Pattern labelPattern = Pattern.compile("^(?<label>[a-zA-Z]{1}[a-zA-Z0-9_]*):$");

    public static String parseLabel(String label) {
        Matcher matcher = labelPattern.matcher(label);
        if (!matcher.find()) return null;
        return matcher.group("label");
    }

    /**
     * Compile gasm code into bytes to run on the {@link net.iiteam.gasm.devices.CPU}
     *
     * @param code Lines of gasm code to compile
     * @return Bytes of the compiled program
     */
    public static byte[] compile(String[] code) {
        byte[] prog = new byte[0x8000];
        Arrays.fill(prog, (byte) 0xea);
        ByteBuffer program = ByteBuffer.wrap(prog);

        Map<String, Integer> labels = new HashMap<String, Integer>();
        int orig = 0x8000;

        // Process labels first so they can be used anywhere in code
        int pointer = 0x8000;
        for (String line : code) {
            // Ignore empty lines and non instructions
            if (line.isEmpty() || line.startsWith(".")) continue;

            if (line.endsWith(":")) {
                String label = parseLabel(line);
                if (label != null) {
                    Logger.info("Registering label %s at 0x%04X", SCOPE, label, pointer);
                    labels.put(label, pointer);
                }
            } else {
                // We don't parse actualy instructions, just how they are composed
                String[] parts = line.split(" ");
                // By default increment one byte for opcode
                pointer++;
                if (parts.length == 1) continue;

                // One byte for immediate value, 2 bytes for absolute address
                // and labels (they map to absolute addresses)
                if (parts[1].startsWith("#"))
                    pointer++;
                else
                    pointer += 2;
            }
        }

        for (String line : code) {
            // Ignore empty lines, label definitions and comments
            if (line.isEmpty()
                    || line.endsWith(":")
                    || line.startsWith("//")) continue;

            if (line.startsWith(".org")) {
                String targetOrig = line.split(" ")[1].replace("$", "");
                orig = Integer.parseInt(targetOrig, 16);
            } else if (line.startsWith(".word")) {
                String rawWord = line.split(" ")[1];

                short word = 0;
                if (rawWord.startsWith("#")) {
                    // We have a raw immediate word
                    rawWord = rawWord.replace("#", "").replace("$", "");
                    word = (short) Integer.parseInt(rawWord, 16);
                } else {
                    // We have a label
                    try {
                        int target = labels.get(rawWord);
                        word = (short) target;
                    } catch (NullPointerException e) {
                        throw new CompilerException("Label " + rawWord + " not found");
                    }
                }

                program.put(virtualAddress((short) orig), (byte) (word & 0xFF));
                orig++;
                program.put(virtualAddress((short) orig), (byte) ((word >> 8) & 0xFF));
                orig++;
            } else {
                String[] args = line.split(" ");
                MappedInstruction mapped = InstructionMapper.map(args, labels);
                Logger.info("Mapped %s to %02x", SCOPE, args[0], mapped.Instruction.opcode());
                for (byte b : mapped.ToBytes()) {
                    write(program, (short) orig, b);
                    orig++;
                }
            }
        }

        return prog;
    }
}
