package net.iiteam.gasm.exceptions;

public class InvalidOpcodeException extends RuntimeException {
    public InvalidOpcodeException(String opcode) {
        super("Invalid opcode: "+opcode);
    }
}
