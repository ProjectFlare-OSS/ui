package defpackage;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothClass;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothPan;
import android.bluetooth.BluetoothProfile;
import android.content.Context;
import android.util.Log;
import com.tombayley.volumepanel.R;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class jm2 implements ez1 {
    public final HashMap a = new HashMap();
    public BluetoothPan b;

    public jm2(Context context) {
        BluetoothAdapter.getDefaultAdapter().getProfileProxy(context, new im2(this), 5);
    }

    @Override // defpackage.ez1
    public final boolean a(BluetoothDevice bluetoothDevice) {
        BluetoothPan bluetoothPan = this.b;
        if (bluetoothPan == null) {
            return false;
        }
        List<BluetoothDevice> connectedDevices = bluetoothPan.getConnectedDevices();
        if (connectedDevices != null) {
            for (BluetoothDevice bluetoothDevice2 : connectedDevices) {
                BluetoothPan bluetoothPan2 = this.b;
                bluetoothPan2.getClass();
                bluetoothPan2.disconnect(bluetoothDevice2);
            }
        }
        BluetoothPan bluetoothPan3 = this.b;
        bluetoothPan3.getClass();
        return bluetoothPan3.connect(bluetoothDevice);
    }

    @Override // defpackage.ez1
    public final boolean b() {
        return false;
    }

    @Override // defpackage.ez1
    public final int c(BluetoothDevice bluetoothDevice) {
        BluetoothPan bluetoothPan = this.b;
        if (bluetoothPan != null) {
            return bluetoothPan.getConnectionState(bluetoothDevice);
        }
        return 0;
    }

    @Override // defpackage.ez1
    public final void d(BluetoothDevice bluetoothDevice) {
    }

    @Override // defpackage.ez1
    public final boolean e(BluetoothDevice bluetoothDevice) {
        return true;
    }

    @Override // defpackage.ez1
    public final int f(BluetoothClass bluetoothClass) {
        return R.drawable.ic_bt_network_pan;
    }

    public final void finalize() {
        Log.d("PanProfile", "finalize()");
        if (this.b != null) {
            try {
                BluetoothAdapter.getDefaultAdapter().closeProfileProxy(5, (BluetoothProfile) this.b);
                this.b = null;
            } catch (Throwable th) {
                Log.w("PanProfile", "Error cleaning up PAN proxy", th);
            }
        }
    }

    public final String toString() {
        return "PAN";
    }
}
