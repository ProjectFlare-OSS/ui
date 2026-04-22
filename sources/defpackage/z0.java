package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class z0 implements Runnable {
    public final m1 a;
    public final my1 b;

    public z0(m1 m1Var, my1 my1Var) {
        this.a = m1Var;
        this.b = my1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.a != this) {
            return;
        }
        if (m1.f.g(this.a, this, m1.i(this.b))) {
            m1.f(this.a, false);
        }
    }
}
