package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class sj0 extends dv3 implements e91 {
    public final /* synthetic */ int t = 0;
    public /* synthetic */ Object u;
    public final /* synthetic */ q81 v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sj0(ee0 ee0Var, q81 q81Var) {
        super(2, ee0Var);
        this.v = q81Var;
    }

    @Override // defpackage.yq
    public final ee0 create(Object obj, ee0 ee0Var) {
        int i = this.t;
        q81 q81Var = this.v;
        switch (i) {
            case 0:
                sj0 sj0Var = new sj0(ee0Var, q81Var);
                sj0Var.u = obj;
                return sj0Var;
            default:
                sj0 sj0Var2 = new sj0(q81Var, ee0Var);
                sj0Var2.u = obj;
                return sj0Var2;
        }
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        int i = this.t;
        y44 y44Var = y44.a;
        switch (i) {
            case 0:
                return ((sj0) create((oq2) obj, (ee0) obj2)).invokeSuspend(y44Var);
            default:
                ((sj0) create((hc2) obj, (ee0) obj2)).invokeSuspend(y44Var);
                return y44Var;
        }
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i = this.t;
        q81 q81Var = this.v;
        switch (i) {
            case 0:
                wx4.L(obj);
                oq2 oq2Var = (oq2) this.u;
                oq2Var.getClass();
                return q81Var.invoke(oq2Var.d());
            default:
                wx4.L(obj);
                q81Var.invoke((hc2) this.u);
                return y44.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sj0(q81 q81Var, ee0 ee0Var) {
        super(2, ee0Var);
        this.v = q81Var;
    }
}
