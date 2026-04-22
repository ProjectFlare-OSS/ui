package defpackage;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothHidHost;
import android.bluetooth.BluetoothProfile;
import android.telecom.Log;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ye1 implements BluetoothProfile.ServiceListener {
    public final /* synthetic */ ze1 a;

    public ye1(ze1 ze1Var) {
        this.a = ze1Var;
    }

    @Override // android.bluetooth.BluetoothProfile.ServiceListener
    public final void onServiceConnected(int i, BluetoothProfile bluetoothProfile) {
        List arrayList;
        bluetoothProfile.getClass();
        ze1 ze1Var = this.a;
        o14 o14Var = ze1Var.a;
        BluetoothHidHost bluetoothHidHost = (BluetoothHidHost) bluetoothProfile;
        ze1Var.b = bluetoothHidHost;
        try {
            arrayList = bluetoothHidHost.getConnectedDevices();
        } catch (SecurityException e) {
            if (mj2.J != null) {
                s42.d(e);
            }
            arrayList = new ArrayList();
        }
        while (true) {
            arrayList.getClass();
            if (arrayList.isEmpty()) {
                return;
            }
            Object objRemove = arrayList.remove(0);
            objRemove.getClass();
            BluetoothDevice bluetoothDevice = (BluetoothDevice) objRemove;
            qy qyVarT = o14Var.t(bluetoothDevice);
            if (qyVarT == null) {
                Log.w("HidProfile", "HidProfile found new device: " + bluetoothDevice, new Object[0]);
                qyVarT = o14Var.b(bluetoothDevice);
            }
            qyVarT.q(ze1Var, 2);
            qyVarT.c();
        }
    }

    @Override // android.bluetooth.BluetoothProfile.ServiceListener
    public final void onServiceDisconnected(int i) {
    }
}
