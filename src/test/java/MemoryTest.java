import net.iiteam.gasm.GasmCPU;
import net.iiteam.gasm.instructions.InstructionParser;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MemoryTest {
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

    @DisplayName("Pop and Push")
    @Test
    void popPushTest() {
        List<String> lines = TestUtil.readTestFile("mem/pushpop.gasm");

        try {
            while (CPU.eip >= 0) {
                Parser.runLine(lines.get(CPU.eip), CPU);
            }

            CPU.printRegisters();

            assertEquals(15, TestUtil.getCPURegisterValue(CPU, "ebx"));
            assertEquals(10, TestUtil.getCPURegisterValue(CPU, "eax"));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @DisplayName("External Memory Single Integer")
    @Test
    void singleIntMemTest() {
        List<String> lines = TestUtil.readTestFile("mem/extmem.gasm");

        try {
            while (CPU.eip >= 0) {
                Parser.runLine(lines.get(CPU.eip), CPU);
            }

            CPU.printRegisters();

            assertEquals(20, TestUtil.getCPURegisterValue(CPU, "eax"));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @DisplayName("External Memory Collision")
    @Test
    void memCollisionTest() {
        List<String> lines = TestUtil.readTestFile("mem/memcol.gasm");

        try {
            while (CPU.eip >= 0) {
                Parser.runLine(lines.get(CPU.eip), CPU);
            }

            CPU.printRegisters();

            assertEquals(10, TestUtil.getCPURegisterValue(CPU, "eax"));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
