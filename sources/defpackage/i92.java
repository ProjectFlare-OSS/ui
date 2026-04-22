package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class i92 implements md3 {
    public final ka1 a;
    public final d54 b;
    public final ny0 c;

    public i92(d54 d54Var, ny0 ny0Var, ka1 ka1Var) {
        this.b = d54Var;
        ny0Var.getClass();
        this.c = ny0Var;
        this.a = ka1Var;
    }

    @Override // defpackage.md3
    public final void a(Object obj, Object obj2) {
        rd3.c(this.b, obj, obj2);
    }

    @Override // defpackage.md3
    public final void b(Object obj) {
        this.b.getClass();
        ((ka1) obj).c.d = false;
        this.c.getClass();
        nm4.m(obj);
        throw null;
    }

    @Override // defpackage.md3
    public final boolean c(Object obj) {
        this.c.getClass();
        nm4.m(obj);
        throw null;
    }

    @Override // defpackage.md3
    public final ka1 d() {
        ka1 ka1Var = this.a;
        return ka1Var instanceof ka1 ? ka1Var.f() : ((ea1) ka1Var.a(5)).a();
    }

    @Override // defpackage.md3
    public final boolean e(ka1 ka1Var, ka1 ka1Var2) {
        this.b.getClass();
        return ka1Var.c.equals(ka1Var2.c);
    }

    @Override // defpackage.md3
    public final int f(ka1 ka1Var) {
        this.b.getClass();
        return ka1Var.c.hashCode();
    }

    @Override // defpackage.md3
    public final void g(Object obj, y40 y40Var, ky0 ky0Var) {
        this.b.getClass();
        d54.a(obj);
        this.c.getClass();
        obj.getClass();
        throw new ClassCastException();
    }
}
