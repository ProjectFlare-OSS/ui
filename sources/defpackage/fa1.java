package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class fa1 implements Cloneable {
    public final la1 a;
    public la1 b;

    public fa1(la1 la1Var) {
        this.a = la1Var;
        if (la1Var.g()) {
            xw.l("Default instance must be immutable.");
            throw null;
        }
        this.b = la1Var.i();
    }

    public final la1 a() {
        la1 la1VarC = c();
        la1VarC.getClass();
        if (la1.f(la1VarC, true)) {
            return la1VarC;
        }
        throw new x44();
    }

    public final la1 c() {
        boolean zG = this.b.g();
        la1 la1Var = this.b;
        if (!zG) {
            return la1Var;
        }
        la1Var.getClass();
        qy2 qy2Var = qy2.c;
        qy2Var.getClass();
        qy2Var.a(la1Var.getClass()).b(la1Var);
        la1Var.h();
        return this.b;
    }

    public final Object clone() {
        fa1 fa1Var = (fa1) this.a.c(5);
        fa1Var.b = c();
        return fa1Var;
    }

    public final void e() {
        if (this.b.g()) {
            return;
        }
        la1 la1VarI = this.a.i();
        la1 la1Var = this.b;
        qy2 qy2Var = qy2.c;
        qy2Var.getClass();
        qy2Var.a(la1VarI.getClass()).a(la1VarI, la1Var);
        this.b = la1VarI;
    }
}
