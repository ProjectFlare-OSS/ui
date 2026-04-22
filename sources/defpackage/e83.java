package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class e83 extends nt1 implements q81 {
    public final /* synthetic */ int i;
    public final /* synthetic */ f83 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e83(f83 f83Var, int i) {
        super(1);
        this.i = i;
        this.j = f83Var;
    }

    @Override // defpackage.q81
    public final Object invoke(Object obj) {
        int i = this.i;
        f83 f83Var = this.j;
        switch (i) {
            case 0:
                return Double.valueOf(f83Var.m.e(ll0.m(((Number) obj).doubleValue(), f83Var.e, f83Var.f)));
            default:
                return Double.valueOf(ll0.m(f83Var.k.e(((Number) obj).doubleValue()), f83Var.e, f83Var.f));
        }
    }
}
