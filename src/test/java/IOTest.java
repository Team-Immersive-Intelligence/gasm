import net.iiteam.gasm.GasmCPU;
import net.iiteam.gasm.instructions.InstructionParser;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class IOTest {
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

    @DisplayName("Simple IO Device (Output)")
    @Test
    void IODeviceOutputTest() {
        ExampleIODevice ioDev = new ExampleIODevice();
        CPU.installIODevice(ioDev);

        List<String> lines = TestUtil.readTestFile("io/output.gasm");

        try {
            while (CPU.eip >= 0) {
                Parser.runLine(lines.get(CPU.eip), CPU);
            }

            CPU.printRegisters();

            assertTrue(ioDev.gotOutput);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @DisplayName("Simple IO Device (Input)")
    @Test
    void IODeviceInputTest() {
        ExampleIODevice ioDev = new ExampleIODevice();
        CPU.installIODevice(ioDev);

        List<String> lines = TestUtil.readTestFile("io/input.gasm");

        try {
            while (CPU.eip >= 0) {
                Parser.runLine(lines.get(CPU.eip), CPU);
            }

            CPU.printRegisters();

            assertEquals(5, TestUtil.getCPURegisterValue(CPU, "eax"));
            assertTrue(ioDev.gotInput);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
