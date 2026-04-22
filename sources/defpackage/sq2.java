package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class sq2 extends dv3 implements q81 {
    public int t;
    public final /* synthetic */ tq2 u;
    public final /* synthetic */ r14 v;
    public final /* synthetic */ e91 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sq2(tq2 tq2Var, r14 r14Var, e91 e91Var, ee0 ee0Var) {
        super(1, ee0Var);
        this.u = tq2Var;
        this.v = r14Var;
        this.w = e91Var;
    }

    @Override // defpackage.q81
    public final Object invoke(Object obj) {
        r14 r14Var = this.v;
        e91 e91Var = this.w;
        return new sq2(this.u, r14Var, e91Var, (ee0) obj).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i = this.t;
        if (i != 0) {
            if (i == 1) {
                wx4.L(obj);
                return obj;
            }
            xw.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        wx4.L(obj);
        this.t = 1;
        Object objE = this.u.e(this.v, this.w, this);
        lf0 lf0Var = lf0.a;
        return objE == lf0Var ? lf0Var : objE;
    }
}
