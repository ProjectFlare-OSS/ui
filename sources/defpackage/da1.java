package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class da1 implements a92, Cloneable {
    public final ja1 a;
    public ja1 b;

    public da1(ja1 ja1Var) {
        this.a = ja1Var;
        if (ja1Var.o()) {
            xw.l("Default instance must be immutable.");
            throw null;
        }
        this.b = ja1Var.r();
    }

    public final ja1 c() {
        ja1 ja1VarE = e();
        ja1VarE.getClass();
        if (ja1.n(ja1VarE, true)) {
            return ja1VarE;
        }
        throw new v44();
    }

    public final ja1 e() {
        boolean zO = this.b.o();
        ja1 ja1Var = this.b;
        if (!zO) {
            return ja1Var;
        }
        ja1Var.getClass();
        ny2 ny2Var = ny2.c;
        ny2Var.getClass();
        ny2Var.a(ja1Var.getClass()).b(ja1Var);
        ja1Var.p();
        return this.b;
    }

    public final da1 f() {
        da1 da1VarQ = this.a.d();
        da1VarQ.b = e();
        return da1VarQ;
    }

    public final void g() {
        if (this.b.o()) {
            return;
        }
        ja1 ja1VarR = this.a.r();
        ja1 ja1Var = this.b;
        ny2 ny2Var = ny2.c;
        ny2Var.getClass();
        ny2Var.a(ja1VarR.getClass()).a(ja1VarR, ja1Var);
        this.b = ja1VarR;
    }
}
