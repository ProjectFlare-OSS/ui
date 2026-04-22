package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class dd5 implements Cloneable {
    public final gd5 a;
    public gd5 b;

    public dd5(gd5 gd5Var) {
        this.a = gd5Var;
        if (gd5Var.h()) {
            xw.l("Default instance must be immutable.");
            throw null;
        }
        this.b = (gd5) gd5Var.j(4);
    }

    public final gd5 a() {
        boolean zH = this.b.h();
        gd5 gd5Var = this.b;
        if (zH) {
            gd5Var.getClass();
            vg5.c.a(gd5Var.getClass()).c(gd5Var);
            gd5Var.e();
            gd5Var = this.b;
        }
        gd5Var.getClass();
        if (gd5.i(gd5Var, true)) {
            return gd5Var;
        }
        throw new ei5();
    }

    public final void c() {
        if (this.b.h()) {
            return;
        }
        gd5 gd5Var = (gd5) this.a.j(4);
        vg5.c.a(gd5Var.getClass()).h(gd5Var, this.b);
        this.b = gd5Var;
    }

    public final Object clone() {
        dd5 dd5Var = (dd5) this.a.j(5);
        boolean zH = this.b.h();
        gd5 gd5Var = this.b;
        if (zH) {
            gd5Var.getClass();
            vg5.c.a(gd5Var.getClass()).c(gd5Var);
            gd5Var.e();
            gd5Var = this.b;
        }
        dd5Var.b = gd5Var;
        return dd5Var;
    }
}
