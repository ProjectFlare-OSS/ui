package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class vd extends nt1 implements e91 {
    public final /* synthetic */ int i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vd(ed edVar, e91 e91Var, int i) {
        super(2);
        this.i = 0;
        this.j = edVar;
        this.k = e91Var;
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        int i = this.i;
        y44 y44Var = y44.a;
        Object obj3 = this.k;
        Object obj4 = this.j;
        switch (i) {
            case 0:
                ((Number) obj2).intValue();
                ae.a((ed) obj4, (e91) obj3, (q90) obj, nl1.P(1));
                break;
            case 1:
                int iIntValue = ((Number) obj).intValue();
                of3 of3Var = (of3) obj2;
                de deVar = (de) obj3;
                if (!((pf3) obj4).b.b(of3Var.g)) {
                    deVar.m(iIntValue, of3Var);
                    deVar.h.l(y44Var);
                }
                break;
            default:
                xz xzVar = (xz) obj;
                mc1 mc1Var = (mc1) obj2;
                yf2 yf2Var = (yf2) obj4;
                du1 du1Var = yf2Var.o;
                if (!du1Var.D()) {
                    yf2Var.K = true;
                } else {
                    yf2Var.H = xzVar;
                    yf2Var.G = mc1Var;
                    vl2 snapshotObserver = rx.M(du1Var).getSnapshotObserver();
                    t73 t73Var = yf2.M;
                    snapshotObserver.a.f(yf2Var, yc.v, (vf2) obj3);
                    yf2Var.K = false;
                }
                break;
        }
        return y44Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vd(int i, Object obj, Object obj2) {
        super(2);
        this.i = i;
        this.j = obj;
        this.k = obj2;
    }
}
