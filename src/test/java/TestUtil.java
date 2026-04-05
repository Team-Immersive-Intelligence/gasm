import net.iiteam.gasm.GasmCPU;
import net.iiteam.gasm.instructions.InstructionParser;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertNotNull;

public class TestUtil {
    static int getCPURegisterValue(GasmCPU CPU, String register) {
        return CPU.getRegister(register).getInt();
    }

    private static final ClassLoader CLASS_LOADER = Thread.currentThread().getContextClassLoader();

    static List<String> readTestFile(String path) {
        InputStream is = CLASS_LOADER.getResourceAsStream(path);
        if (is == null) return new ArrayList<>();

        BufferedReader reader = new BufferedReader(new InputStreamReader(is));
        List<String> lines = new ArrayList<>();

        try {
            while(reader.ready()) {
                String line = reader.readLine();
                if (!line.startsWith(";")) lines.add(line);
            }
        } catch (IOException e) {
            return new ArrayList<>();
        }
        return lines;
    }
}
