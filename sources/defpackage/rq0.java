package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class rq0 extends nt1 implements q81 {
    public final /* synthetic */ int i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rq0(Object obj, Object obj2, Object obj3, int i) {
        super(1);
        this.i = i;
        this.j = obj;
        this.k = obj2;
        this.l = obj3;
    }

    @Override // defpackage.q81
    public final Object invoke(Object obj) {
        boolean zBooleanValue;
        int i = this.i;
        Object obj2 = this.l;
        Object obj3 = this.k;
        Object obj4 = this.j;
        switch (i) {
            case 0:
                a34 a34Var = (a34) obj;
                sq0 sq0Var = (sq0) a34Var;
                if (!((ie) jg0.y((sq0) obj3).m17getDragAndDropManager()).b.contains(sq0Var) || !n52.f(sq0Var, rj2.u((wa1) obj2))) {
                    return z24.a;
                }
                ((v33) obj4).a = a34Var;
                return z24.c;
            default:
                v41 v41Var = (v41) obj;
                if (um1.d(v41Var, (v41) obj4)) {
                    zBooleanValue = false;
                } else {
                    if (um1.d(v41Var, (v41) ((xa0) obj3).c)) {
                        xw.p("Focus search landed at the root.");
                        return null;
                    }
                    zBooleanValue = ((Boolean) ((q81) obj2).invoke(v41Var)).booleanValue();
                }
                return Boolean.valueOf(zBooleanValue);
        }
    }
}
