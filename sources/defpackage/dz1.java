package defpackage;

import android.bluetooth.BluetoothAdapter;
import android.os.ParcelUuid;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class dz1 {
    public static final z51 d = new z51(7);
    public static dz1 e;
    public final BluetoothAdapter a;
    public iz1 b;
    public int c = Integer.MIN_VALUE;

    public dz1(BluetoothAdapter bluetoothAdapter) {
        this.a = bluetoothAdapter;
    }

    public final int a() {
        return this.a.getConnectionState();
    }

    public final ParcelUuid[] b() {
        return this.a.getUuids();
    }

    public final synchronized void c(int i) {
        iz1 iz1Var;
        this.c = i;
        if (i == 12 && (iz1Var = this.b) != null) {
            iz1Var.d();
            iz1Var.d.o();
        }
    }
}
