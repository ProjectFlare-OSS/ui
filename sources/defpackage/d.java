package defpackage;

import android.bluetooth.BluetoothA2dp;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothClass;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.util.Log;
import com.tombayley.volumepanel.R;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class d implements ez1 {
    public final o14 a;
    public final iz1 b;
    public BluetoothA2dp c;

    public d(Context context, o14 o14Var, iz1 iz1Var) {
        this.a = o14Var;
        this.b = iz1Var;
        BluetoothAdapter.getDefaultAdapter().getProfileProxy(context, new c(0, this), 2);
    }

    @Override // defpackage.ez1
    public final boolean a(BluetoothDevice bluetoothDevice) {
        BluetoothA2dp bluetoothA2dp = this.c;
        if (bluetoothA2dp == null) {
            return false;
        }
        return bluetoothA2dp.connect(bluetoothDevice);
    }

    @Override // defpackage.ez1
    public final boolean b() {
        return true;
    }

    @Override // defpackage.ez1
    public final int c(BluetoothDevice bluetoothDevice) {
        BluetoothA2dp bluetoothA2dp = this.c;
        if (bluetoothA2dp != null) {
            return bluetoothA2dp.getConnectionState(bluetoothDevice);
        }
        return 0;
    }

    @Override // defpackage.ez1
    public final void d(BluetoothDevice bluetoothDevice) {
        BluetoothA2dp bluetoothA2dp = this.c;
        if (bluetoothA2dp == null || bluetoothA2dp.getPriority(bluetoothDevice) >= 100) {
            return;
        }
        BluetoothA2dp bluetoothA2dp2 = this.c;
        bluetoothA2dp2.getClass();
        bluetoothA2dp2.setPriority(bluetoothDevice, 100);
    }

    @Override // defpackage.ez1
    public final boolean e(BluetoothDevice bluetoothDevice) {
        BluetoothA2dp bluetoothA2dp = this.c;
        return (bluetoothA2dp != null ? bluetoothA2dp.getPriority(bluetoothDevice) : 0) > 0;
    }

    @Override // defpackage.ez1
    public final int f(BluetoothClass bluetoothClass) {
        return R.drawable.ic_bt_headphones_a2dp;
    }

    public final void finalize() {
        Log.d("A2dpProfile", "finalize()");
        if (this.c != null) {
            try {
                BluetoothAdapter.getDefaultAdapter().closeProfileProxy(2, this.c);
                this.c = null;
            } catch (Throwable th) {
                Log.w("A2dpProfile", "Error cleaning up A2DP proxy", th);
            }
        }
    }

    public final BluetoothDevice g() {
        try {
            BluetoothA2dp bluetoothA2dp = this.c;
            if (bluetoothA2dp != null) {
                return bluetoothA2dp.getActiveDevice();
            }
        } catch (NoSuchMethodError unused) {
        }
        return null;
    }

    public final boolean h(BluetoothDevice bluetoothDevice) {
        BluetoothA2dp bluetoothA2dp = this.c;
        if (bluetoothA2dp == null) {
            return false;
        }
        return bluetoothA2dp.setActiveDevice(bluetoothDevice);
    }

    public final String toString() {
        return "A2DP";
    }
}
