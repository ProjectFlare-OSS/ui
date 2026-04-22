package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ic3 implements yv1, AutoCloseable {
    public final String a;
    public final hc3 b;
    public boolean c;

    public ic3(String str, hc3 hc3Var) {
        this.a = str;
        this.b = hc3Var;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
    }

    @Override // defpackage.yv1
    public final void d(bw1 bw1Var, rv1 rv1Var) {
        if (rv1Var == rv1.ON_DESTROY) {
            this.c = false;
            bw1Var.getLifecycle().b(this);
        }
    }

    public final void h(oc3 oc3Var, tv1 tv1Var) {
        oc3Var.getClass();
        tv1Var.getClass();
        if (this.c) {
            xw.p("Already attached to lifecycleOwner");
            return;
        }
        this.c = true;
        tv1Var.a(this);
        oc3Var.c(this.a, (h80) this.b.a.f);
    }
}
