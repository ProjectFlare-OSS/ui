package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class pq2 extends ge0 {
    public int t;
    public /* synthetic */ Object u;
    public final /* synthetic */ tq2 v;
    public int w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pq2(tq2 tq2Var, ge0 ge0Var) {
        super(ge0Var);
        this.v = tq2Var;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.u = obj;
        this.w |= Integer.MIN_VALUE;
        return this.v.e(null, null, this);
    }
}
