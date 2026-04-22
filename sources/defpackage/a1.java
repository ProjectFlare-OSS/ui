package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class a1 implements Runnable {
    public final bi3 a;
    public final my1 b;

    public a1(bi3 bi3Var, my1 my1Var) {
        this.a = bi3Var;
        this.b = my1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.a != this) {
            return;
        }
        if (n1.f.q(this.a, this, n1.g(this.b))) {
            n1.d(this.a);
        }
    }
}
