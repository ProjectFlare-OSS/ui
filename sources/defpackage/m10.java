package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class m10 extends l10 {
    public final e91 d;

    public m10(e91 e91Var, ye0 ye0Var, int i, gx gxVar) {
        super(ye0Var, i, gxVar);
        this.d = e91Var;
    }

    @Override // defpackage.l10
    public final Object e(tx2 tx2Var, i5 i5Var) {
        Object objInvoke = this.d.invoke(tx2Var, i5Var);
        return objInvoke == lf0.a ? objInvoke : y44.a;
    }

    @Override // defpackage.l10
    public final l10 f(ye0 ye0Var, int i, gx gxVar) {
        return new m10(this.d, ye0Var, i, gxVar);
    }

    @Override // defpackage.l10
    public final String toString() {
        return "block[" + this.d + "] -> " + super.toString();
    }
}
