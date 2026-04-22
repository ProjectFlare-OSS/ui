package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class xt2 extends ge0 {
    public /* synthetic */ Object t;
    public final /* synthetic */ zt2 u;
    public int v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xt2(zt2 zt2Var, ge0 ge0Var) {
        super(ge0Var);
        this.u = zt2Var;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.t = obj;
        this.v |= Integer.MIN_VALUE;
        return this.u.a(this);
    }
}
