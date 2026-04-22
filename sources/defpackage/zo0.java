package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class zo0 implements n7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ vz3 b;

    public /* synthetic */ zo0(vz3 vz3Var, int i) {
        this.a = i;
        this.b = vz3Var;
    }

    @Override // defpackage.n7
    public final void b(int i, boolean z) {
        int i2 = this.a;
        vz3 vz3Var = this.b;
        switch (i2) {
            case 0:
                vz3Var.f(i);
                break;
            case 1:
                vz3Var.d(i);
                break;
            default:
                vz3Var.e(i);
                break;
        }
    }
}
