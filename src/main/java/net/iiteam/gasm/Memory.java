package net.iiteam.gasm;

import net.iiteam.gasm.exceptions.MemoryLimitExceededException;

import javax.naming.SizeLimitExceededException;
import java.nio.ByteBuffer;
import java.util.Arrays;

/**
 * Raw external memory for CPU to use.
 * BE CAREFUL this is RAW memory
 * no checks are made whether memory is free.
 * Only going OOB is checked
 */
public class Memory {
    private byte[] data;

    /**
     * Creates external memory
     * @param size - in actual bytes
     */
    public Memory(int size) {
        data = new byte[size];
    }

    private void addressCheck(int address) {
        if (address < 0 || address >= data.length) throw new IndexOutOfBoundsException("Address is out of bound of memory");
    }

    public void putByte(int address, byte value) {
        addressCheck(address);
        data[address] = value;
    }

    public void putBytes(int address, byte[] values) {
        addressCheck(address);
        if (address + values.length >= data.length) throw new MemoryLimitExceededException("Data exceeds memory limit");
        System.arraycopy(values, 0, data, address, values.length);
    }

    public void putInt(int address, int value) {
        addressCheck(address);
        byte[] converted = ByteBuffer.allocate(4).putInt(value).array();
        System.arraycopy(converted, 0, data, address, converted.length);
    }

    public byte getByte(int address) {
        addressCheck(address);
        return data[address];
    }

    public byte[] getBytes(int address, int len) {
        addressCheck(address);
        return Arrays.copyOfRange(data, address, len);
    }

    public int getInt(int address) {
        addressCheck(address);
        return ByteBuffer.wrap(data, address, 4).getInt();
    }
}
