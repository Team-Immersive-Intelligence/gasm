package net.iiteam.gasm.instructions;

/**
 * Class used to contain information about memory access.
 * @author Gabriel (gabriel@iiteam.net)
 * @since 1.0.0
 */
public class MemoryAccessMatch {
    /**
     * Address of memory that should be accessed
     */
    public final int address;
    /**
     * Length of the memory to access (if match is the source)
     */
    public final int length;
    /**
     * Whether match was made (regex passed)
     */
    public final boolean match;

    MemoryAccessMatch(int address, int length, boolean match) {
        this.address = address;
        this.length = length;
        this.match = match;
    }
}
