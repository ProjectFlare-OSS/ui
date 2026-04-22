package defpackage;

import android.bluetooth.BluetoothAdapter;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ku implements iu {
    public final o14 a;
    public final Handler b;
    public final ju c;
    public final ArrayList d;
    public final WeakHashMap e;
    public int f;
    public boolean g;

    public ku(Looper looper, o14 o14Var) {
        int i;
        this.a = o14Var;
        this.b = new Handler(looper);
        Looper mainLooper = Looper.getMainLooper();
        mainLooper.getClass();
        this.c = new ju(this, mainLooper);
        this.d = new ArrayList();
        this.e = new WeakHashMap();
        if (o14Var != null) {
            l35 l35Var = (l35) o14Var.d;
            synchronized (((ArrayList) l35Var.e)) {
                ((ArrayList) l35Var.e).add(this);
            }
            iz1 iz1Var = (iz1) o14Var.e;
            iz1Var.getClass();
            iz1Var.q.add(this);
            dz1 dz1Var = (dz1) o14Var.b;
            synchronized (dz1Var) {
                BluetoothAdapter bluetoothAdapter = dz1Var.a;
                if (bluetoothAdapter.getState() != dz1Var.c) {
                    dz1Var.c(bluetoothAdapter.getState());
                }
                i = dz1Var.c;
            }
            e(i);
        }
    }

    public static String h(int i) {
        return i == 0 ? "DISCONNECTED" : i == 1 ? "CONNECTING" : i == 2 ? "CONNECTED" : i == 3 ? "DISCONNECTING" : pk4.l(i, "UNKNOWN(", ")");
    }

    @Override // defpackage.iu
    public final void a(qy qyVar) {
        Log.d("BluetoothController", "DeviceDeleted=".concat(qyVar != null ? qyVar.f() : "null"));
        this.e.remove(qyVar);
        i();
        this.c.sendEmptyMessage(1);
    }

    @Override // defpackage.iu
    public final void b(qy qyVar) {
        Log.d("BluetoothController", "DeviceAdded=".concat(qyVar.f()));
        synchronized (qyVar.l) {
            qyVar.l.add(this);
        }
        i();
        this.c.sendEmptyMessage(1);
    }

    @Override // defpackage.iu
    public final void c(qy qyVar, int i) {
        Log.d("BluetoothController", "ACLConnectionStateChanged=" + qyVar.f() + " " + h(i));
        this.e.remove(qyVar);
        i();
        this.c.sendEmptyMessage(2);
    }

    @Override // defpackage.iu
    public final void d(qy qyVar, int i) {
        StringBuilder sb = new StringBuilder("ConnectionStateChanged=");
        sb.append(qyVar != null ? qyVar.f() : "null");
        sb.append(" ");
        sb.append(h(i));
        Log.d("BluetoothController", sb.toString());
        this.e.remove(qyVar);
        i();
        this.c.sendEmptyMessage(2);
    }

    @Override // defpackage.iu
    public final void e(int i) {
        Log.d("BluetoothController", "BluetoothStateChanged=".concat(h(i)));
        this.g = i == 12 || i == 11;
        i();
        this.c.sendEmptyMessage(2);
    }

    @Override // defpackage.iu
    public final void f(qy qyVar, int i) {
        Log.d("BluetoothController", "onActiveDeviceChanged= " + qyVar + ", bluetoothProfile:" + i);
        this.c.sendEmptyMessage(5);
    }

    @Override // defpackage.iu
    public final void g(qy qyVar) {
        Log.d("BluetoothController", "DeviceBondStateChanged=".concat(qyVar.f()));
        this.e.remove(qyVar);
        i();
        this.c.sendEmptyMessage(1);
    }

    public final void i() {
        ArrayList arrayList;
        o14 o14Var;
        dz1 dz1Var;
        ArrayList arrayList2 = this.d;
        o14 o14Var2 = this.a;
        int i = 0;
        int iA = (o14Var2 == null || (dz1Var = (dz1) o14Var2.b) == null) ? 0 : dz1Var.a();
        arrayList2.clear();
        if (o14Var2 == null || (o14Var = (o14) o14Var2.c) == null) {
            arrayList = null;
        } else {
            synchronized (o14Var) {
                arrayList = new ArrayList((ArrayList) o14Var.d);
            }
        }
        arrayList.getClass();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            qy qyVar = (qy) obj;
            int i3 = qyVar.i();
            if (i3 > iA) {
                iA = i3;
            }
            if (qyVar.l()) {
                arrayList2.add(qyVar);
            }
        }
        if (arrayList2.isEmpty() && iA == 2) {
            Log.d("BluetoothController", "update state to DISCONNECTED");
        } else {
            i = iA;
        }
        int i4 = this.f;
        boolean zIsEmpty = arrayList2.isEmpty();
        StringBuilder sbV = s82.v(i, i, "updateConnected: ", " to ", ", connection:");
        sbV.append(i4);
        sbV.append(", empty:");
        sbV.append(zIsEmpty);
        Log.d("BluetoothController", sbV.toString());
        if (i != this.f) {
            this.f = i;
            this.c.sendEmptyMessage(2);
        }
    }
}
