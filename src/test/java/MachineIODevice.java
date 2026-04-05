import net.iiteam.gasm.api.IODevice;

import java.nio.ByteBuffer;

public class MachineIODevice implements IODevice {
    int recv = 0;

    @Override
    public void onDataSent(byte[] data) {
        recv = ByteBuffer.wrap(data).getInt() + 15;
    }

    @Override
    public byte[] onDataRequested() {
        return ByteBuffer.allocate(4).putInt(recv).array();
    }
}
