package defpackage;

import android.bluetooth.BluetoothA2dp;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothHeadset;
import android.bluetooth.BluetoothHearingAid;
import android.bluetooth.BluetoothProfile;
import android.util.Log;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class c implements BluetoothProfile.ServiceListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    private final void a(int i) {
    }

    private final void b(int i) {
    }

    @Override // android.bluetooth.BluetoothProfile.ServiceListener
    public final void onServiceConnected(int i, BluetoothProfile bluetoothProfile) {
        switch (this.a) {
            case 0:
                bluetoothProfile.getClass();
                d dVar = (d) this.b;
                o14 o14Var = dVar.a;
                BluetoothA2dp bluetoothA2dp = (BluetoothA2dp) bluetoothProfile;
                dVar.c = bluetoothA2dp;
                List<BluetoothDevice> connectedDevices = bluetoothA2dp.getConnectedDevices();
                while (true) {
                    connectedDevices.getClass();
                    if (connectedDevices.isEmpty()) {
                        dVar.b.b();
                        return;
                    }
                    BluetoothDevice bluetoothDeviceRemove = connectedDevices.remove(0);
                    qy qyVarT = o14Var.t(bluetoothDeviceRemove);
                    if (qyVarT == null) {
                        Log.w("A2dpProfile", "A2dpProfile found new device: " + bluetoothDeviceRemove);
                        qyVarT = o14Var.b(bluetoothDeviceRemove);
                    }
                    qyVarT.q(dVar, 2);
                    qyVarT.c();
                }
                break;
            case 1:
                bluetoothProfile.getClass();
                he1 he1Var = (he1) this.b;
                o14 o14Var2 = he1Var.a;
                BluetoothHeadset bluetoothHeadset = (BluetoothHeadset) bluetoothProfile;
                he1Var.c = bluetoothHeadset;
                List<BluetoothDevice> connectedDevices2 = bluetoothHeadset.getConnectedDevices();
                while (true) {
                    connectedDevices2.getClass();
                    if (connectedDevices2.isEmpty()) {
                        he1Var.b.b();
                        return;
                    }
                    BluetoothDevice bluetoothDeviceRemove2 = connectedDevices2.remove(0);
                    qy qyVarT2 = o14Var2.t(bluetoothDeviceRemove2);
                    if (qyVarT2 == null) {
                        Log.w("HeadsetProfile", "HeadsetProfile found new device: " + bluetoothDeviceRemove2);
                        qyVarT2 = o14Var2.b(bluetoothDeviceRemove2);
                    }
                    qyVarT2.q(he1Var, 2);
                    qyVarT2.c();
                }
                break;
            case 2:
                bluetoothProfile.getClass();
                ((je1) this.b).c = rc1.b(bluetoothProfile);
                BluetoothHearingAid bluetoothHearingAid = ((je1) this.b).c;
                bluetoothHearingAid.getClass();
                List connectedDevices3 = bluetoothHearingAid.getConnectedDevices();
                while (true) {
                    connectedDevices3.getClass();
                    if (connectedDevices3.isEmpty()) {
                        o14 o14Var3 = ((je1) this.b).a;
                        synchronized (o14Var3) {
                            ((xg0) o14Var3.e).Q();
                        }
                        ((je1) this.b).b.b();
                        return;
                    }
                    BluetoothDevice bluetoothDevice = (BluetoothDevice) connectedDevices3.remove(0);
                    qy qyVarT3 = ((je1) this.b).a.t(bluetoothDevice);
                    if (qyVarT3 == null) {
                        Log.d("HearingAidProfile", "HearingAidProfile found new device: " + bluetoothDevice);
                        qyVarT3 = ((je1) this.b).a.b(bluetoothDevice);
                    }
                    qyVarT3.q((je1) this.b, 2);
                    qyVarT3.c();
                }
                break;
            default:
                bluetoothProfile.getClass();
                Log.i("OpOutputChooserDialog", "BluetoothProfile.ServiceListener / onServiceConnected / profile:" + i + "  / proxy: " + bluetoothProfile);
                mj2 mj2Var = (mj2) this.b;
                synchronized (this) {
                    try {
                        if (i == 1) {
                            BluetoothHeadset bluetoothHeadset2 = (BluetoothHeadset) bluetoothProfile;
                            mj2Var.q = bluetoothHeadset2;
                            Log.i("OpOutputChooserDialog", "- Got BluetoothHeadset: " + bluetoothHeadset2);
                        } else {
                            Log.w("OpOutputChooserDialog", "Connected to non-headset bluetooth service. Not changing bluetooth headset.");
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return;
        }
    }

    @Override // android.bluetooth.BluetoothProfile.ServiceListener
    public final void onServiceDisconnected(int i) {
        switch (this.a) {
            case 0:
                return;
            case 1:
                ((he1) this.b).b.c();
                return;
            case 2:
                return;
            default:
                Log.i("OpOutputChooserDialog", "BluetoothProfile.ServiceListener / onServiceDisconnected / profile:" + i);
                mj2 mj2Var = (mj2) this.b;
                synchronized (this) {
                    mj2Var.q = null;
                    Log.i("OpOutputChooserDialog", "Lost BluetoothHeadset service. Removing all tracked devices.");
                }
                return;
        }
    }
}
