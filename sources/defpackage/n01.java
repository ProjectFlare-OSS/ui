package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class n01 extends dv3 implements e91 {
    public final /* synthetic */ float t;
    public final /* synthetic */ xp2 u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n01(float f, xp2 xp2Var, ee0 ee0Var) {
        super(2, ee0Var);
        this.t = f;
        this.u = xp2Var;
    }

    @Override // defpackage.yq
    public final ee0 create(Object obj, ee0 ee0Var) {
        return new n01(this.t, this.u, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        n01 n01Var = (n01) create((kf0) obj, (ee0) obj2);
        y44 y44Var = y44.a;
        n01Var.invokeSuspend(y44Var);
        return y44Var;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        wx4.L(obj);
        xp2 xp2Var = this.u;
        float fH = xp2Var.h();
        float f = this.t;
        if (f != fH) {
            xp2Var.i(ll0.n(f, 0.0f, 1.0f));
        }
        return y44.a;
    }
}
