import net.iiteam.gasm.GasmCPU;
import net.iiteam.gasm.Logger;
import net.iiteam.gasm.instructions.InstructionParser;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MathTest {
    GasmCPU CPU;
    static ClassLoader ClassLoader;
    static InstructionParser Parser;

    @BeforeAll
    static void setup() {
        ClassLoader = Thread.currentThread().getContextClassLoader();
        Parser = new InstructionParser();
    }

    @BeforeEach
    void singleSetup() {
        CPU = new GasmCPU();
    }

    @DisplayName("Addition Test")
    @Test
    void parserAddTest() {
        List<String> lines = TestUtil.readTestFile("math/add.gasm");

        try {
            while (CPU.eip >= 0) {
                Parser.runLine(lines.get(CPU.eip), CPU);
            }

            CPU.printRegisters();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        assertEquals(2, TestUtil.getCPURegisterValue(CPU, "eax"));
    }

    @DisplayName("Addition Overflow")
    @Test
    void addOfTest() {
        List<String> lines = TestUtil.readTestFile("math/addof.gasm");

        try {
            while (CPU.eip >= 0) {
                Parser.runLine(lines.get(CPU.eip), CPU);
            }

            CPU.printRegisters();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        assertEquals(0, TestUtil.getCPURegisterValue(CPU, "eax"));
        assertTrue(CPU.hasFlag(GasmCPU.FLAGS.OVERFLOW));
    }

    @DisplayName("Substraction Test")
    @Test
    void parserSubTest() {
        List<String> lines = TestUtil.readTestFile("math/sub.gasm");

        try {
            while (CPU.eip >= 0) {
                Parser.runLine(lines.get(CPU.eip), CPU);
            }

            CPU.printRegisters();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        assertEquals(1, TestUtil.getCPURegisterValue(CPU, "eax"));
    }

    @DisplayName("Negative Substraction Test")
    @Test
    void parserNegSubTest() {
        List<String> lines = TestUtil.readTestFile("math/subneg.gasm");

        try {
            while (CPU.eip >= 0) {
                Parser.runLine(lines.get(CPU.eip), CPU);
            }

            CPU.printRegisters();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        assertEquals(-1, TestUtil.getCPURegisterValue(CPU, "eax"));
        assertTrue(CPU.hasFlag(GasmCPU.FLAGS.SIGN));
    }

    @DisplayName("Zero Substraction Test")
    @Test
    void parserZeroSubTest() {
        List<String> lines = TestUtil.readTestFile("math/subzero.gasm");

        try {
            while (CPU.eip >= 0) {
                Parser.runLine(lines.get(CPU.eip), CPU);
            }

            CPU.printRegisters();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        assertEquals(0, TestUtil.getCPURegisterValue(CPU, "eax"));
        assertTrue(CPU.hasFlag(GasmCPU.FLAGS.ZERO));
    }

    @DisplayName("Division")
    @Test
    void divisionTest() {
        List<String> lines = TestUtil.readTestFile("math/div.gasm");

        try {
            while (CPU.eip >= 0) {
                Parser.runLine(lines.get(CPU.eip), CPU);
            }

            CPU.printRegisters();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        assertEquals(2, TestUtil.getCPURegisterValue(CPU, "eax"));
    }

    @DisplayName("Division by zero")
    @Test
    void divisionByZeroTest() {
        List<String> lines = TestUtil.readTestFile("math/divzero.gasm");

        try {
            while (CPU.eip >= 0) {
                Parser.runLine(lines.get(CPU.eip), CPU);
            }

            CPU.printRegisters();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        assertTrue(CPU.hasFlag(GasmCPU.FLAGS.ZERO));
    }
}
