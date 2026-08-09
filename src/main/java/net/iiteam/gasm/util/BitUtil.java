package net.iiteam.gasm.util;

import net.iiteam.gasm.devices.CPU;

/**
 * Utility class for operating on bits and bytes
 * @author Gabriel (gabriel@iiteam.net)
 * @since 2.0.0
 * @version 1.0.0
 */
public class BitUtil {

    /**
     * Assemble an address that's stored in HHLL format and return LLHH format
     * or <code>0xFFFF</code> if an error occurs (We can do it "safely"
     * because in our normal usage we will never have to assemble <code>0xFFFF</code>)
     * @param bytes 2-element array containing two bytes to assemble
     * @return Assembled address or <code>0xFFFF</code> if an error occurs
     */
    public static short assembleAddress(byte[] bytes) {
        if (bytes.length != 2) return (short)0xFFFF;
        short address = bytes[1];
        address <<= 8;
        address |= bytes[0];
        return address;
    }

    /**
     * Disassemble an address from HHLL into two-byte array [HH, LL]
     * @param address Address to disassemble
     * @return Disassembled address
     */
    public static byte[] disassembleAddress(short address) {
        byte[] bytes = new byte[2];
        bytes[0] = (byte)(address & 0xFF);
        bytes[1] = (byte)((address >> 8) & 0xFF);
        return bytes;
    }

    public static void setBit(byte value, byte bit) {
        value |= bit;
    }

    public static boolean bitSet(byte value, byte bit) {
        return (value & bit) != 0;
    }

    public static void clearBit(byte value, byte bit) {
        value &= (byte)(~bit);
    }
}
