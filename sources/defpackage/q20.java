package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class q20 extends hp1 implements p20 {
    public final lp1 e;

    public q20(lp1 lp1Var) {
        this.e = lp1Var;
    }

    @Override // defpackage.p20
    public final boolean c(Throwable th) {
        return j().x(th);
    }

    @Override // defpackage.hp1
    public final boolean k() {
        return true;
    }

    @Override // defpackage.hp1
    public final void l(Throwable th) {
        this.e.t(j());
    }
}
