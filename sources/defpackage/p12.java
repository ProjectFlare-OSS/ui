package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p12 implements t12 {
    public final /* synthetic */ int a;
    public final /* synthetic */ u12 b;
    public final /* synthetic */ float c;

    public /* synthetic */ p12(u12 u12Var, float f, int i) {
        this.a = i;
        this.b = u12Var;
        this.c = f;
    }

    @Override // defpackage.t12
    public final void run() {
        int i = this.a;
        float f = this.c;
        u12 u12Var = this.b;
        switch (i) {
            case 0:
                f12 f12Var = u12Var.a;
                if (f12Var != null) {
                    e22 e22Var = u12Var.b;
                    e22Var.k(e22Var.j, r92.f(f12Var.l, f12Var.m, f));
                } else {
                    u12Var.f.add(new p12(u12Var, f, 0));
                }
                break;
            case 1:
                f12 f12Var2 = u12Var.a;
                if (f12Var2 != null) {
                    u12Var.s((int) r92.f(f12Var2.l, f12Var2.m, f));
                } else {
                    u12Var.f.add(new p12(u12Var, f, 1));
                }
                break;
            default:
                u12Var.u(f);
                break;
        }
    }
}
