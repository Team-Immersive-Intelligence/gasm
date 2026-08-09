package net.iiteam.gasm.devices;

import net.iiteam.gasm.Bus;
import net.iiteam.gasm.api.AddressableDevice;
import net.iiteam.gasm.exceptions.IllegalOpcodeException;
import net.iiteam.gasm.instruction.BaseInstruction;
import net.iiteam.gasm.instruction.InstructionParser;
import net.iiteam.gasm.instruction.InstructionRegistry;
import net.iiteam.gasm.logging.LoggingScope;
import net.iiteam.gasm.util.BitUtil;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

public class CPU {
    public enum StatusFlags {
        CARRY((byte)(1)),
        ZERO((byte)(1<<1)),
        INTERRUPT((byte)(1<<3)),
        DECIMAL((byte)(1<<4)),
        BREAK((byte)(1<<5)),
        OVERFLOW((byte)(1<<6)),
        NEGATIVE((byte)(1<<7));

        public final byte shift;

        StatusFlags(byte shift) {
            this.shift = shift;
        }
    }

    public static LoggingScope SCOPE = new LoggingScope("CPU");

    /* Registers */
    private byte stackPointer = 0x00;
    private short programCounter = 0x0000;
    private byte accumulator = 0x00;
    private byte xreg = 0x00;
    private byte yreg = 0x00;
    private byte sreg = 0x00;

    /* Misc */
    private BaseInstruction currentInstruction = null;
    private ByteBuffer instructionArgs = null;

    public void push(byte value) {
        Bus.putOntoBus((short)(0x0100 | stackPointer), value);
        stackPointer++;
    }

    public byte pop() {
        stackPointer--;
        return Bus.getFromBus((short)(0x0100 | stackPointer));
    }

    public void storeAcc(byte value) {
        if (value == 0x00) setFlag(StatusFlags.ZERO);
        else  clearFlag(StatusFlags.ZERO);

        if ((value & (byte)0x80) == (byte)0x80) setFlag(StatusFlags.NEGATIVE);
        else clearFlag(StatusFlags.NEGATIVE);

        accumulator = value;
    }

    public byte getAcc() {
        System.out.printf("Fetching 0x%02X from acc%n", accumulator);
        return accumulator;
    }

    public void storeX(byte value) {
        if (value == 0x00) setFlag(StatusFlags.ZERO);
        else  clearFlag(StatusFlags.ZERO);

        if ((value & (byte)0x80) == (byte)0x80) setFlag(StatusFlags.NEGATIVE);
        else clearFlag(StatusFlags.NEGATIVE);
        xreg = value;
    }

    public byte getX() {
        return xreg;
    }

    public void storeY(byte value) {
        if (value == 0x00) setFlag(StatusFlags.ZERO);
        else  clearFlag(StatusFlags.ZERO);

        if ((value & (byte)0x80) == (byte)0x80) setFlag(StatusFlags.NEGATIVE);
        else clearFlag(StatusFlags.NEGATIVE);
        yreg = value;
    }

    public byte getY() {
        return yreg;
    }

    public void storeSReg(byte value) {
        sreg = value;
    }

    public byte getSReg() {
        return sreg;
    }

    public void setFlag(StatusFlags flag) {
        sreg |= flag.shift;
    }

    public boolean flagSet(StatusFlags flag) {
        return (sreg & flag.shift) != 0;
    }

    public void clearFlag(StatusFlags flag) {
        sreg &= (byte)(~flag.shift);
    }

    public void setPC(short pc) {
        programCounter = pc;
    }

    public short getPC() {
        return programCounter;
    }

    public void irq() {
        setFlag(StatusFlags.INTERRUPT);
        byte[] pc;

        // If we have an instruction haning then we save pc back at the instruction
        // doing a sort of "rollback"
        if (currentInstruction != null) {
            pc = BitUtil.disassembleAddress((short)(programCounter-1-instructionArgs.position()));
            currentInstruction = null;
        } else {
            pc = BitUtil.disassembleAddress(programCounter);
        }

        push(pc[1]);
        push(pc[0]);
        push(sreg);

        byte[] newPc = new byte[2];
        newPc[0] = Bus.getFromBus((short)0xFFFE);
        newPc[1] = Bus.getFromBus((short)0xFFFF);
        programCounter = BitUtil.assembleAddress(newPc);
    }

    public void reset() {
        accumulator = 0x00;
        stackPointer = 0x00;
        sreg = 0x00;

        // Get low and high byte for our PC reset vector
        // We grab FFFC and FFFD as LLHH byte and
        // construct final address as HHLL
        byte low = Bus.getFromBus((short)0xFFFC);
        byte high = Bus.getFromBus((short)0xFFFD);
        programCounter = 0;
        programCounter |= high;
        programCounter <<= 8;
        programCounter |= low;

        System.out.println("PC: "+String.format("0x%04X", programCounter));
    }

    public void cycle()
    {
        /* We ignore entering range 0xFFFA-0xFFFF as those are reserved vectors */
        if ((programCounter & 0xFFF8) == 0xFFF8 && (programCounter & 0x0007) >= 2) return;

        byte val = Bus.getFromBus(programCounter++);
        if (currentInstruction == null) {
            // No instruction so we will try to parse this as an opcode
            currentInstruction = InstructionParser.findInstruction(val);
            if (currentInstruction == null) throw new IllegalOpcodeException(val, (short)(programCounter-1));
            if (currentInstruction.argCount() == 0) {
                currentInstruction.execute(this, null);
                currentInstruction = null;
            } else {
                instructionArgs = ByteBuffer.allocate(currentInstruction.argCount());
            }
        } else {
            // We already have an instruction so we treat bytes as args.
            if (instructionArgs.position() + 1 >= currentInstruction.argCount()) {
                instructionArgs.put(val);

                currentInstruction.execute(this, instructionArgs.array());

                instructionArgs.clear();
                currentInstruction = null;
            } else {
                instructionArgs.put(val);
            }
        }
    }
}
