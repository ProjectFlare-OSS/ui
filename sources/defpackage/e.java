package defpackage;

import android.bluetooth.BluetoothA2dpSink;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothProfile;
import android.util.Log;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class e implements BluetoothProfile.ServiceListener {
    public final /* synthetic */ f a;

    public e(f fVar) {
        this.a = fVar;
    }

    @Override // android.bluetooth.BluetoothProfile.ServiceListener
    public final void onServiceConnected(int i, BluetoothProfile bluetoothProfile) {
        bluetoothProfile.getClass();
        f fVar = this.a;
        o14 o14Var = fVar.a;
        BluetoothA2dpSink bluetoothA2dpSink = (BluetoothA2dpSink) bluetoothProfile;
        fVar.b = bluetoothA2dpSink;
        List connectedDevices = bluetoothA2dpSink.getConnectedDevices();
        while (true) {
            connectedDevices.getClass();
            if (connectedDevices.isEmpty()) {
                return;
            }
            Object objRemove = connectedDevices.remove(0);
            objRemove.getClass();
            BluetoothDevice bluetoothDevice = (BluetoothDevice) objRemove;
            qy qyVarT = o14Var.t(bluetoothDevice);
            if (qyVarT == null) {
                Log.w("A2dpSinkProfile", "A2dpSinkProfile found new device: " + bluetoothDevice);
                qyVarT = o14Var.b(bluetoothDevice);
            }
            qyVarT.q(fVar, 2);
            qyVarT.c();
        }
    }

    @Override // android.bluetooth.BluetoothProfile.ServiceListener
    public final void onServiceDisconnected(int i) {
    }
}
