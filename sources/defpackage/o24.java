package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class o24 extends rc2 {
    public final rc2 o;
    public final boolean p;
    public final boolean q;
    public q81 r;
    public q81 s;
    public final long t;

    /* JADX WARN: Illegal instructions before constructor call */
    public o24(rc2 rc2Var, q81 q81Var, q81 q81Var2, boolean z, boolean z2) {
        q81 q81VarI;
        q81 q81VarY;
        uc3 uc3Var = fo3.a;
        super(0L, do3.e, fo3.k(q81Var, (rc2Var == null || (q81VarY = rc2Var.e()) == null) ? fo3.j.e : q81VarY, z), fo3.l(q81Var2, (rc2Var == null || (q81VarI = rc2Var.i()) == null) ? fo3.j.f : q81VarI));
        this.o = rc2Var;
        this.p = z;
        this.q = z2;
        this.r = this.e;
        this.s = this.f;
        this.t = cf1.r();
    }

    @Override // defpackage.rc2
    public final void B(mc2 mc2Var) {
        w22.x();
        throw null;
    }

    @Override // defpackage.rc2
    public final rc2 C(q81 q81Var, q81 q81Var2) {
        q81 q81VarK = fo3.k(q81Var, this.r, true);
        q81 q81VarL = fo3.l(q81Var2, this.s);
        return !this.p ? new o24(D().C(null, q81VarL), q81VarK, q81VarL, false, true) : D().C(q81VarK, q81VarL);
    }

    public final rc2 D() {
        rc2 rc2Var = this.o;
        return rc2Var == null ? fo3.j : rc2Var;
    }

    @Override // defpackage.rc2, defpackage.zn3
    public final void c() {
        rc2 rc2Var;
        this.c = true;
        if (!this.q || (rc2Var = this.o) == null) {
            return;
        }
        rc2Var.c();
    }

    @Override // defpackage.zn3
    public final do3 d() {
        return D().d();
    }

    @Override // defpackage.rc2, defpackage.zn3
    public final q81 e() {
        return this.r;
    }

    @Override // defpackage.rc2, defpackage.zn3
    public final boolean f() {
        return D().f();
    }

    @Override // defpackage.zn3
    public final long g() {
        return D().g();
    }

    @Override // defpackage.rc2, defpackage.zn3
    public final int h() {
        return D().h();
    }

    @Override // defpackage.rc2, defpackage.zn3
    public final q81 i() {
        return this.s;
    }

    @Override // defpackage.rc2, defpackage.zn3
    public final void k() {
        w22.x();
        throw null;
    }

    @Override // defpackage.rc2, defpackage.zn3
    public final void l() {
        w22.x();
        throw null;
    }

    @Override // defpackage.rc2, defpackage.zn3
    public final void m() {
        D().m();
    }

    @Override // defpackage.rc2, defpackage.zn3
    public final void n(hr3 hr3Var) {
        D().n(hr3Var);
    }

    @Override // defpackage.zn3
    public final void r(do3 do3Var) {
        w22.x();
        throw null;
    }

    @Override // defpackage.zn3
    public final void s(long j) {
        w22.x();
        throw null;
    }

    @Override // defpackage.rc2, defpackage.zn3
    public final void t(int i) {
        D().t(i);
    }

    @Override // defpackage.rc2, defpackage.zn3
    public final zn3 u(q81 q81Var) {
        q81 q81VarK = fo3.k(q81Var, this.r, true);
        return !this.p ? fo3.g(D().u(null), q81VarK, true) : D().u(q81VarK);
    }

    @Override // defpackage.rc2
    public final vl5 w() {
        return D().w();
    }

    @Override // defpackage.rc2
    public final mc2 x() {
        return D().x();
    }

    @Override // defpackage.rc2
    /* JADX INFO: renamed from: y */
    public final q81 e() {
        return this.r;
    }
}
