import net.iiteam.gasm.GasmCPU;
import net.iiteam.gasm.instructions.InstructionParser;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class BitTest {
    static ClassLoader ClassLoader;
    static InstructionParser Parser;
    GasmCPU CPU;

    @BeforeAll
    static void setup() {
        ClassLoader = Thread.currentThread().getContextClassLoader();
        Parser = new InstructionParser();
    }

    @BeforeEach
    void singleSetup() {
        CPU = new GasmCPU();
    }

    @DisplayName("Bitwise OR")
    @Test
    void orTest() {
        List<String> lines = TestUtil.readTestFile("bit/or.gasm");

        try {
            while (CPU.eip >= 0) {
                Parser.runLine(lines.get(CPU.eip), CPU);
            }

            CPU.printRegisters();

            assertEquals(7, TestUtil.getCPURegisterValue(CPU, "eax"));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @DisplayName("Bitwise XOR")
    @Test
    void xorTest() {
        List<String> lines = TestUtil.readTestFile("bit/xor.gasm");

        try {
            while (CPU.eip >= 0) {
                Parser.runLine(lines.get(CPU.eip), CPU);
            }

            CPU.printRegisters();

            assertEquals(3, TestUtil.getCPURegisterValue(CPU, "eax"));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @DisplayName("Bitwise Shift Left")
    @Test
    void shlTest() {
        List<String> lines = TestUtil.readTestFile("bit/shl.gasm");

        try {
            while (CPU.eip >= 0) {
                Parser.runLine(lines.get(CPU.eip), CPU);
            }

            CPU.printRegisters();

            assertEquals(64, TestUtil.getCPURegisterValue(CPU, "eax"));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @DisplayName("Bitwise Shift Left (Register access)")
    @Test
    void shlRegAccessTest() {
        List<String> lines = TestUtil.readTestFile("bit/shlreg.gasm");

        try {
            while (CPU.eip >= 0) {
                Parser.runLine(lines.get(CPU.eip), CPU);
            }

            CPU.printRegisters();

            assertEquals(64, TestUtil.getCPURegisterValue(CPU, "eax"));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @DisplayName("Bitwise Shift Right")
    @Test
    void shrTest() {
        List<String> lines = TestUtil.readTestFile("bit/shr.gasm");

        try {
            while (CPU.eip >= 0) {
                Parser.runLine(lines.get(CPU.eip), CPU);
            }

            CPU.printRegisters();

            assertEquals(0, TestUtil.getCPURegisterValue(CPU, "eax"));
            assertTrue(CPU.hasFlag(GasmCPU.FLAGS.ZERO));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @DisplayName("Bitwise Shift Right (Register access)")
    @Test
    void shrRegAccessTest() {
        List<String> lines = TestUtil.readTestFile("bit/shrreg.gasm");

        try {
            while (CPU.eip >= 0) {
                Parser.runLine(lines.get(CPU.eip), CPU);
            }

            CPU.printRegisters();

            assertEquals(0, TestUtil.getCPURegisterValue(CPU, "eax"));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @DisplayName("Bitwise AND")
    @Test
    void andTest1() {
        List<String> lines = TestUtil.readTestFile("bit/and.gasm");

        try {
            while (CPU.eip >= 0) {
                Parser.runLine(lines.get(CPU.eip), CPU);
            }

            CPU.printRegisters();

            assertEquals(0, TestUtil.getCPURegisterValue(CPU, "eax"));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @DisplayName("Bitwise AND 2")
    @Test
    void andTest2() {
        List<String> lines = TestUtil.readTestFile("bit/and2.gasm");

        try {
            while (CPU.eip >= 0) {
                Parser.runLine(lines.get(CPU.eip), CPU);
            }

            CPU.printRegisters();

            assertEquals(2, TestUtil.getCPURegisterValue(CPU, "eax"));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
