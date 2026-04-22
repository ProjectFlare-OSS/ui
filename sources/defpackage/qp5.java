package defpackage;

import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class qp5 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ aw5 b;
    public final /* synthetic */ yq5 c;

    public /* synthetic */ qp5(yq5 yq5Var, aw5 aw5Var, int i) {
        this.a = i;
        this.b = aw5Var;
        this.c = yq5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        aw5 aw5Var = this.b;
        yq5 yq5Var = this.c;
        switch (i) {
            case 0:
                yd5 yd5Var = yq5Var.e;
                ji5 ji5Var = (ji5) yq5Var.b;
                if (yd5Var != null) {
                    try {
                        yd5Var.A(aw5Var);
                    } catch (RemoteException e) {
                        if5 if5Var = ji5Var.f;
                        ji5.l(if5Var);
                        if5Var.g.c(e, "Failed to reset data on the service: remote exception");
                    }
                    yq5Var.C();
                } else {
                    if5 if5Var2 = ji5Var.f;
                    ji5.l(if5Var2);
                    if5Var2.g.b("Failed to reset data on the service: not connected to service");
                }
                break;
            case 1:
                yd5 yd5Var2 = yq5Var.e;
                ji5 ji5Var2 = (ji5) yq5Var.b;
                if (yd5Var2 == null) {
                    if5 if5Var3 = ji5Var2.f;
                    ji5.l(if5Var3);
                    if5Var3.j.b("Failed to send app backgrounded");
                } else {
                    try {
                        yd5Var2.r(aw5Var);
                        yq5Var.C();
                    } catch (RemoteException e2) {
                        if5 if5Var4 = ji5Var2.f;
                        ji5.l(if5Var4);
                        if5Var4.g.c(e2, "Failed to send app backgrounded to the service");
                        return;
                    }
                }
                break;
            default:
                yd5 yd5Var3 = yq5Var.e;
                ji5 ji5Var3 = (ji5) yq5Var.b;
                if (yd5Var3 == null) {
                    if5 if5Var5 = ji5Var3.f;
                    ji5.l(if5Var5);
                    if5Var5.g.b("Failed to send measurementEnabled to service");
                } else {
                    try {
                        yd5Var3.g(aw5Var);
                        yq5Var.C();
                    } catch (RemoteException e3) {
                        if5 if5Var6 = ji5Var3.f;
                        ji5.l(if5Var6);
                        if5Var6.g.c(e3, "Failed to send measurementEnabled to the service");
                    }
                }
                break;
        }
    }
}
