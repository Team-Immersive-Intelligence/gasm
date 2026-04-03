package net.iiteam.gasm.exceptions;

public class InvalidLineException extends RuntimeException {
    public InvalidLineException(String line) {
        super("Invalid code on line: "+line);
    }
}
