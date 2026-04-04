import net.iiteam.gasm.GasmCPU;
import net.iiteam.gasm.instructions.InstructionParser;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class JumpsTest {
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

    @DisplayName("For loop using jumps (decrement)")
    @Test
    void forloopDec() {
        InstructionParser Parser = new InstructionParser();
        List<String> lines = TestUtil.readTestFile("jump/forloop.gasm");

        try {
            while (CPU.eip >= 0) {
                Parser.runLine(lines.get(CPU.eip), CPU);
            }

            CPU.printRegisters();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        assertEquals(10, TestUtil.getCPURegisterValue(CPU, "eax"));
    }

    @DisplayName("For loop using jumps (increment)")
    @Test
    void forloopInc() {
        InstructionParser Parser = new InstructionParser();
        List<String> lines = TestUtil.readTestFile("jump/forloop2.gasm");

        try {
            while (CPU.eip >= 0) {
                Parser.runLine(lines.get(CPU.eip), CPU);
            }

            CPU.printRegisters();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        assertEquals(10, TestUtil.getCPURegisterValue(CPU, "eax"));
    }

    @DisplayName("Test add function")
    @Test
    void functionTest() {
        InstructionParser Parser = new InstructionParser();
        List<String> lines = TestUtil.readTestFile("func/addfunc.gasm");

        try {
            while (CPU.eip >= 0) {
                Parser.runLine(lines.get(CPU.eip), CPU);
            }

            CPU.printRegisters();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        assertEquals(10, TestUtil.getCPURegisterValue(CPU, "eax"));
    }

    @DisplayName("Test add function in loop")
    @Test
    void functionInLoopTest() {
        InstructionParser Parser = new InstructionParser();
        List<String> lines = TestUtil.readTestFile("func/addfuncloop.gasm");

        try {
            while (CPU.eip >= 0) {
                Parser.runLine(lines.get(CPU.eip), CPU);
            }

            CPU.printRegisters();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        assertEquals(30, TestUtil.getCPURegisterValue(CPU, "eax"));
    }
}
