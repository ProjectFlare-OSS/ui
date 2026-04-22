package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class cw1 {
    public sv1 a;
    public yv1 b;

    public final void a(bw1 bw1Var, rv1 rv1Var) {
        sv1 sv1VarA = rv1Var.a();
        sv1 sv1Var = this.a;
        sv1Var.getClass();
        if (sv1VarA.compareTo(sv1Var) < 0) {
            sv1Var = sv1VarA;
        }
        this.a = sv1Var;
        this.b.d(bw1Var, rv1Var);
        this.a = sv1VarA;
    }
}
