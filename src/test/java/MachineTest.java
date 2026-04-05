import net.iiteam.gasm.GasmCPU;
import net.iiteam.gasm.instructions.InstructionParser;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MachineTest {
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

    @DisplayName("Simple machine test")
    @Test
    void machineTest1() {
        MachineIODevice dev = new MachineIODevice();
        CPU.installIODevice(dev);
        List<String> lines = TestUtil.readTestFile("machine/machine1.gasm");

        try {
            while (CPU.eip >= 0) {
                Parser.runLine(lines.get(CPU.eip), CPU);
            }

            CPU.printRegisters();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        assertEquals(100, TestUtil.getCPURegisterValue(CPU, "eax"));
    }
}
