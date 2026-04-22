package defpackage;

import android.os.RemoteException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class tp5 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ aw5 b;
    public final /* synthetic */ yq5 c;

    public tp5(yq5 yq5Var, aw5 aw5Var, int i) {
        this.a = i;
        switch (i) {
            case 1:
                this.b = aw5Var;
                Objects.requireNonNull(yq5Var);
                this.c = yq5Var;
                break;
            default:
                this.b = aw5Var;
                this.c = yq5Var;
                break;
        }
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        int i = this.a;
        aw5 aw5Var = this.b;
        yq5 yq5Var = this.c;
        switch (i) {
            case 0:
                yd5 yd5Var = yq5Var.e;
                ji5 ji5Var = (ji5) yq5Var.b;
                if (yd5Var == null) {
                    if5 if5Var = ji5Var.f;
                    ji5.l(if5Var);
                    if5Var.g.b("Discarding data. Failed to send app launch");
                } else {
                    try {
                        u35 u35Var = ji5Var.d;
                        ld5 ld5Var = nd5.b1;
                        if (u35Var.z(null, ld5Var)) {
                            yq5Var.H(yd5Var, null, aw5Var);
                        }
                        yd5Var.n(aw5Var);
                        ji5Var.n().u();
                        ji5Var.d.z(null, ld5Var);
                        yq5Var.H(yd5Var, null, aw5Var);
                        yq5Var.C();
                    } catch (RemoteException e) {
                        if5 if5Var2 = ji5Var.f;
                        ji5.l(if5Var2);
                        if5Var2.g.c(e, "Failed to send app launch to the service");
                        return;
                    }
                }
                break;
            default:
                yd5 yd5Var2 = yq5Var.e;
                ji5 ji5Var2 = (ji5) yq5Var.b;
                if (yd5Var2 == null) {
                    if5 if5Var3 = ji5Var2.f;
                    ji5.l(if5Var3);
                    if5Var3.g.b("Failed to send consent settings to service");
                } else {
                    try {
                        yd5Var2.t(aw5Var);
                        yq5Var.C();
                    } catch (RemoteException e2) {
                        if5 if5Var4 = ji5Var2.f;
                        ji5.l(if5Var4);
                        if5Var4.g.c(e2, "Failed to send consent settings to the service");
                    }
                }
                break;
        }
    }
}
