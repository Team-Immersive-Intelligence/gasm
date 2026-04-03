import net.iiteam.gasm.GasmCPU;
import net.iiteam.gasm.instructions.InstructionParser;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

import static org.junit.jupiter.api.Assertions.*;

public class ParserTest {
    static GasmCPU CPU;

    @BeforeAll
    static void setup() {
        CPU = new GasmCPU();
    }

    @DisplayName("Single Line Parser Test")
    @Test
    void parserTestSingleLine() {
        InstructionParser parser = new InstructionParser();
        parser.runLine("mov ebx, 1", CPU);
        assertEquals(1, CPU.getRegisterValue("ebx"));
    }
}
