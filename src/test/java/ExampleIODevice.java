import net.iiteam.gasm.Logger;
import net.iiteam.gasm.api.IODevice;

import java.nio.ByteBuffer;

public class ExampleIODevice implements IODevice {
    public boolean gotOutput = false;
    public boolean gotInput = false;

    @Override
    public void onDataSent(byte[] data) {
        StringBuilder str = new StringBuilder();
        for (byte b : data)
            str.append(String.format("0x%02X ", b));

        Logger.Info("IO Device received bytes: "+ str);
        gotOutput = true;
    }

    @Override
    public byte[] onDataRequested() {
        gotInput = true;
        return ByteBuffer.allocate(4).putInt(5).array();
    }
}
