package defpackage;

import android.content.ComponentName;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class em implements Handler.Callback {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ em(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        ComponentName componentName = null;
        switch (this.a) {
            case 0:
                gm gmVar = (gm) message.obj;
                if (gmVar.d == null) {
                    gmVar.d = gmVar.a.inflate(gmVar.c, (ViewGroup) null, false);
                }
                hm hmVar = (hm) ((s15) this.b).d;
                gmVar.e.a(gmVar.d);
                hmVar.getClass();
                gmVar.e = null;
                gmVar.a = null;
                gmVar.b = null;
                gmVar.c = 0;
                gmVar.d = null;
                hmVar.b.c(gmVar);
                return true;
            case 1:
                if (message.what != 0) {
                    return false;
                }
                o14 o14Var = (o14) this.b;
                xn3 xn3Var = (xn3) message.obj;
                synchronized (o14Var.b) {
                    if (((xn3) o14Var.d) == xn3Var || ((xn3) o14Var.e) == xn3Var) {
                        o14Var.o(xn3Var, 2);
                    }
                    break;
                }
                return true;
            default:
                int i = message.what;
                if (i == 0) {
                    vu5 vu5Var = (vu5) this.b;
                    synchronized (vu5Var.d) {
                        try {
                            kq5 kq5Var = (kq5) message.obj;
                            ur5 ur5Var = (ur5) vu5Var.d.get(kq5Var);
                            if (ur5Var != null && ur5Var.a.isEmpty()) {
                                if (ur5Var.c) {
                                    kq5 kq5Var2 = ur5Var.e;
                                    vu5 vu5Var2 = ur5Var.g;
                                    vu5Var2.f.removeMessages(1, kq5Var2);
                                    vu5Var2.g.v(vu5Var2.e, ur5Var);
                                    ur5Var.c = false;
                                    ur5Var.b = 2;
                                }
                                vu5Var.d.remove(kq5Var);
                            }
                        } finally {
                        }
                        break;
                    }
                    return true;
                }
                if (i != 1) {
                    return false;
                }
                vu5 vu5Var3 = (vu5) this.b;
                synchronized (vu5Var3.d) {
                    try {
                        kq5 kq5Var3 = (kq5) message.obj;
                        ur5 ur5Var2 = (ur5) vu5Var3.d.get(kq5Var3);
                        if (ur5Var2 != null && ur5Var2.b == 3) {
                            String strValueOf = String.valueOf(kq5Var3);
                            StringBuilder sb = new StringBuilder(strValueOf.length() + 47);
                            sb.append("Timeout waiting for ServiceConnection callback ");
                            sb.append(strValueOf);
                            Log.e("GmsClientSupervisor", sb.toString(), new Exception());
                            ComponentName componentName2 = ur5Var2.f;
                            if (componentName2 == null) {
                                kq5Var3.getClass();
                            } else {
                                componentName = componentName2;
                            }
                            if (componentName == null) {
                                String str = kq5Var3.b;
                                n95.j(str);
                                componentName = new ComponentName(str, "unknown");
                            }
                            ur5Var2.onServiceDisconnected(componentName);
                        }
                    } finally {
                    }
                    break;
                }
                return true;
        }
    }
}
