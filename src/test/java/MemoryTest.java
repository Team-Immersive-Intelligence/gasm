import net.iiteam.gasm.GasmCPU;
import net.iiteam.gasm.Logger;
import net.iiteam.gasm.instructions.InstructionParser;
import net.iiteam.gasm.memory.Register;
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

    @DisplayName("Register test - Byte")
    @Test
    void regByteTest() {
        Register reg = new Register("a");
        reg.setByte((byte)0x0a);
        assertEquals((byte)0x0a, reg.getByte());
    }

    @DisplayName("Register test - Bytes")
    @Test
    void regBytesTest() {
        Register reg = new Register("a");
        reg.setBytes(new byte[]{0x0A,0x0B,0x0C,0x0D});

        byte[] res = new byte[4];
        reg.getBytes(res, 4);
        byte[] expected = new byte[]{0x0A,0x0B,0x0C,0x0D};
        for (int i = 0; i < 4; i++) {
            Logger.Info("Expected: "+String.format("0x%02X", expected[i])+" Got: "+String.format("0x%02X", res[i]));
            assertEquals(expected[i], res[i]);
        }
    }

    @DisplayName("Register test - Integer")
    @Test
    void regIntTest() {
        Register reg = new Register("a");
        reg.setInt(10);
        assertEquals(10, reg.getInt());
    }

    @DisplayName("Register test - Float")
    @Test
    void regFloatTest() {
        Register reg = new Register("a");
        reg.setFloat(5.0f);
        assertEquals(5.0f, reg.getFloat());
    }

    @DisplayName("External Memory Range")
    @Test
    void memRangeTest() {
        List<String> lines = TestUtil.readTestFile("mem/memrange.gasm");

        try {
            while (CPU.eip >= 0) {
                Parser.runLine(lines.get(CPU.eip), CPU);
            }

            CPU.printRegisters();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        assertEquals(983040, TestUtil.getCPURegisterValue(CPU, "eax"));
    }
}
