package defpackage;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothMapClient;
import android.bluetooth.BluetoothProfile;
import android.util.Log;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class i32 implements BluetoothProfile.ServiceListener {
    public final /* synthetic */ j32 a;

    public i32(j32 j32Var) {
        this.a = j32Var;
    }

    @Override // android.bluetooth.BluetoothProfile.ServiceListener
    public final void onServiceConnected(int i, BluetoothProfile bluetoothProfile) {
        bluetoothProfile.getClass();
        j32 j32Var = this.a;
        o14 o14Var = j32Var.a;
        BluetoothMapClient bluetoothMapClient = (BluetoothMapClient) bluetoothProfile;
        j32Var.c = bluetoothMapClient;
        List connectedDevices = bluetoothMapClient.getConnectedDevices();
        while (true) {
            connectedDevices.getClass();
            if (connectedDevices.isEmpty()) {
                j32Var.b.b();
                return;
            }
            Object objRemove = connectedDevices.remove(0);
            objRemove.getClass();
            BluetoothDevice bluetoothDevice = (BluetoothDevice) objRemove;
            qy qyVarT = o14Var.t(bluetoothDevice);
            if (qyVarT == null) {
                Log.w("MapClientProfile", "MapProfile found new device: " + bluetoothDevice);
                qyVarT = o14Var.b(bluetoothDevice);
            }
            qyVarT.q(j32Var, 2);
            qyVarT.c();
        }
    }

    @Override // android.bluetooth.BluetoothProfile.ServiceListener
    public final void onServiceDisconnected(int i) {
        this.a.b.c();
    }
}
