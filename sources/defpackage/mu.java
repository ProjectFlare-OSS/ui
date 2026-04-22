package defpackage;

import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.content.Intent;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class mu implements nu {
    public final /* synthetic */ l35 a;

    public mu(l35 l35Var) {
        this.a = l35Var;
    }

    @Override // defpackage.nu
    public final void a(Context context, Intent intent, BluetoothDevice bluetoothDevice) {
        short shortExtra = intent.getShortExtra("android.bluetooth.device.extra.RSSI", Short.MIN_VALUE);
        intent.getStringExtra("android.bluetooth.device.extra.NAME");
        l35 l35Var = this.a;
        o14 o14Var = (o14) l35Var.b;
        qy qyVarT = o14Var.t(bluetoothDevice);
        if (qyVarT == null) {
            qyVarT = o14Var.b(bluetoothDevice);
            Log.d("BluetoothEventManager", "DeviceFoundHandler created new CachedBluetoothDevice: " + qyVarT);
        } else if (qyVarT.h() != 12 || qyVarT.e.isConnected()) {
            Log.d("BluetoothEventManager", "DeviceFoundHandler found existing CachedBluetoothDevice:" + qyVarT);
        } else {
            l35Var.c(qyVarT);
            Log.d("BluetoothEventManager", "DeviceFoundHandler found bonded and not connected device:" + qyVarT);
        }
        if (qyVarT.g != shortExtra) {
            qyVarT.g = shortExtra;
            qyVarT.c();
        }
        if (!qyVarT.k) {
            qyVarT.k = true;
            qyVarT.c();
        }
    }
}
