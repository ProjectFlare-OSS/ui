package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ea1 implements Cloneable {
    public final ka1 a;
    public ka1 b;

    public ea1(ka1 ka1Var) {
        this.a = ka1Var;
        if (ka1Var.e()) {
            xw.l("Default instance must be immutable.");
            throw null;
        }
        this.b = ka1Var.f();
    }

    public final ka1 a() {
        boolean zE = this.b.e();
        ka1 ka1Var = this.b;
        if (!zE) {
            return ka1Var;
        }
        ka1Var.getClass();
        py2 py2Var = py2.c;
        py2Var.getClass();
        py2Var.a(ka1Var.getClass()).b(ka1Var);
        ka1Var.b &= Integer.MAX_VALUE;
        return this.b;
    }

    public final Object clone() {
        ea1 ea1Var = (ea1) this.a.a(5);
        ea1Var.b = a();
        return ea1Var;
    }
}
