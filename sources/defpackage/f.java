package defpackage;

import android.bluetooth.BluetoothA2dpSink;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothClass;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothProfile;
import android.content.Context;
import android.util.Log;
import com.tombayley.volumepanel.R;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class f implements ez1 {
    public final o14 a;
    public BluetoothA2dpSink b;

    public f(Context context, o14 o14Var, iz1 iz1Var) {
        this.a = o14Var;
        BluetoothAdapter.getDefaultAdapter().getProfileProxy(context, new e(this), 11);
    }

    @Override // defpackage.ez1
    public final boolean a(BluetoothDevice bluetoothDevice) {
        BluetoothA2dpSink bluetoothA2dpSink = this.b;
        if (bluetoothA2dpSink == null) {
            return false;
        }
        return bluetoothA2dpSink.connect(bluetoothDevice);
    }

    @Override // defpackage.ez1
    public final boolean b() {
        return true;
    }

    @Override // defpackage.ez1
    public final int c(BluetoothDevice bluetoothDevice) {
        BluetoothA2dpSink bluetoothA2dpSink = this.b;
        if (bluetoothA2dpSink != null) {
            return bluetoothA2dpSink.getConnectionState(bluetoothDevice);
        }
        return 0;
    }

    @Override // defpackage.ez1
    public final void d(BluetoothDevice bluetoothDevice) {
        BluetoothA2dpSink bluetoothA2dpSink = this.b;
        if (bluetoothA2dpSink == null || bluetoothA2dpSink.getPriority(bluetoothDevice) >= 100) {
            return;
        }
        BluetoothA2dpSink bluetoothA2dpSink2 = this.b;
        bluetoothA2dpSink2.getClass();
        bluetoothA2dpSink2.setPriority(bluetoothDevice, 100);
    }

    @Override // defpackage.ez1
    public final boolean e(BluetoothDevice bluetoothDevice) {
        BluetoothA2dpSink bluetoothA2dpSink = this.b;
        return (bluetoothA2dpSink != null ? bluetoothA2dpSink.getPriority(bluetoothDevice) : 0) > 0;
    }

    @Override // defpackage.ez1
    public final int f(BluetoothClass bluetoothClass) {
        return R.drawable.ic_bt_headphones_a2dp;
    }

    public final void finalize() {
        Log.d("A2dpSinkProfile", "finalize()");
        if (this.b != null) {
            try {
                BluetoothAdapter.getDefaultAdapter().closeProfileProxy(11, (BluetoothProfile) this.b);
                this.b = null;
            } catch (Throwable th) {
                Log.w("A2dpSinkProfile", "Error cleaning up A2DP proxy", th);
            }
        }
    }

    public final String toString() {
        return "A2DPSink";
    }
}
