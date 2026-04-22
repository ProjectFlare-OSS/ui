package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m12 implements t12 {
    public final /* synthetic */ int a;
    public final /* synthetic */ u12 b;
    public final /* synthetic */ String c;

    public /* synthetic */ m12(u12 u12Var, String str, int i) {
        this.a = i;
        this.b = u12Var;
        this.c = str;
    }

    @Override // defpackage.t12
    public final void run() {
        int i = this.a;
        String str = this.c;
        u12 u12Var = this.b;
        switch (i) {
            case 0:
                u12Var.r(str);
                break;
            case 1:
                u12Var.q(str);
                break;
            default:
                u12Var.t(str);
                break;
        }
    }
}
