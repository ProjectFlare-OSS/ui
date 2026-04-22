package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class nl2 implements n7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ kh0 b;

    public /* synthetic */ nl2(kh0 kh0Var, int i) {
        this.a = i;
        this.b = kh0Var;
    }

    @Override // defpackage.n7
    public final void b(int i, boolean z) {
        int i2 = this.a;
        kh0 kh0Var = this.b;
        switch (i2) {
            case 0:
                kh0Var.e(i, z);
                break;
            default:
                kh0Var.a(i, z);
                break;
        }
    }

    @Override // defpackage.n7
    public final void i(int i) {
        int i2 = this.a;
        kh0 kh0Var = this.b;
        switch (i2) {
            case 0:
                kh0Var.e(i, false);
                break;
            default:
                kh0Var.a(i, false);
                break;
        }
    }
}
