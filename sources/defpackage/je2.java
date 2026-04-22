package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class je2 extends zn3 {
    public final q81 e;
    public final zn3 f;

    public je2(long j, do3 do3Var, q81 q81Var, zn3 zn3Var) {
        super(j, do3Var);
        this.e = q81Var;
        this.f = zn3Var;
        zn3Var.k();
    }

    @Override // defpackage.zn3
    public final void c() {
        zn3 zn3Var = this.f;
        if (this.c) {
            return;
        }
        if (this.b != zn3Var.g()) {
            a();
        }
        zn3Var.l();
        this.c = true;
        synchronized (fo3.c) {
            o();
        }
    }

    @Override // defpackage.zn3
    public final q81 e() {
        return this.e;
    }

    @Override // defpackage.zn3
    public final boolean f() {
        return true;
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
    }

    @Override // defpackage.zn3
    public final void n(hr3 hr3Var) {
        uc3 uc3Var = fo3.a;
        throw new IllegalStateException("Cannot modify a state object in a read-only snapshot");
    }

    @Override // defpackage.zn3
    public final zn3 u(q81 q81Var) {
        return new je2(this.b, this.a, fo3.k(q81Var, this.e, true), this.f);
    }
}
