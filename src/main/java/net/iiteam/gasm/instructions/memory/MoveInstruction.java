package net.iiteam.gasm.instructions.memory;

import net.iiteam.gasm.ByteUtil;
import net.iiteam.gasm.GasmCPU;
import net.iiteam.gasm.Logger;
import net.iiteam.gasm.instructions.BaseSrcDstInstruction;

import java.nio.ByteBuffer;

/**
 * Move instruction (mov [dst] [src]) moves src to dst.
 * Destination and source can be either a register, io device or external memory.
 * @author Gabriel (gabriel@iiteam.net)
 * @since 1.0.0
 */
public class MoveInstruction extends BaseSrcDstInstruction {
    @Override
    protected void run(GasmCPU cpu, String[] args) {
        Logger.Info("Source: "+ ByteUtil.byteArrayToString(data.array()));
        if (dstAddress != -1) {
            Logger.Info("Target: mem");
            cpu.externalMemory().putBytes(dstAddress, data.array());
        } else if (dstIO != -1) {
            Logger.Info("Target: io");
            cpu.getDevice(dstIO).onDataSent(data.array());
        } else {
            Logger.Info("Target: reg");
            cpu.getRegister(dst).setBytes(data.array());
        }
    }
}
