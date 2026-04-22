package defpackage;

import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class lu implements nu {
    public final /* synthetic */ int a;
    public final /* synthetic */ l35 b;

    public /* synthetic */ lu(l35 l35Var, int i) {
        this.a = i;
        this.b = l35Var;
    }

    private final void b(Context context, Intent intent, BluetoothDevice bluetoothDevice) {
        int intExtra = intent.getIntExtra("android.bluetooth.adapter.extra.STATE", Integer.MIN_VALUE);
        ((dz1) this.b.a).c(intExtra);
        l35 l35Var = this.b;
        synchronized (((ArrayList) l35Var.e)) {
            ArrayList arrayList = (ArrayList) l35Var.e;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                iu iuVar = (iu) obj;
                iuVar.getClass();
                iuVar.e(intExtra);
            }
        }
        o14 o14Var = (o14) this.b.b;
        synchronized (o14Var) {
            if (intExtra == 13) {
                try {
                    int size2 = ((ArrayList) o14Var.d).size() - 1;
                    if (size2 >= 0) {
                        while (true) {
                            int i2 = size2 - 1;
                            qy qyVar = (qy) ((ArrayList) o14Var.d).get(size2);
                            qy qyVar2 = qyVar.q;
                            if (qyVar2 != null && qyVar2.h() != 12) {
                                qyVar.q = null;
                            }
                            if (qyVar.h() != 12) {
                                if (qyVar.k) {
                                    qyVar.k = false;
                                    qyVar.c();
                                }
                                ((ArrayList) o14Var.d).remove(size2);
                            }
                            if (i2 < 0) {
                                break;
                            } else {
                                size2 = i2;
                            }
                        }
                    }
                } finally {
                }
            }
        }
    }

    private final void c(Context context, Intent intent, BluetoothDevice bluetoothDevice) {
        int i;
        if (intent.getAction() == null) {
            Log.w("BluetoothEventManager", "AudioModeChangedHandler() action is null");
            return;
        }
        l35 l35Var = this.b;
        o14 o14Var = (o14) l35Var.b;
        synchronized (o14Var) {
            ArrayList arrayList = (ArrayList) o14Var.d;
            int size = arrayList.size();
            i = 0;
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                ((qy) obj).c();
            }
        }
        synchronized (((ArrayList) l35Var.e)) {
            ArrayList arrayList2 = (ArrayList) l35Var.e;
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                ((iu) obj2).getClass();
            }
        }
    }

    private final void d(Context context, Intent intent, BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null) {
            Log.e("BluetoothEventManager", "ACTION_BOND_STATE_CHANGED with no EXTRA_DEVICE");
            return;
        }
        int intExtra = intent.getIntExtra("android.bluetooth.device.extra.BOND_STATE", Integer.MIN_VALUE);
        qy qyVarT = ((o14) this.b.b).t(bluetoothDevice);
        if (qyVarT == null) {
            Log.w("BluetoothEventManager", "Got bonding state changed for " + bluetoothDevice + ", but we have no record of that device.");
            qyVarT = ((o14) this.b.b).b(bluetoothDevice);
        }
        l35 l35Var = this.b;
        synchronized (((ArrayList) l35Var.e)) {
            ArrayList arrayList = (ArrayList) l35Var.e;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                iu iuVar = (iu) obj;
                Log.w("BluetoothEventManager", "cachedDevice :" + qyVarT.j() + " bondState : " + intExtra);
                iuVar.getClass();
                iuVar.g(qyVarT);
            }
        }
        qyVarT.p(intExtra);
        if (intExtra == 10) {
            if (qyVarT.f != 0) {
                o14 o14Var = (o14) this.b.b;
                synchronized (o14Var) {
                    try {
                        qy qyVarD = ((xg0) o14Var.e).D(qyVarT);
                        qy qyVar = qyVarT.q;
                        if (qyVar != null) {
                            qyVar.v();
                            qyVarT.q = null;
                        } else if (qyVarD != null) {
                            qyVarD.v();
                            qyVarD.q = null;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            qyVarT.j();
            int intExtra2 = intent.getIntExtra("android.bluetooth.device.extra.REASON", Integer.MIN_VALUE);
            switch (intExtra2) {
                case 1:
                case 2:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                    return;
                case 3:
                default:
                    Log.w("BluetoothEventManager", "showUnbondMessage: Not displaying any message for reason: " + intExtra2);
                    return;
            }
        }
    }

    private final void e(Context context, Intent intent, BluetoothDevice bluetoothDevice) {
        l35 l35Var = this.b;
        qy qyVarT = ((o14) l35Var.b).t(bluetoothDevice);
        int intExtra = intent.getIntExtra("android.bluetooth.adapter.extra.CONNECTION_STATE", Integer.MIN_VALUE);
        synchronized (((ArrayList) l35Var.e)) {
            ArrayList arrayList = (ArrayList) l35Var.e;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                iu iuVar = (iu) obj;
                iuVar.getClass();
                iuVar.d(qyVarT, intExtra);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x00a6, code lost:
    
        if (r9.equals("android.bluetooth.a2dp.profile.action.ACTIVE_DEVICE_CHANGED") != false) goto L49;
     */
    /* JADX WARN: Removed duplicated region for block: B:105:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x00c5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // defpackage.nu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(android.content.Context r9, android.content.Intent r10, android.bluetooth.BluetoothDevice r11) {
        /*
            Method dump skipped, instruction units count: 482
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lu.a(android.content.Context, android.content.Intent, android.bluetooth.BluetoothDevice):void");
    }
}
