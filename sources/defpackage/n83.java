package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class n83 extends qn1 {
    public final /* synthetic */ co0 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n83(co0 co0Var, int i) {
        super(i);
        this.d = co0Var;
    }

    @Override // defpackage.qn1
    public final void p(e81 e81Var) throws Exception {
        this.d.k(new uu3(e81Var));
    }

    @Override // defpackage.qn1
    public final void q(e81 e81Var, int i, int i2) throws Exception {
        v(e81Var, i, i2);
    }

    @Override // defpackage.qn1
    public final void s(e81 e81Var) throws Exception {
        uu3 uu3Var = new uu3(e81Var);
        co0 co0Var = this.d;
        co0Var.m(uu3Var);
        co0Var.h = e81Var;
    }

    @Override // defpackage.qn1
    public final void v(e81 e81Var, int i, int i2) throws Exception {
        this.d.l(new uu3(e81Var), i, i2);
    }
}
