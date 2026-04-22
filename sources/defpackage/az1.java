package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class az1 extends wb2 {
    public final g15 l;
    public bw1 m;
    public bz1 n;

    public az1(g15 g15Var) {
        this.l = g15Var;
        if (g15Var.a == null) {
            g15Var.a = this;
        } else {
            xw.p("There is already a listener registered");
            throw null;
        }
    }

    @Override // defpackage.wb2
    public final void f() {
        g15 g15Var = this.l;
        g15Var.b = true;
        g15Var.d = false;
        g15Var.c = false;
        g15Var.i.drainPermits();
        g15Var.c();
    }

    @Override // defpackage.wb2
    public final void g() {
        this.l.b = false;
    }

    @Override // defpackage.wb2
    public final void i(ch2 ch2Var) {
        super.i(ch2Var);
        this.m = null;
        this.n = null;
    }

    public final void k() {
        bw1 bw1Var = this.m;
        bz1 bz1Var = this.n;
        if (bw1Var == null || bz1Var == null) {
            return;
        }
        super.i(bz1Var);
        e(bw1Var, bz1Var);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(64);
        sb.append("LoaderInfo{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" #0 : ");
        Class<?> cls = this.l.getClass();
        sb.append(cls.getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(cls)));
        sb.append("}}");
        return sb.toString();
    }
}
