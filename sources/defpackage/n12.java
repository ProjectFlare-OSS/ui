package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n12 implements t12 {
    public final /* synthetic */ int a;
    public final /* synthetic */ u12 b;
    public final /* synthetic */ int c;

    public /* synthetic */ n12(u12 u12Var, int i, int i2) {
        this.a = i2;
        this.b = u12Var;
        this.c = i;
    }

    @Override // defpackage.t12
    public final void run() {
        int i = this.a;
        int i2 = this.c;
        u12 u12Var = this.b;
        switch (i) {
            case 0:
                u12Var.p(i2);
                break;
            case 1:
                u12Var.s(i2);
                break;
            default:
                u12Var.o(i2);
                break;
        }
    }
}
