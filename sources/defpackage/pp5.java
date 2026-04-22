package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class pp5 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ aw5 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ yq5 d;
    public final /* synthetic */ o2 e;

    public pp5(yq5 yq5Var, aw5 aw5Var, boolean z, n35 n35Var) {
        this.a = 2;
        this.b = aw5Var;
        this.c = z;
        this.e = n35Var;
        Objects.requireNonNull(yq5Var);
        this.d = yq5Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        int i = this.a;
        o2 o2Var = this.e;
        boolean z = this.c;
        aw5 aw5Var = this.b;
        yq5 yq5Var = this.d;
        switch (i) {
            case 0:
                yd5 yd5Var = yq5Var.e;
                if (yd5Var != null) {
                    yq5Var.H(yd5Var, z ? null : (bu5) o2Var, aw5Var);
                    yq5Var.C();
                } else {
                    if5 if5Var = ((ji5) yq5Var.b).f;
                    ji5.l(if5Var);
                    if5Var.g.b("Discarding data. Failed to set user property");
                }
                break;
            case 1:
                yd5 yd5Var2 = yq5Var.e;
                if (yd5Var2 != null) {
                    yq5Var.H(yd5Var2, z ? null : (p55) o2Var, aw5Var);
                    yq5Var.C();
                } else {
                    if5 if5Var2 = ((ji5) yq5Var.b).f;
                    ji5.l(if5Var2);
                    if5Var2.g.b("Discarding data. Failed to send event to service");
                }
                break;
            default:
                yd5 yd5Var3 = yq5Var.e;
                if (yd5Var3 != null) {
                    yq5Var.H(yd5Var3, z ? null : (n35) o2Var, aw5Var);
                    yq5Var.C();
                } else {
                    if5 if5Var3 = ((ji5) yq5Var.b).f;
                    ji5.l(if5Var3);
                    if5Var3.g.b("Discarding data. Failed to send conditional user property to service");
                }
                break;
        }
    }

    public /* synthetic */ pp5(yq5 yq5Var, aw5 aw5Var, boolean z, o2 o2Var, int i) {
        this.a = i;
        this.b = aw5Var;
        this.c = z;
        this.e = o2Var;
        this.d = yq5Var;
    }
}
