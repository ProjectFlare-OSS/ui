package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class vq2 implements kb0 {
    public final mb3 a;
    public final String b;
    public final e91 c;
    public final aw3 d = new aw3(new b7(7, this));

    public vq2(mb3 mb3Var, String str, e91 e91Var) {
        this.a = mb3Var;
        this.b = str;
        this.c = e91Var;
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws Exception {
        aw3 aw3Var = this.d;
        if (aw3Var.a()) {
            ((lb3) aw3Var.getValue()).close();
        }
    }

    @Override // defpackage.kb0
    public final Object o(boolean z, e91 e91Var, ge0 ge0Var) {
        uq2 uq2Var = (uq2) ge0Var.getContext().get(uq2.b);
        tq2 tq2Var = uq2Var != null ? uq2Var.a : null;
        if (tq2Var != null) {
            return e91Var.invoke(tq2Var, ge0Var);
        }
        tq2 tq2Var2 = new tq2(this.c, (lb3) this.d.getValue());
        return mk5.p0(new uq2(tq2Var2), new i5(e91Var, tq2Var2, (ee0) null, 21), ge0Var);
    }
}
