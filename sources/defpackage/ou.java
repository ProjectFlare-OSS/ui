package defpackage;

import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.content.Intent;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ou implements nu {
    public final boolean a;
    public final /* synthetic */ l35 b;

    public ou(l35 l35Var, boolean z) {
        this.b = l35Var;
        this.a = z;
    }

    @Override // defpackage.nu
    public final void a(Context context, Intent intent, BluetoothDevice bluetoothDevice) {
        l35 l35Var = this.b;
        synchronized (((ArrayList) l35Var.e)) {
            ArrayList arrayList = (ArrayList) l35Var.e;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((iu) obj).getClass();
            }
        }
        o14 o14Var = (o14) this.b.b;
        boolean z = this.a;
        synchronized (o14Var) {
            if (z) {
                int size2 = ((ArrayList) o14Var.d).size() - 1;
                if (size2 >= 0) {
                    while (true) {
                        int i2 = size2 - 1;
                        qy qyVar = (qy) ((ArrayList) o14Var.d).get(size2);
                        if (qyVar.k) {
                            qyVar.k = false;
                            qyVar.c();
                        }
                        qy qyVar2 = qyVar.q;
                        if (qyVar2 != null && qyVar2.k) {
                            qyVar2.k = false;
                            qyVar2.c();
                        }
                        if (i2 < 0) {
                            break;
                        } else {
                            size2 = i2;
                        }
                    }
                }
            }
        }
    }
}
