package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class rq2 extends dv3 implements q81 {
    public final /* synthetic */ tq2 t;
    public final /* synthetic */ String u;
    public final /* synthetic */ q81 v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rq2(tq2 tq2Var, String str, q81 q81Var, ee0 ee0Var) {
        super(1, ee0Var);
        this.t = tq2Var;
        this.u = str;
        this.v = q81Var;
    }

    @Override // defpackage.q81
    public final Object invoke(Object obj) {
        String str = this.u;
        q81 q81Var = this.v;
        return new rq2(this.t, str, q81Var, (ee0) obj).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Exception {
        wx4.L(obj);
        rb3 rb3VarR = this.t.b.R(this.u);
        try {
            Object objInvoke = this.v.invoke(rb3VarR);
            rj2.k(rb3VarR, null);
            return objInvoke;
        } finally {
        }
    }
}
