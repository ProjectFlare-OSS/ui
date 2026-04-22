package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class bq0 implements i31 {
    public final i31 a;

    public bq0(i31 i31Var) {
        this.a = i31Var;
    }

    @Override // defpackage.i31
    public final Object collect(j31 j31Var, ee0 ee0Var) {
        v33 v33Var = new v33();
        v33Var.a = yi1.b;
        Object objCollect = this.a.collect(new aq0(this, v33Var, j31Var), ee0Var);
        return objCollect == lf0.a ? objCollect : y44.a;
    }
}
