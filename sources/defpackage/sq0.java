package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class sq0 extends w92 implements a34, st1 {
    public sq0 p;
    public sq0 q;
    public long r;

    @Override // defpackage.w92
    public final void T() {
        this.q = null;
        this.p = null;
    }

    public final boolean Z() {
        sq0 sq0Var = this.p;
        if (sq0Var != null) {
            return sq0Var.Z();
        }
        sq0 sq0Var2 = this.q;
        if (sq0Var2 != null) {
            return sq0Var2.Z();
        }
        return false;
    }

    public final void a0() {
        sq0 sq0Var = this.q;
        if (sq0Var != null) {
            sq0Var.a0();
            return;
        }
        sq0 sq0Var2 = this.p;
        if (sq0Var2 != null) {
            sq0Var2.a0();
        }
    }

    public final void b0() {
        sq0 sq0Var = this.q;
        if (sq0Var != null) {
            sq0Var.b0();
        }
        sq0 sq0Var2 = this.p;
        if (sq0Var2 != null) {
            sq0Var2.b0();
        }
        this.p = null;
    }

    @Override // defpackage.a34
    public final Object c() {
        return ju0.g;
    }

    public final void c0(wa1 wa1Var) {
        a34 a34Var;
        sq0 sq0Var;
        sq0 sq0Var2 = this.p;
        if (sq0Var2 == null || !n52.f(sq0Var2, rj2.u(wa1Var))) {
            if (this.b.o) {
                v33 v33Var = new v33();
                um1.y(this, new rq0(v33Var, this, wa1Var, 0));
                a34Var = (a34) v33Var.a;
            } else {
                a34Var = null;
            }
            sq0Var = (sq0) a34Var;
        } else {
            sq0Var = sq0Var2;
        }
        if (sq0Var != null && sq0Var2 == null) {
            sq0Var.a0();
            sq0Var.c0(wa1Var);
            sq0 sq0Var3 = this.q;
            if (sq0Var3 != null) {
                sq0Var3.b0();
            }
        } else if (sq0Var == null && sq0Var2 != null) {
            sq0 sq0Var4 = this.q;
            if (sq0Var4 != null) {
                sq0Var4.a0();
                sq0Var4.c0(wa1Var);
            }
            sq0Var2.b0();
        } else if (!um1.d(sq0Var, sq0Var2)) {
            if (sq0Var != null) {
                sq0Var.a0();
                sq0Var.c0(wa1Var);
            }
            if (sq0Var2 != null) {
                sq0Var2.b0();
            }
        } else if (sq0Var != null) {
            sq0Var.c0(wa1Var);
        } else {
            sq0 sq0Var5 = this.q;
            if (sq0Var5 != null) {
                sq0Var5.c0(wa1Var);
            }
        }
        this.p = sq0Var;
    }

    public final void d0() {
        sq0 sq0Var = this.q;
        if (sq0Var != null) {
            sq0Var.d0();
            return;
        }
        sq0 sq0Var2 = this.p;
        if (sq0Var2 != null) {
            sq0Var2.d0();
        }
    }

    @Override // defpackage.st1
    public final void e(long j) {
        this.r = j;
    }
}
