package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class wm1 extends ge0 {
    public int t;
    public final /* synthetic */ e91 u;
    public final /* synthetic */ ee0 v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wm1(ee0 ee0Var, ye0 ye0Var, e91 e91Var, ee0 ee0Var2) {
        super(ee0Var, ye0Var);
        this.u = e91Var;
        this.v = ee0Var2;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i = this.t;
        if (i != 0) {
            if (i != 1) {
                xw.p("This coroutine had already completed");
                return null;
            }
            this.t = 2;
            wx4.L(obj);
            return obj;
        }
        this.t = 1;
        wx4.L(obj);
        e91 e91Var = this.u;
        e91Var.getClass();
        z34.g(2, e91Var);
        return e91Var.invoke(this.v, this);
    }
}
