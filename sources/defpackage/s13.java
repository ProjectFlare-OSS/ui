package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class s13 extends nt1 implements o81 {
    public final /* synthetic */ int i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s13(Object obj, Object obj2, Object obj3, int i) {
        super(0);
        this.i = i;
        this.j = obj;
        this.k = obj2;
        this.l = obj3;
    }

    @Override // defpackage.o81
    public final Object invoke() {
        int i = this.i;
        Object obj = this.l;
        Object obj2 = this.k;
        Object obj3 = this.j;
        switch (i) {
            case 0:
                qg0 qg0Var = ((p00) obj3).b;
                qg0Var.getClass();
                return qg0Var.n(((z6) obj).h.d, ((vd1) obj2).a());
            default:
                i0 i0Var = (i0) obj3;
                i0Var.removeOnAttachStateChangeListener((ne) obj2);
                d55.t(i0Var).a.remove((t94) obj);
                return y44.a;
        }
    }
}
