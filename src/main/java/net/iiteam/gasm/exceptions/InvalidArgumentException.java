package net.iiteam.gasm.exceptions;

public class InvalidArgumentException extends RuntimeException {
    public InvalidArgumentException(String message) {
        super("Invalid argument: "+message);
    }
}
