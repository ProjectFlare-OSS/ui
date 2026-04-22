package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class uj0 extends dv3 implements e91 {
    public int t;
    public final /* synthetic */ s83 u;
    public final /* synthetic */ boolean v;
    public final /* synthetic */ boolean w;
    public final /* synthetic */ q81 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uj0(ee0 ee0Var, q81 q81Var, s83 s83Var, boolean z, boolean z2) {
        super(2, ee0Var);
        this.u = s83Var;
        this.v = z;
        this.w = z2;
        this.x = q81Var;
    }

    @Override // defpackage.yq
    public final ee0 create(Object obj, ee0 ee0Var) {
        return new uj0(ee0Var, this.x, this.u, this.v, this.w);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return ((uj0) create((kf0) obj, (ee0) obj2)).invokeSuspend(y44.a);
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
        s83 s83Var = this.u;
        boolean z = !(s83Var.m() && s83Var.n()) && this.v;
        q81 q81Var = this.x;
        boolean z2 = this.w;
        tj0 tj0Var = new tj0(null, q81Var, s83Var, z, z2);
        this.t = 1;
        co0 co0Var = s83Var.d;
        if (co0Var == null) {
            um1.w("connectionManager");
            throw null;
        }
        Object objO = ((kb0) co0Var.f).o(z2, tj0Var, this);
        lf0 lf0Var = lf0.a;
        return objO == lf0Var ? lf0Var : objO;
    }
}
