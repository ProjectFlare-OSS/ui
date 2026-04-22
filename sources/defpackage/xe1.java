package defpackage;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothClass;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothHeadsetClient;
import android.bluetooth.BluetoothProfile;
import android.content.Context;
import android.util.Log;
import com.tombayley.volumepanel.R;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class xe1 implements ez1 {
    public final o14 a;
    public BluetoothHeadsetClient b;

    public xe1(Context context, o14 o14Var, iz1 iz1Var) {
        this.a = o14Var;
        BluetoothAdapter.getDefaultAdapter().getProfileProxy(context, new we1(this), 16);
    }

    @Override // defpackage.ez1
    public final boolean a(BluetoothDevice bluetoothDevice) {
        BluetoothHeadsetClient bluetoothHeadsetClient = this.b;
        if (bluetoothHeadsetClient == null) {
            return false;
        }
        return bluetoothHeadsetClient.connect(bluetoothDevice);
    }

    @Override // defpackage.ez1
    public final boolean b() {
        return true;
    }

    @Override // defpackage.ez1
    public final int c(BluetoothDevice bluetoothDevice) {
        BluetoothHeadsetClient bluetoothHeadsetClient = this.b;
        if (bluetoothHeadsetClient != null) {
            return bluetoothHeadsetClient.getConnectionState(bluetoothDevice);
        }
        return 0;
    }

    @Override // defpackage.ez1
    public final void d(BluetoothDevice bluetoothDevice) {
        BluetoothHeadsetClient bluetoothHeadsetClient = this.b;
        if (bluetoothHeadsetClient == null || bluetoothHeadsetClient.getPriority(bluetoothDevice) >= 100) {
            return;
        }
        BluetoothHeadsetClient bluetoothHeadsetClient2 = this.b;
        bluetoothHeadsetClient2.getClass();
        bluetoothHeadsetClient2.setPriority(bluetoothDevice, 100);
    }

    @Override // defpackage.ez1
    public final boolean e(BluetoothDevice bluetoothDevice) {
        BluetoothHeadsetClient bluetoothHeadsetClient = this.b;
        return (bluetoothHeadsetClient != null ? bluetoothHeadsetClient.getPriority(bluetoothDevice) : 0) > 0;
    }

    @Override // defpackage.ez1
    public final int f(BluetoothClass bluetoothClass) {
        return R.drawable.ic_bt_headset_hfp;
    }

    public final void finalize() {
        Log.d("HfpClientProfile", "finalize()");
        if (this.b != null) {
            try {
                BluetoothAdapter.getDefaultAdapter().closeProfileProxy(16, (BluetoothProfile) this.b);
                this.b = null;
            } catch (Throwable th) {
                Log.w("HfpClientProfile", "Error cleaning up HfpClient proxy", th);
            }
        }
    }

    public final String toString() {
        return "HEADSET_CLIENT";
    }
}
