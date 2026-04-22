package defpackage;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothClass;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothHearingAid;
import android.content.Context;
import android.util.Log;
import com.tombayley.volumepanel.R;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class je1 implements ez1 {
    public final o14 a;
    public final iz1 b;
    public BluetoothHearingAid c;

    public je1(Context context, o14 o14Var, iz1 iz1Var) {
        this.a = o14Var;
        this.b = iz1Var;
        BluetoothAdapter.getDefaultAdapter().getProfileProxy(context, new c(2, this), 21);
    }

    @Override // defpackage.ez1
    public final boolean a(BluetoothDevice bluetoothDevice) {
        BluetoothHearingAid bluetoothHearingAid = this.c;
        if (bluetoothHearingAid == null) {
            return false;
        }
        return bluetoothHearingAid.connect(bluetoothDevice);
    }

    @Override // defpackage.ez1
    public final boolean b() {
        return true;
    }

    @Override // defpackage.ez1
    public final int c(BluetoothDevice bluetoothDevice) {
        BluetoothHearingAid bluetoothHearingAid = this.c;
        if (bluetoothHearingAid != null) {
            return bluetoothHearingAid.getConnectionState(bluetoothDevice);
        }
        return 0;
    }

    @Override // defpackage.ez1
    public final void d(BluetoothDevice bluetoothDevice) {
        BluetoothHearingAid bluetoothHearingAid = this.c;
        if (bluetoothHearingAid == null || bluetoothHearingAid.getPriority(bluetoothDevice) >= 100) {
            return;
        }
        BluetoothHearingAid bluetoothHearingAid2 = this.c;
        bluetoothHearingAid2.getClass();
        bluetoothHearingAid2.setPriority(bluetoothDevice, 100);
    }

    @Override // defpackage.ez1
    public final boolean e(BluetoothDevice bluetoothDevice) {
        BluetoothHearingAid bluetoothHearingAid = this.c;
        return (bluetoothHearingAid != null ? bluetoothHearingAid.getPriority(bluetoothDevice) : 0) > 0;
    }

    @Override // defpackage.ez1
    public final int f(BluetoothClass bluetoothClass) {
        return R.drawable.ic_bt_hearing_aid;
    }

    public final void finalize() {
        Log.d("HearingAidProfile", "finalize()");
        if (this.c != null) {
            try {
                BluetoothAdapter.getDefaultAdapter().closeProfileProxy(21, this.c);
                this.c = null;
            } catch (Throwable th) {
                Log.w("HearingAidProfile", "Error cleaning up Hearing Aid proxy", th);
            }
        }
    }

    public final List g() {
        List activeDevices = null;
        try {
            BluetoothHearingAid bluetoothHearingAid = this.c;
            if (bluetoothHearingAid != null) {
                activeDevices = bluetoothHearingAid.getActiveDevices();
            }
        } catch (NoSuchMethodError unused) {
        }
        return activeDevices == null ? new ArrayList() : activeDevices;
    }

    public final long h(BluetoothDevice bluetoothDevice) {
        try {
            BluetoothHearingAid bluetoothHearingAid = this.c;
            if (bluetoothHearingAid != null) {
                return bluetoothHearingAid.getHiSyncId(bluetoothDevice);
            }
        } catch (SecurityException unused) {
        }
        return 0L;
    }

    public final boolean i(BluetoothDevice bluetoothDevice) {
        BluetoothHearingAid bluetoothHearingAid = this.c;
        if (bluetoothHearingAid == null) {
            return false;
        }
        return bluetoothHearingAid.setActiveDevice(bluetoothDevice);
    }

    public final String toString() {
        return "HearingAid";
    }
}
