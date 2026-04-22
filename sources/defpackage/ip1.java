package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ip1 extends rz {
    public final lp1 i;

    public ip1(ee0 ee0Var, lp1 lp1Var) {
        super(1, ee0Var);
        this.i = lp1Var;
    }

    @Override // defpackage.rz
    public final Throwable r(lp1 lp1Var) {
        Throwable thC;
        lp1 lp1Var2 = this.i;
        lp1Var2.getClass();
        Object obj = lp1.a.get(lp1Var2);
        return (!(obj instanceof kp1) || (thC = ((kp1) obj).c()) == null) ? obj instanceof w70 ? ((w70) obj).a : lp1Var.q() : thC;
    }

    @Override // defpackage.rz
    public final String z() {
        return "AwaitContinuation";
    }
}
