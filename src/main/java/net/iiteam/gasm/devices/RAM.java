package net.iiteam.gasm.devices;

import net.iiteam.gasm.api.AddressableDevice;

public class RAM implements AddressableDevice {
    private final byte[] memory;

    public RAM() {
        memory = new byte[0x8000];
    }

    @Override
    public boolean validAddress(short address) {
        // This way we take up range 0x0000-0x01FF
        return (address & 0xFE00) == 0;
    }

    @Override
    public void write(short address, byte value) {
        // Get local memory address (CPU sees ROM at 0x8000-0xFFFF but ROM has it's block indexed 0x0000-0x8000)
        short memAddress = (short)(address);
        memory[memAddress] = value;
    }

    @Override
    public byte read(short address) {
        // Get local memory address (CPU sees ROM at 0x8000-0xFFFF but ROM has it's block indexed 0x0000-0x8000)
        short memAddress = (short)(address);
        return memory[memAddress];
    }
}
