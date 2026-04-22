package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class vz4 implements vp {
    public final /* synthetic */ qb1 a;

    public vz4(qb1 qb1Var) {
        this.a = qb1Var;
    }

    @Override // defpackage.vp
    public final void a(boolean z) {
        i43 i43Var = this.a.n;
        i43Var.sendMessage(i43Var.obtainMessage(1, Boolean.valueOf(z)));
    }
}
