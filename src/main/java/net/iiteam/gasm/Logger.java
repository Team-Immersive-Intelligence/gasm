package net.iiteam.gasm;

/**
 * Class used for debug logging
 * @author Gabriel (gabriel@iiteam.net)
 * @since 1.0.0
 */
public class Logger {
    public enum LogLevel {
        DEBUG,INFO,WARNING,ERROR
    }

    private static LogLevel MIN_LOG_LEVEL = LogLevel.INFO;

    private static void log(LogLevel level, String message) {
        String logLevel = "INFO";
        switch (level) {
            default:
            case DEBUG:
                logLevel = "DBG";
                break;
            case INFO:
                break;
            case WARNING:
                logLevel = "WARN";
                break;
            case ERROR:
                logLevel = "ERR";
                break;
        }

        if (level.ordinal() < MIN_LOG_LEVEL.ordinal()) return;
        System.out.println("[GASM/"+logLevel+"] "+message);
    }

    public static void SetLogLevel(LogLevel level) {MIN_LOG_LEVEL = level;}
    public static void Debug(String message) {log(LogLevel.DEBUG, message);}
    public static void Info(String message) {log(LogLevel.INFO, message);}
    public static void Warn(String message) {log(LogLevel.WARNING, message);}
    public static void Error(String message) {log(LogLevel.ERROR, message);}
}
