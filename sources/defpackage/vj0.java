package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class vj0 extends dv3 implements e91 {
    public int t;
    public final /* synthetic */ ye0 u;
    public final /* synthetic */ s83 v;
    public final /* synthetic */ boolean w;
    public final /* synthetic */ boolean x;
    public final /* synthetic */ q81 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vj0(ye0 ye0Var, s83 s83Var, boolean z, boolean z2, q81 q81Var, ee0 ee0Var) {
        super(2, ee0Var);
        this.u = ye0Var;
        this.v = s83Var;
        this.w = z;
        this.x = z2;
        this.y = q81Var;
    }

    @Override // defpackage.yq
    public final ee0 create(Object obj, ee0 ee0Var) {
        return new vj0(this.u, this.v, this.w, this.x, this.y, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return ((vj0) create((kf0) obj, (ee0) obj2)).invokeSuspend(y44.a);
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
        uj0 uj0Var = new uj0(null, this.y, this.v, this.w, this.x);
        this.t = 1;
        Object objP0 = mk5.p0(this.u, uj0Var, this);
        lf0 lf0Var = lf0.a;
        return objP0 == lf0Var ? lf0Var : objP0;
    }
}
