package defpackage;

import android.bluetooth.BluetoothPan;
import android.bluetooth.BluetoothProfile;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class im2 implements BluetoothProfile.ServiceListener {
    public final /* synthetic */ jm2 a;

    public im2(jm2 jm2Var) {
        this.a = jm2Var;
    }

    @Override // android.bluetooth.BluetoothProfile.ServiceListener
    public final void onServiceConnected(int i, BluetoothProfile bluetoothProfile) {
        bluetoothProfile.getClass();
        this.a.b = (BluetoothPan) bluetoothProfile;
    }

    @Override // android.bluetooth.BluetoothProfile.ServiceListener
    public final void onServiceDisconnected(int i) {
    }
}
