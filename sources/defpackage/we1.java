package defpackage;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothHeadsetClient;
import android.bluetooth.BluetoothProfile;
import android.util.Log;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class we1 implements BluetoothProfile.ServiceListener {
    public final /* synthetic */ xe1 a;

    public we1(xe1 xe1Var) {
        this.a = xe1Var;
    }

    @Override // android.bluetooth.BluetoothProfile.ServiceListener
    public final void onServiceConnected(int i, BluetoothProfile bluetoothProfile) {
        bluetoothProfile.getClass();
        xe1 xe1Var = this.a;
        o14 o14Var = xe1Var.a;
        BluetoothHeadsetClient bluetoothHeadsetClient = (BluetoothHeadsetClient) bluetoothProfile;
        xe1Var.b = bluetoothHeadsetClient;
        List connectedDevices = bluetoothHeadsetClient.getConnectedDevices();
        while (!connectedDevices.isEmpty()) {
            Object objRemove = connectedDevices.remove(0);
            objRemove.getClass();
            BluetoothDevice bluetoothDevice = (BluetoothDevice) objRemove;
            qy qyVarT = o14Var.t(bluetoothDevice);
            if (qyVarT == null) {
                Log.w("HfpClientProfile", "HfpClient profile found new device: " + bluetoothDevice);
                qyVarT = o14Var.b(bluetoothDevice);
            }
            qyVarT.q(xe1Var, 2);
            qyVarT.c();
        }
    }

    @Override // android.bluetooth.BluetoothProfile.ServiceListener
    public final void onServiceDisconnected(int i) {
    }
}
