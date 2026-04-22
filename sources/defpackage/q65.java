package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class q65 implements Runnable {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ cc5 c;

    public q65(z85 z85Var, long j) {
        this.b = j;
        Objects.requireNonNull(z85Var);
        this.c = z85Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        long j = this.b;
        cc5 cc5Var = this.c;
        switch (i) {
            case 0:
                ((z85) cc5Var).v(j);
                break;
            default:
                hp5 hp5Var = (hp5) cc5Var;
                z85 z85Var = ((ji5) hp5Var.b).n;
                ji5.i(z85Var);
                z85Var.s(j);
                hp5Var.f = null;
                break;
        }
    }

    public q65(hp5 hp5Var, long j) {
        this.b = j;
        Objects.requireNonNull(hp5Var);
        this.c = hp5Var;
    }
}
