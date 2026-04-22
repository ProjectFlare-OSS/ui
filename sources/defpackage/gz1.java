package defpackage;

import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class gz1 extends hz1 {
    @Override // defpackage.hz1, defpackage.nu
    public final void a(Context context, Intent intent, BluetoothDevice bluetoothDevice) {
        jm2 jm2Var = (jm2) this.a;
        int intExtra = intent.getIntExtra("android.bluetooth.pan.extra.LOCAL_ROLE", 0);
        if (bluetoothDevice != null) {
            jm2Var.a.put(bluetoothDevice, Integer.valueOf(intExtra));
        }
        super.a(context, intent, bluetoothDevice);
    }
}
