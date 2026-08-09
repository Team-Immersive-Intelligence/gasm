package net.iiteam.gasm.logging;

/**
 * Simple class for logging things to output.
 * Uses <code>System.out.printf</code> at its core.
 * @author Gabriel (gabriel@iiteam.net)
 * @since 2.0.0
 * @version 1.0.0
 */
public class Logger {
    public enum LogLevel {
        INFO("INFO"), DEBUG("DBG"), WARNING("WARN"), ERROR("ERR");
        public String name;
        LogLevel(String name) {
            this.name = name;
        }
    }

    private static void log(LogLevel level, LoggingScope scope, String message) {
        if (scope == null)
            System.out.printf("[GASM/%s] %s%n", level.name, message);
        else
            System.out.printf("[GASM/%s/%s] %s%n", scope, level.name, message);
    }

    public static void debug(String format, Object... args) {
        log(LogLevel.DEBUG, null, String.format(format, args));
    }
    public static void debug(String format, LoggingScope scope, Object... args) {
        log(LogLevel.DEBUG, scope, String.format(format, args));
    }

    public static void info(String format, Object... args) {
        log(LogLevel.INFO, null, String.format(format, args));
    }
    public static void info(String format, LoggingScope scope, Object... args) {
        log(LogLevel.INFO, scope, String.format(format, args));
    }

    public static void warn(String format, Object... args) {
        log(LogLevel.WARNING, null, String.format(format, args));
    }
    public static void warn(String format, LoggingScope scope, Object... args) {
        log(LogLevel.WARNING, scope, String.format(format, args));
    }

    public static void error(String format, Object... args) {
        log(LogLevel.ERROR, null, String.format(format, args));
    }
    public static void error(String format, LoggingScope scope, Object... args) {
        log(LogLevel.ERROR, scope, String.format(format, args));
    }
}
