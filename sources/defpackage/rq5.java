package defpackage;

import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class rq5 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ yq5 b;

    public /* synthetic */ rq5(yq5 yq5Var, int i) {
        this.a = i;
        this.b = yq5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        yq5 yq5Var = this.b;
        switch (i) {
            case 0:
                yq5Var.v();
                break;
            case 1:
                ji5 ji5Var = (ji5) yq5Var.b;
                yd5 yd5Var = yq5Var.e;
                if (yd5Var == null) {
                    if5 if5Var = ji5Var.f;
                    ji5.l(if5Var);
                    if5Var.g.b("Failed to send Dma consent settings to service");
                } else {
                    try {
                        yd5Var.h(yq5Var.F(false));
                        yq5Var.C();
                    } catch (RemoteException e) {
                        if5 if5Var2 = ji5Var.f;
                        ji5.l(if5Var2);
                        if5Var2.g.c(e, "Failed to send Dma consent settings to the service");
                        return;
                    }
                }
                break;
            default:
                ji5 ji5Var2 = (ji5) yq5Var.b;
                yd5 yd5Var2 = yq5Var.e;
                if (yd5Var2 == null) {
                    if5 if5Var3 = ji5Var2.f;
                    ji5.l(if5Var3);
                    if5Var3.g.b("Failed to send storage consent settings to service");
                } else {
                    try {
                        yd5Var2.d(yq5Var.F(false));
                        yq5Var.C();
                    } catch (RemoteException e2) {
                        if5 if5Var4 = ji5Var2.f;
                        ji5.l(if5Var4);
                        if5Var4.g.c(e2, "Failed to send storage consent settings to the service");
                    }
                }
                break;
        }
    }
}
