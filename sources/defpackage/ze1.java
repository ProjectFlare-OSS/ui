package defpackage;

import android.R;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothClass;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothHidHost;
import android.bluetooth.BluetoothProfile;
import android.content.Context;
import android.telecom.Log;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ze1 implements ez1 {
    public final o14 a;
    public BluetoothHidHost b;

    public ze1(Context context, o14 o14Var, iz1 iz1Var) {
        this.a = o14Var;
        BluetoothAdapter.getDefaultAdapter().getProfileProxy(context, new ye1(this), 4);
    }

    @Override // defpackage.ez1
    public final boolean a(BluetoothDevice bluetoothDevice) {
        BluetoothHidHost bluetoothHidHost = this.b;
        if (bluetoothHidHost == null) {
            return false;
        }
        return bluetoothHidHost.connect(bluetoothDevice);
    }

    @Override // defpackage.ez1
    public final boolean b() {
        return true;
    }

    @Override // defpackage.ez1
    public final int c(BluetoothDevice bluetoothDevice) {
        BluetoothHidHost bluetoothHidHost = this.b;
        if (bluetoothHidHost != null) {
            return bluetoothHidHost.getConnectionState(bluetoothDevice);
        }
        return 0;
    }

    @Override // defpackage.ez1
    public final void d(BluetoothDevice bluetoothDevice) {
        BluetoothHidHost bluetoothHidHost = this.b;
        if (bluetoothHidHost == null || bluetoothHidHost.getPriority(bluetoothDevice) >= 100) {
            return;
        }
        BluetoothHidHost bluetoothHidHost2 = this.b;
        bluetoothHidHost2.getClass();
        bluetoothHidHost2.setPriority(bluetoothDevice, 100);
    }

    @Override // defpackage.ez1
    public final boolean e(BluetoothDevice bluetoothDevice) {
        BluetoothHidHost bluetoothHidHost = this.b;
        boolean z = false;
        if (bluetoothHidHost != null && bluetoothHidHost.getPriority(bluetoothDevice) == 0) {
            z = true;
        }
        return !z;
    }

    @Override // defpackage.ez1
    public final int f(BluetoothClass bluetoothClass) {
        int deviceClass;
        return (bluetoothClass == null || (deviceClass = bluetoothClass.getDeviceClass()) == 1344) ? R.drawable.ic_cab_done_holo_light : deviceClass == 1408 ? com.tombayley.volumepanel.R.drawable.ic_bt_pointing_hid : deviceClass != 1472 ? com.tombayley.volumepanel.R.drawable.ic_bt_misc_hid : R.drawable.ic_cab_done_holo_light;
    }

    public final void finalize() {
        Log.d("HidProfile", "finalize()", new Object[0]);
        if (this.b != null) {
            try {
                BluetoothAdapter.getDefaultAdapter().closeProfileProxy(4, (BluetoothProfile) this.b);
                this.b = null;
            } catch (Throwable th) {
                Log.w("HidProfile", "Error cleaning up HID proxy", new Object[]{th});
            }
        }
    }

    public final String toString() {
        return "HID";
    }
}
