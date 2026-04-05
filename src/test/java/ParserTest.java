import net.iiteam.gasm.GasmCPU;
import net.iiteam.gasm.Logger;
import net.iiteam.gasm.instructions.InstructionParser;
import net.iiteam.gasm.instructions.MemoryAccessMatch;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

import static org.junit.jupiter.api.Assertions.*;

public class ParserTest {
    static InstructionParser Parser;
    GasmCPU CPU;

    @BeforeAll
    static void setup() {
        Parser = new InstructionParser();
    }

    @BeforeEach
    void singleSetup() {
        CPU = new GasmCPU();
    }

    @DisplayName("Single Line Parser Test")
    @Test
    void parserTestSingleLine() {
        Parser.runLine("mov ebx 1", CPU);
        assertEquals(1, TestUtil.getCPURegisterValue(CPU, "ebx"));
    }

    @DisplayName("Memory Access (no length)")
    @Test
    void parserMemAccessTest() {
        MemoryAccessMatch match = InstructionParser.isMemoryValueAccess("[0x0]");
        Logger.Info("Memory Address: "+match.address);
        assertTrue(match.match);
        assertEquals(0, match.address);
    }

    @DisplayName("Memory Access (with length)")
    @Test
    void parserMemAccessLengthTest() {
        MemoryAccessMatch match = InstructionParser.isMemoryValueAccess("[0x0:10]");
        Logger.Info("Memory Address: "+match.address);
        Logger.Info("Target Length: "+match.length);
        assertTrue(match.match);
        assertEquals(0, match.address);
        assertEquals(10, match.length);
    }
}
