package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class q12 implements t12 {
    public final /* synthetic */ u12 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public /* synthetic */ q12(u12 u12Var, int i, int i2) {
        this.a = u12Var;
        this.b = i;
        this.c = i2;
    }

    @Override // defpackage.t12
    public final void run() {
        u12 u12Var = this.a;
        f12 f12Var = u12Var.a;
        int i = this.b;
        int i2 = this.c;
        if (f12Var == null) {
            u12Var.f.add(new q12(u12Var, i, i2));
        } else {
            u12Var.b.k(i, i2 + 0.99f);
        }
    }
}
