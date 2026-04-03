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

public class MathTest {
    static GasmCPU CPU;

    @BeforeAll
    static void setup() {
        CPU = new GasmCPU();
    }

    @DisplayName("Addition Test")
    @Test
    void parserAddTest() {
        ClassLoader cl = Thread.currentThread().getContextClassLoader();
        InputStream is = cl.getResourceAsStream("math/add.gasm");
        assertNotNull(is);

        BufferedReader reader = new BufferedReader(new InputStreamReader(is));
        InstructionParser parser = new InstructionParser();

        try {
            while (reader.ready()) {
                String line = reader.readLine();
                parser.runLine(line, CPU);
            }
            is.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        assertEquals(2, CPU.getRegisterValue("eax"));
    }

    @DisplayName("Substraction Test")
    @Test
    void parserSubTest() {
        ClassLoader cl = Thread.currentThread().getContextClassLoader();
        InputStream is = cl.getResourceAsStream("math/sub.gasm");
        assertNotNull(is);

        BufferedReader reader = new BufferedReader(new InputStreamReader(is));
        InstructionParser parser = new InstructionParser();

        try {
            while (reader.ready()) {
                String line = reader.readLine();
                parser.runLine(line, CPU);
            }
            is.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        assertEquals(1, CPU.getRegisterValue("eax"));
    }

    @DisplayName("Negative Substraction Test")
    @Test
    void parserNegSubTest() {
        ClassLoader cl = Thread.currentThread().getContextClassLoader();
        InputStream is = cl.getResourceAsStream("math/subneg.gasm");
        assertNotNull(is);

        BufferedReader reader = new BufferedReader(new InputStreamReader(is));
        InstructionParser parser = new InstructionParser();

        try {
            while (reader.ready()) {
                String line = reader.readLine();
                parser.runLine(line, CPU);
            }
            is.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        assertEquals(-1, CPU.getRegisterValue("eax"));
        assertTrue(CPU.hasFlag(GasmCPU.FLAGS.SIGN));
    }

    @DisplayName("Zero Substraction Test")
    @Test
    void parserZeroSubTest() {
        ClassLoader cl = Thread.currentThread().getContextClassLoader();
        InputStream is = cl.getResourceAsStream("math/subzero.gasm");
        assertNotNull(is);

        BufferedReader reader = new BufferedReader(new InputStreamReader(is));
        InstructionParser parser = new InstructionParser();

        try {
            while (reader.ready()) {
                String line = reader.readLine();
                parser.runLine(line, CPU);
            }
            is.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        assertEquals(0, CPU.getRegisterValue("eax"));
        assertTrue(CPU.hasFlag(GasmCPU.FLAGS.ZERO));
    }
}
