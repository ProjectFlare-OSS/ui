package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class p24 extends zn3 {
    public final zn3 e;
    public final boolean f;
    public final boolean g;
    public q81 h;
    public final long i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p24(zn3 zn3Var, q81 q81Var, boolean z, boolean z2) {
        q81 q81VarE;
        super(0L, do3.e);
        uc3 uc3Var = fo3.a;
        this.e = zn3Var;
        this.f = z;
        this.g = z2;
        this.h = fo3.k(q81Var, (zn3Var == null || (q81VarE = zn3Var.e()) == null) ? fo3.j.e : q81VarE, z);
        this.i = cf1.r();
    }

    @Override // defpackage.zn3
    public final void c() {
        zn3 zn3Var;
        this.c = true;
        if (!this.g || (zn3Var = this.e) == null) {
            return;
        }
        zn3Var.c();
    }

    @Override // defpackage.zn3
    public final do3 d() {
        return v().d();
    }

    @Override // defpackage.zn3
    public final q81 e() {
        return this.h;
    }

    @Override // defpackage.zn3
    public final boolean f() {
        return v().f();
    }

    @Override // defpackage.zn3
    public final long g() {
        return v().g();
    }

    @Override // defpackage.zn3
    public final q81 i() {
        return null;
    }

    @Override // defpackage.zn3
    public final void k() {
        w22.x();
        throw null;
    }

    @Override // defpackage.zn3
    public final void l() {
        w22.x();
        throw null;
    }

    @Override // defpackage.zn3
    public final void m() {
        v().m();
    }

    @Override // defpackage.zn3
    public final void n(hr3 hr3Var) {
        v().n(hr3Var);
    }

    @Override // defpackage.zn3
    public final zn3 u(q81 q81Var) {
        q81 q81VarK = fo3.k(q81Var, this.h, true);
        return !this.f ? fo3.g(v().u(null), q81VarK, true) : v().u(q81VarK);
    }

    public final zn3 v() {
        zn3 zn3Var = this.e;
        return zn3Var == null ? fo3.j : zn3Var;
    }
}
