package net.iiteam.gasm;

import net.iiteam.gasm.compiler.GASMCompiler;
import net.iiteam.gasm.devices.CPU;
import net.iiteam.gasm.devices.RAM;
import net.iiteam.gasm.devices.ROM;

import java.io.File;
import java.nio.file.Files;
import java.util.List;

public class MachineTest {
    private static int romAddress(int original) {
        return original & ~0x8000;
    }

    public static void main(String[] args)
    {
        try {
            CPU cpu = new CPU();

            ClassLoader classLoader = MachineTest.class.getClassLoader();
            File file = new File(classLoader.getResource("test.gasm").getFile());
            List<String> code = Files.readAllLines(file.toPath());

            byte[] mem = GASMCompiler.compile(code.toArray(new String[0]));

            ROM rom = new ROM(mem);
            Bus.registerDevice(rom);

            RAM ram = new RAM();
            Bus.registerDevice(ram);

            cpu.reset();

            for (int i = 0; i < 50; ++i) {
                if (i == 20) cpu.irq();
                cpu.cycle();
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
