package net.iiteam.gasm;

import java.nio.ByteBuffer;

/**
 * Class containing utility functions to operate on bytes
 * @author Gabriel (gabriel@iiteam.net)
 * @since 1.1.0
 */
public class ByteUtil {
    /**
     * Convert byte array to string for debugging
     * @param arr Array of bytes
     * @return String showing byte values in hexadecimal format
     */
    public static String byteArrayToString(byte[] arr) {
        StringBuilder s = new StringBuilder();
        for (byte b : arr) {
            s.append(String.format("0x%02X ", b));
        }
        return s.toString();
    }

    /**
     * Convert 4 byte-long array into int
     * @param arr 4 byte-long array
     * @return Integer parsed from array
     */
    public static int byteArrayToInt(byte[] arr) {
        return ByteBuffer.wrap(arr).getInt();
    }

    /**
     * Convert integer into byte array
     * @param i Integer to convert
     * @return Converted 4 byte-long array
     */
    public static byte[] intToByteArray(int i) {
        return ByteBuffer.allocate(4).putInt(i).array();
    }
}
