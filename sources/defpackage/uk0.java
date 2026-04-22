package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class uk0 extends ge0 {
    public gl0 t;
    public ad2 u;
    public /* synthetic */ Object v;
    public final /* synthetic */ gl0 w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uk0(gl0 gl0Var, ge0 ge0Var) {
        super(ge0Var);
        this.w = gl0Var;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        return gl0.b(this.w, this);
    }
}
