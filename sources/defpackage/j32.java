package defpackage;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothClass;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothMapClient;
import android.bluetooth.BluetoothProfile;
import android.content.Context;
import android.util.Log;
import com.tombayley.volumepanel.R;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class j32 implements ez1 {
    public final o14 a;
    public final iz1 b;
    public BluetoothMapClient c;

    public j32(Context context, o14 o14Var, iz1 iz1Var) {
        this.a = o14Var;
        this.b = iz1Var;
        BluetoothAdapter.getDefaultAdapter().getProfileProxy(context, new i32(this), 18);
    }

    @Override // defpackage.ez1
    public final boolean a(BluetoothDevice bluetoothDevice) {
        BluetoothMapClient bluetoothMapClient = this.c;
        if (bluetoothMapClient == null) {
            return false;
        }
        return bluetoothMapClient.connect(bluetoothDevice);
    }

    @Override // defpackage.ez1
    public final boolean b() {
        return true;
    }

    @Override // defpackage.ez1
    public final int c(BluetoothDevice bluetoothDevice) {
        BluetoothMapClient bluetoothMapClient = this.c;
        if (bluetoothMapClient != null) {
            return bluetoothMapClient.getConnectionState(bluetoothDevice);
        }
        return 0;
    }

    @Override // defpackage.ez1
    public final void d(BluetoothDevice bluetoothDevice) {
        BluetoothMapClient bluetoothMapClient = this.c;
        if (bluetoothMapClient == null || bluetoothMapClient.getPriority(bluetoothDevice) >= 100) {
            return;
        }
        BluetoothMapClient bluetoothMapClient2 = this.c;
        bluetoothMapClient2.getClass();
        bluetoothMapClient2.setPriority(bluetoothDevice, 100);
    }

    @Override // defpackage.ez1
    public final boolean e(BluetoothDevice bluetoothDevice) {
        BluetoothMapClient bluetoothMapClient = this.c;
        return (bluetoothMapClient != null ? bluetoothMapClient.getPriority(bluetoothDevice) : 0) > 0;
    }

    @Override // defpackage.ez1
    public final int f(BluetoothClass bluetoothClass) {
        return R.drawable.ic_bt_cellphone;
    }

    public final void finalize() {
        Log.d("MapClientProfile", "finalize()");
        if (this.c != null) {
            try {
                BluetoothAdapter.getDefaultAdapter().closeProfileProxy(18, (BluetoothProfile) this.c);
                this.c = null;
            } catch (Throwable th) {
                Log.w("MapClientProfile", "Error cleaning up MAP Client proxy", th);
            }
        }
    }

    public final String toString() {
        return "MAP Client";
    }
}
