package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class o75 implements Runnable {
    public final v95 a;
    public final q95 b;

    public o75(v95 v95Var, q95 q95Var) {
        this.a = v95Var;
        this.b = q95Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.a != this) {
            return;
        }
        q95 q95Var = this.b;
        if (x75.g.K(this.a, this, v95.h(q95Var))) {
            v95.j(this.a);
        }
    }
}
