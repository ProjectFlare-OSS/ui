package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class jt5 {
    public Object a;
    public tx5 b;
    public by5 c;
    public boolean d;

    public final void a(Object obj) {
        this.d = true;
        tx5 tx5Var = this.b;
        if (tx5Var != null) {
            fx5 fx5Var = tx5Var.b;
            fx5Var.getClass();
            if (obj == null) {
                obj = wr5.g;
            }
            if (wr5.f.V(fx5Var, null, obj)) {
                wr5.d(fx5Var);
                this.a = null;
                this.b = null;
                this.c = null;
            }
        }
    }

    public final void finalize() {
        by5 by5Var;
        tx5 tx5Var = this.b;
        if (tx5Var != null && !tx5Var.b.isDone()) {
            tx5Var.c(new s0("The completer object was garbage collected - this future would otherwise never complete. The tag was: ".concat(String.valueOf(this.a)), 5));
        }
        if (this.d || (by5Var = this.c) == null) {
            return;
        }
        by5Var.i(null);
    }
}
