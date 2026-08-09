package net.iiteam.gasm.devices;

import net.iiteam.gasm.api.AddressableDevice;

public class ROM implements AddressableDevice {
    private final byte[] memory;

    public ROM() {
        memory = new byte[0x8000];
    }

    public ROM(byte[] memory) {
        this.memory = new  byte[0x8000];
        System.arraycopy(memory, 0, this.memory, 0, memory.length);
    }

    @Override
    public boolean validAddress(short address) {
        // This way we take up range 0x8000-0xFFFF which we want as 32k ROM
        return (address & 0x8000) == 0x8000;
    }

    @Override
    public void write(short address, byte value) {
        // Get local memory address (CPU sees ROM at 0x8000-0xFFFF but ROM has it's block indexed 0x0000-0x8000)
        short memAddress = (short)(address & ~0x8000);
        memory[memAddress] = value;
    }

    @Override
    public byte read(short address) {
        // Get local memory address (CPU sees ROM at 0x8000-0xFFFF but ROM has it's block indexed 0x0000-0x8000)
        short memAddress = (short)(address & ~0x8000);
        return memory[memAddress];
    }
}
