package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class j13 extends zn3 {
    public final q81 e;
    public int f;

    public j13(long j, do3 do3Var, q81 q81Var) {
        super(j, do3Var);
        this.e = q81Var;
        this.f = 1;
    }

    @Override // defpackage.zn3
    public final void c() {
        if (this.c) {
            return;
        }
        l();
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
        this.f++;
    }

    @Override // defpackage.zn3
    public final void l() {
        int i = this.f - 1;
        this.f = i;
        if (i == 0) {
            a();
        }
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
        fo3.c(this);
        return new je2(this.b, this.a, fo3.k(q81Var, this.e, true), this);
    }
}
