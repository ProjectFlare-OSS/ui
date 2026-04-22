package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b83 implements mq0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ f83 b;

    public /* synthetic */ b83(f83 f83Var, int i) {
        this.a = i;
        this.b = f83Var;
    }

    @Override // defpackage.mq0
    public final double e(double d) {
        int i = this.a;
        f83 f83Var = this.b;
        switch (i) {
            case 0:
                return ll0.m(f83Var.k.e(d), f83Var.e, f83Var.f);
            default:
                return f83Var.m.e(ll0.m(d, f83Var.e, f83Var.f));
        }
    }
}
