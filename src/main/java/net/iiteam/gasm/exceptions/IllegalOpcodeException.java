package net.iiteam.gasm.exceptions;

public class IllegalOpcodeException extends RuntimeException {
    private final byte opcode;
    private final short address;

    public IllegalOpcodeException(byte opcode, short address) {
        super(String.format("Illegal opcode 0x%02X found at 0x%04X!", opcode, address));
        this.opcode = opcode;
        this.address = address;
    }

    public byte getOpcode() {return opcode;}

    public short getAddress() {return address;}
}
