package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class uy1 extends vy1 implements yv1 {
    public final bw1 e;
    public final /* synthetic */ wb2 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uy1(wb2 wb2Var, bw1 bw1Var, ch2 ch2Var) {
        super(wb2Var, ch2Var);
        this.f = wb2Var;
        this.e = bw1Var;
    }

    @Override // defpackage.yv1
    public final void d(bw1 bw1Var, rv1 rv1Var) {
        bw1 bw1Var2 = this.e;
        sv1 sv1Var = ((dw1) bw1Var2.getLifecycle()).d;
        if (sv1Var == sv1.a) {
            this.f.i(this.a);
            return;
        }
        sv1 sv1Var2 = null;
        while (sv1Var2 != sv1Var) {
            a(h());
            sv1Var2 = sv1Var;
            sv1Var = ((dw1) bw1Var2.getLifecycle()).d;
        }
    }

    @Override // defpackage.vy1
    public final void f() {
        this.e.getLifecycle().b(this);
    }

    @Override // defpackage.vy1
    public final boolean g(bw1 bw1Var) {
        return this.e == bw1Var;
    }

    @Override // defpackage.vy1
    public final boolean h() {
        return ((dw1) this.e.getLifecycle()).d.compareTo(sv1.d) >= 0;
    }
}
