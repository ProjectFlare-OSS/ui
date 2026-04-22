package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ao2 extends dv3 implements e91 {
    public final /* synthetic */ eo2 t;
    public final /* synthetic */ int u;
    public final /* synthetic */ int v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ao2(eo2 eo2Var, int i, int i2, ee0 ee0Var) {
        super(2, ee0Var);
        this.t = eo2Var;
        this.u = i;
        this.v = i2;
    }

    @Override // defpackage.yq
    public final ee0 create(Object obj, ee0 ee0Var) {
        return new ao2(this.t, this.u, this.v, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        ao2 ao2Var = (ao2) create((kf0) obj, (ee0) obj2);
        y44 y44Var = y44.a;
        ao2Var.invokeSuspend(y44Var);
        return y44Var;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        eo2 eo2Var = this.t;
        wx4.L(obj);
        try {
            fc4 fc4Var = eo2Var.f;
            fc4Var.b.setStreamVolume(this.u, this.v, 0);
        } catch (SecurityException unused) {
            nm0 nm0Var = pp0.a;
            mk5.T(cb1.a, v22.a, new b0(eo2Var, null, 3), 2);
        }
        return y44.a;
    }
}
