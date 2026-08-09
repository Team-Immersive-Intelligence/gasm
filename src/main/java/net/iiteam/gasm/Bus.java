package net.iiteam.gasm;

import net.iiteam.gasm.api.AddressableDevice;
import net.iiteam.gasm.logging.Logger;
import net.iiteam.gasm.logging.LoggingScope;

import java.util.ArrayList;
import java.util.List;

/**
 * Class representing a communication bus between the CPU and possible devices.
 * CPU can either put data onto the bus at specific address (see {@link #putOntoBus(short, byte)})
 * or get from bus at specific address (see {@link #getFromBus(short)})
 */
public final class Bus {
    public static LoggingScope SCOPE = new LoggingScope("Bus");

    private static final List<AddressableDevice> devices = new ArrayList<>();

    /**
     * Register an addressable device into the bus
     * @param device Device to be registered
     */
    public static void registerDevice(AddressableDevice device) {
        devices.add(device);
    }

    /**
     * Unregisters device from the bus
     * @param device Device to be unregistered
     */
    public static void unregisterDevice(AddressableDevice device) {
        devices.remove(device);
    }

    /**
     * Put data onto the bus at specific address
     * @param address Target address
     * @param value Value to put onto the bus
     */
    public static void putOntoBus(short address, byte value) {
        Logger.info("Writing 0x%02X onto 0x%04X", SCOPE, value, address);
        for (AddressableDevice device : devices) {
            if (!device.validAddress(address)) continue;
            device.write(address, value);
        }
    }

    /**
     * Get data from the bus at specific address
     * @param address Target address
     * @return Value from the bus
     */
    public static byte getFromBus(short address) {
        for (AddressableDevice device : devices) {
            if (!device.validAddress(address)) continue;
            byte val = device.read(address);
            Logger.info("Reading 0x%02X from 0x%04X", SCOPE, val, address);
            return val;
        }
        return 0x0000;
    }
}
