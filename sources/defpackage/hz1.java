package defpackage;

import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class hz1 implements nu {
    public final ez1 a;
    public final /* synthetic */ iz1 b;

    public hz1(iz1 iz1Var, ez1 ez1Var) {
        this.b = iz1Var;
        this.a = ez1Var;
    }

    @Override // defpackage.nu
    public void a(Context context, Intent intent, BluetoothDevice bluetoothDevice) {
        o14 o14Var = this.b.c;
        if (bluetoothDevice == null) {
            Log.w("LocalBluetoothProfMan", "StateChangedHandler receives state-change for invalid device");
            return;
        }
        qy qyVarT = o14Var.t(bluetoothDevice);
        if (qyVarT == null) {
            Log.w("LocalBluetoothProfM", "StateChangedHandler found new device: " + bluetoothDevice);
            qyVarT = o14Var.b(bluetoothDevice);
        }
        b(intent, qyVarT);
    }

    public void b(Intent intent, qy qyVar) {
        boolean zO;
        int i = 0;
        int intExtra = intent.getIntExtra("android.bluetooth.profile.extra.STATE", 0);
        int intExtra2 = intent.getIntExtra("android.bluetooth.profile.extra.PREVIOUS_STATE", 0);
        if (intExtra == 0 && intExtra2 == 1) {
            Log.i("LocalBluetoothProfM", "Failed to connect " + this.a + " device");
        }
        je1 je1Var = this.b.n;
        if (je1Var != null && (this.a instanceof je1) && intExtra == 2) {
            long j = qyVar.f;
            if (j == 0 && j == 0) {
                je1Var.getClass();
                long jH = je1Var.h(qyVar.e);
                if (jH != 0) {
                    qyVar.f = jH;
                }
            }
        }
        qyVar.q(this.a, intExtra);
        if (qyVar.f != 0) {
            o14 o14Var = this.b.c;
            synchronized (o14Var) {
                zO = ((xg0) o14Var.e).O(qyVar, intExtra);
            }
            if (zO) {
                return;
            }
        }
        qyVar.c();
        l35 l35Var = this.b.d;
        synchronized (((ArrayList) l35Var.e)) {
            ArrayList arrayList = (ArrayList) l35Var.e;
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((iu) obj).getClass();
            }
        }
    }
}
