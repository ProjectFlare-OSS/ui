package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class rp0 implements y43 {
    public final q81 a;
    public sp0 b;

    public rp0(q81 q81Var) {
        this.a = q81Var;
    }

    @Override // defpackage.y43
    public final void a() {
    }

    @Override // defpackage.y43
    public final void f() {
        sp0 sp0Var = this.b;
        if (sp0Var != null) {
            sp0Var.a();
        }
        this.b = null;
    }

    @Override // defpackage.y43
    public final void g() {
        this.b = (sp0) this.a.invoke(d55.c);
    }
}
