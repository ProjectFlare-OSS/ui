package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class hi2 implements yv1, AutoCloseable {
    public final /* synthetic */ di2 a;
    public final /* synthetic */ tv1 b;

    public hi2(di2 di2Var, ii2 ii2Var, tv1 tv1Var) {
        this.a = di2Var;
        this.b = tv1Var;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.b.b(this);
    }

    @Override // defpackage.yv1
    public final void d(bw1 bw1Var, rv1 rv1Var) {
        rv1 rv1Var2 = rv1.ON_START;
        di2 di2Var = this.a;
        if (rv1Var == rv1Var2) {
            di2Var.b(true);
        } else if (rv1Var == rv1.ON_STOP) {
            di2Var.b(false);
        }
        if (rv1Var == rv1.ON_DESTROY) {
            di2Var.a();
            this.b.b(this);
        }
    }
}
