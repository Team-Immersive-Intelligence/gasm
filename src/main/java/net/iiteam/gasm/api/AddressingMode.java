package net.iiteam.gasm.api;

/**
 * Possible addressing modes of an instruction
 * @author Gabriel (gabriel@iiteam.net)
 * @since 2.0.0
 * @version 1.0.0
 */
public enum AddressingMode {
    /**
     * Instruction takes an absolute address. Example: lda $LLHH
     * where LL are low bytes and HH are high bytes.
     */
    ABSOLUTE,
    /**
     * Instruction takes an address relative to PC
     * that is PC + signed offset BB.
     * Example: bne $BB
     */
    RELATIVE,
    /**
     * Instruction takes a raw byte BB. Example: lda #$BB
     */
    IMMEDIATE,
    /**
     * Instruction does not take any addresses.
     * Example: pha
     */
    IMPLIED,
}
