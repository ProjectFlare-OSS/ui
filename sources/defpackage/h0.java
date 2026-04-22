package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class h0 extends nt1 implements e91 {
    public final /* synthetic */ int i;
    public final /* synthetic */ Object j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h0(int i, Object obj) {
        super(2);
        this.i = i;
        this.j = obj;
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        int i = this.i;
        y44 y44Var = y44.a;
        Object obj3 = this.j;
        switch (i) {
            case 0:
                q90 q90Var = (q90) obj;
                int iIntValue = ((Number) obj2).intValue();
                if (q90Var.G(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ((i0) obj3).a(q90Var, 0);
                } else {
                    q90Var.J();
                }
                return y44Var;
            case 1:
                ((de) obj3).m(((Number) obj).intValue(), (of3) obj2);
                return y44Var;
            case 2:
                ((Number) obj2).intValue();
                ((j90) obj3).a((q90) obj, nl1.P(1));
                return y44Var;
            default:
                x92 x92Var = (x92) obj;
                v92 v92Var = (v92) obj2;
                if (!(v92Var instanceof k90)) {
                    return x92Var.c(v92Var);
                }
                z34.g(3, null);
                throw null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(j90 j90Var, int i) {
        super(2);
        this.i = 2;
        this.j = j90Var;
    }
}
