package net.iiteam.gasm.logging;

/**
 * Helping utility to make logs scoped for specific parts.
 * @author Gabriel (gabriel@iiteam.net)
 * @since 2.0.0
 * @version 1.0.0
 */
public class LoggingScope {
    private final String name;

    public LoggingScope(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return name;
    }
}
