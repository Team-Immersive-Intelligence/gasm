package net.iiteam.gasm.memory;

import java.nio.ByteBuffer;
import java.util.Arrays;

/**
 * Simple class wrapping a register which can hold up to 4 bytes.
 * All <code>getXXX</code> and <code>putXXX</code> methods utilize absolute indexing because we
 * DO NOT want to use ByteBuffer's write/read counters and just to utilize
 * put/get functions. Easier to do it this way than extending <code>ByteBuffer</code>
 * @author Gabriel (gabriel@iiteam.net)
 * @since 1.1.0
 */
public class Register {
    public final String Name;

    private ByteBuffer data;

    public Register(String name) {
        Name = name;
        data = ByteBuffer.allocate(4);
    }

    public void setByte(byte b) {
        data.put(0, b);
    }

    public void setBytes(byte[] data) {
        for (int i = 0; i < data.length; i++) {
            this.data.put(i, data[i]);
        }
    }

    public void setInt(int i) {
        data.putInt(0, i);
    }

    public void setFloat(float f) {
        data.putFloat(0, f);
    }

    public byte getByte() {
        return data.get(0);
    }

    public void getBytes(byte[] dst, int len) {
        data.get(dst, 0, len);
    }

    public byte[] getBytes() {
        return Arrays.copyOf(data.array(), 4);
    }

    public int getInt() {
        return data.getInt(0);
    }

    public float getFloat() {
        return data.getFloat(0);
    }

    public void clear() {
        data.clear();
    }
}
