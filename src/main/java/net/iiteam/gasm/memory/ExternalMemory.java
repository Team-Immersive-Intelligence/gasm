package net.iiteam.gasm.memory;

import java.nio.ByteBuffer;
import java.util.Arrays;

/**
 * Raw external memory for CPU to use.
 * BE CAREFUL this is RAW memory
 * no checks are made whether memory is free.
 * Only going OOB is checked
 * @author Gabriel (gabriel@iiteam.net)
 * @since 1.0.0
 */
public class ExternalMemory {
    private ByteBuffer data;

    /**
     * Creates external memory
     * @param size - in actual bytes
     */
    public ExternalMemory(int size) {
        data = ByteBuffer.allocate(size);
    }

    public void putByte(int address, byte value) {
        data.put(address, value);
    }

    public void putBytes(int address, byte[] values) {
        for (int i = 0; i < values.length; i++) {
            data.put(address+i, values[i]);
        }
    }

    public void putInt(int address, int value) {
        data.putInt(address, value);
    }

    public byte getByte(int address) {
        return data.get(address);
    }

    public byte[] getBytes(int address, int len) {
        return Arrays.copyOfRange(data.array(), address, len);
    }

    public int getInt(int address) {
        return data.getInt(address);
    }
}
