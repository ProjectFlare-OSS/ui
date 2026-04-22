package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b00 implements e91 {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ b00(Object obj, int i, int i2, Object obj2) {
        this.a = i2;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        y44 y44Var = y44.a;
        int i2 = this.b;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (i) {
            case 0:
                ((Integer) obj2).getClass();
                ow.a((x92) obj4, (q81) obj3, (q90) obj, nl1.P(i2 | 1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                ((z80) obj4).c(obj3, (q90) obj, nl1.P(i2) | 1);
                break;
            case 2:
                ((Integer) obj2).getClass();
                rx.a((zh) obj4, (e91) obj3, (q90) obj, nl1.P(i2 | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                rx.b((zh[]) obj4, (e91) obj3, (q90) obj, nl1.P(i2 | 1));
                break;
        }
        return y44Var;
    }
}
