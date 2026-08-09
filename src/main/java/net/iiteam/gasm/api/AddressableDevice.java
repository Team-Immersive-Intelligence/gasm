package net.iiteam.gasm.api;

/**
 * Interface for any addressable device that can be on the bus
 * for example: ROM, RAM, Interface Adapter
 *
 * @author Gabriel (gabriel@iiteam.net)
 * @since 2.0.0
 * @version 1.0.0
 */
public interface AddressableDevice {
    /**
     * Checks whether the address is valid for this device
     * @param address Address to check
     * @return Whether address is valid for this device
     */
    boolean validAddress(short address);

    /**
     * Writes value from the bus into the device at address.
     * What it does is up to the device
     * @param address Address at which value is being put
     * @param value Value to put/parse on the device
     */
    void write(short address, byte value);

    /**
     * "Reads" value at address from itself to put onto the bus.
     * @param address Address at which value is accessed
     * @return Value to put onto the bus
     */
    byte read(short address);
}
