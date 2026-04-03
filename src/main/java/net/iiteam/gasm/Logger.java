package net.iiteam.gasm;

public class Logger {
    public enum LogLevel {
        INFO,WARNING,ERROR
    }

    private static void log(LogLevel level, String message) {
        String logLevel = "INFO";
        switch (level) {
            default:
            case INFO:
                break;
            case WARNING:
                logLevel = "WARN";
                break;
            case ERROR:
                logLevel = "ERR";
                break;
        }

        System.out.println("[GASM/"+logLevel+"] "+message);
    }

    public static void Info(String message) {log(LogLevel.INFO, message);}
    public static void Warn(String message) {log(LogLevel.WARNING, message);}
    public static void Error(String message) {log(LogLevel.ERROR, message);}
}
