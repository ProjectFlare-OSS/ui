package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class hx3 {
    public final ey5 a = new ey5();

    public hx3(v15 v15Var) {
        la5 la5Var = new la5(this);
        v15Var.getClass();
        ((ey5) v15Var.a).c(ix3.a, new tc4(v15Var, la5Var));
    }

    public final void a(Object obj) {
        this.a.m(obj);
    }

    public final void b(Exception exc) {
        ey5 ey5Var = this.a;
        ey5Var.getClass();
        n95.k(exc, "Exception must not be null");
        synchronized (ey5Var.a) {
            try {
                if (ey5Var.c) {
                    return;
                }
                ey5Var.c = true;
                ey5Var.f = exc;
                ey5Var.b.g(ey5Var);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c(Object obj) {
        this.a.n(obj);
    }

    public hx3() {
    }
}
