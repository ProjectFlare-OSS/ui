package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class hu4 extends dv3 implements q81 {
    public final /* synthetic */ int t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hu4(int i, ee0 ee0Var, int i2) {
        super(i, ee0Var);
        this.t = i2;
    }

    @Override // defpackage.q81
    public final Object invoke(Object obj) throws Throwable {
        int i = this.t;
        y44 y44Var = y44.a;
        int i2 = 1;
        switch (i) {
            case 0:
                new hu4(i2, (ee0) obj, 0);
                wx4.L(y44Var);
                break;
            default:
                new hu4(i2, (ee0) obj, i2);
                wx4.L(y44Var);
                break;
        }
        return y44Var;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i = this.t;
        y44 y44Var = y44.a;
        switch (i) {
            case 0:
                wx4.L(obj);
                break;
            default:
                wx4.L(obj);
                break;
        }
        return y44Var;
    }
}
