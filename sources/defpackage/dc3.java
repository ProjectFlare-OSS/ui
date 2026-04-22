package defpackage;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothClass;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothProfile;
import android.bluetooth.BluetoothSap;
import android.content.Context;
import android.util.Log;
import com.tombayley.volumepanel.R;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class dc3 implements ez1 {
    public final o14 a;
    public final iz1 b;
    public BluetoothSap c;

    public dc3(Context context, o14 o14Var, iz1 iz1Var) {
        this.a = o14Var;
        this.b = iz1Var;
        BluetoothAdapter.getDefaultAdapter().getProfileProxy(context, new cc3(this), 10);
    }

    @Override // defpackage.ez1
    public final boolean a(BluetoothDevice bluetoothDevice) {
        BluetoothSap bluetoothSap = this.c;
        if (bluetoothSap == null) {
            return false;
        }
        return bluetoothSap.connect(bluetoothDevice);
    }

    @Override // defpackage.ez1
    public final boolean b() {
        return true;
    }

    @Override // defpackage.ez1
    public final int c(BluetoothDevice bluetoothDevice) {
        BluetoothSap bluetoothSap = this.c;
        if (bluetoothSap != null) {
            return bluetoothSap.getConnectionState(bluetoothDevice);
        }
        return 0;
    }

    @Override // defpackage.ez1
    public final void d(BluetoothDevice bluetoothDevice) {
        BluetoothSap bluetoothSap = this.c;
        if (bluetoothSap == null || bluetoothSap.getPriority(bluetoothDevice) >= 100) {
            return;
        }
        BluetoothSap bluetoothSap2 = this.c;
        bluetoothSap2.getClass();
        bluetoothSap2.setPriority(bluetoothDevice, 100);
    }

    @Override // defpackage.ez1
    public final boolean e(BluetoothDevice bluetoothDevice) {
        BluetoothSap bluetoothSap = this.c;
        return (bluetoothSap != null ? bluetoothSap.getPriority(bluetoothDevice) : 0) > 0;
    }

    @Override // defpackage.ez1
    public final int f(BluetoothClass bluetoothClass) {
        return R.drawable.ic_bt_cellphone;
    }

    public final void finalize() {
        Log.d("SapProfile", "finalize()");
        if (this.c != null) {
            try {
                BluetoothAdapter.getDefaultAdapter().closeProfileProxy(10, (BluetoothProfile) this.c);
                this.c = null;
            } catch (Throwable th) {
                Log.w("SapProfile", "Error cleaning up SAP proxy", th);
            }
        }
    }

    public final String toString() {
        return "SAP";
    }
}
