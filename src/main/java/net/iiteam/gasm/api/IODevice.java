package net.iiteam.gasm.api;

/**
 * Interface for an I/O device.
 * @author gabriel (gabriel@iiteam.net)
 * @since 0.0.1
 */
public interface IODevice {
    /**
     * Executed when gasm code sends data to the device.
     * @param data byte array of sent data
     */
    void onDataSent(byte[] data);

    /**
     * Executed when gasm code fetches data from the device.
     * If device doesn't give data just return empty <code>byte[]</code>
     * @return <code>byte[]</code> containing data from the device
     */
    byte[] onDataRequested();
}
