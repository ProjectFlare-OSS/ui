package defpackage;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothClass;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothHeadset;
import android.content.Context;
import android.util.Log;
import com.tombayley.volumepanel.R;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class he1 implements ez1 {
    public final o14 a;
    public final iz1 b;
    public BluetoothHeadset c;

    public he1(Context context, o14 o14Var, iz1 iz1Var) {
        this.a = o14Var;
        this.b = iz1Var;
        BluetoothAdapter.getDefaultAdapter().getProfileProxy(context, new c(1, this), 1);
    }

    @Override // defpackage.ez1
    public final boolean a(BluetoothDevice bluetoothDevice) {
        BluetoothHeadset bluetoothHeadset = this.c;
        if (bluetoothHeadset == null) {
            return false;
        }
        return bluetoothHeadset.connect(bluetoothDevice);
    }

    @Override // defpackage.ez1
    public final boolean b() {
        return true;
    }

    @Override // defpackage.ez1
    public final int c(BluetoothDevice bluetoothDevice) {
        BluetoothHeadset bluetoothHeadset = this.c;
        if (bluetoothHeadset != null) {
            return bluetoothHeadset.getConnectionState(bluetoothDevice);
        }
        return 0;
    }

    @Override // defpackage.ez1
    public final void d(BluetoothDevice bluetoothDevice) {
        BluetoothHeadset bluetoothHeadset = this.c;
        if (bluetoothHeadset == null || bluetoothHeadset.getPriority(bluetoothDevice) >= 100) {
            return;
        }
        BluetoothHeadset bluetoothHeadset2 = this.c;
        bluetoothHeadset2.getClass();
        bluetoothHeadset2.setConnectionPolicy(bluetoothDevice, 100);
    }

    @Override // defpackage.ez1
    public final boolean e(BluetoothDevice bluetoothDevice) {
        BluetoothHeadset bluetoothHeadset = this.c;
        return (bluetoothHeadset != null ? bluetoothHeadset.getPriority(bluetoothDevice) : 0) > 0;
    }

    @Override // defpackage.ez1
    public final int f(BluetoothClass bluetoothClass) {
        return R.drawable.ic_bt_headset_hfp;
    }

    public final void finalize() {
        Log.d("HeadsetProfile", "finalize()");
        if (this.c != null) {
            try {
                BluetoothAdapter.getDefaultAdapter().closeProfileProxy(1, this.c);
                this.c = null;
            } catch (Throwable th) {
                Log.w("HeadsetProfile", "Error cleaning up HID proxy", th);
            }
        }
    }

    public final BluetoothDevice g() {
        try {
            BluetoothHeadset bluetoothHeadset = this.c;
            if (bluetoothHeadset != null) {
                return bluetoothHeadset.getActiveDevice();
            }
            return null;
        } catch (NoSuchMethodError e) {
            if (mj2.J == null) {
                return null;
            }
            s42.d(e);
            return null;
        }
    }

    public final boolean h(BluetoothDevice bluetoothDevice) {
        BluetoothHeadset bluetoothHeadset = this.c;
        if (bluetoothHeadset == null) {
            return false;
        }
        return bluetoothHeadset.setActiveDevice(bluetoothDevice);
    }

    public final String toString() {
        return "HEADSET";
    }
}
