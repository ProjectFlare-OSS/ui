package defpackage;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothProfile;
import android.bluetooth.BluetoothSap;
import android.util.Log;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class cc3 implements BluetoothProfile.ServiceListener {
    public final /* synthetic */ dc3 a;

    public cc3(dc3 dc3Var) {
        this.a = dc3Var;
    }

    @Override // android.bluetooth.BluetoothProfile.ServiceListener
    public final void onServiceConnected(int i, BluetoothProfile bluetoothProfile) {
        bluetoothProfile.getClass();
        dc3 dc3Var = this.a;
        o14 o14Var = dc3Var.a;
        BluetoothSap bluetoothSap = (BluetoothSap) bluetoothProfile;
        dc3Var.c = bluetoothSap;
        List connectedDevices = bluetoothSap.getConnectedDevices();
        while (true) {
            connectedDevices.getClass();
            if (connectedDevices.isEmpty()) {
                dc3Var.b.b();
                return;
            }
            Object objRemove = connectedDevices.remove(0);
            objRemove.getClass();
            BluetoothDevice bluetoothDevice = (BluetoothDevice) objRemove;
            qy qyVarT = o14Var.t(bluetoothDevice);
            if (qyVarT == null) {
                Log.w("SapProfile", "SapProfile found new device: " + bluetoothDevice);
                qyVarT = o14Var.b(bluetoothDevice);
            }
            qyVarT.q(dc3Var, 2);
            qyVarT.c();
        }
    }

    @Override // android.bluetooth.BluetoothProfile.ServiceListener
    public final void onServiceDisconnected(int i) {
        this.a.b.c();
    }
}
