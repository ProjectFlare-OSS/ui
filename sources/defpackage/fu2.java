package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class fu2 extends ge0 {
    public Object t;
    public Throwable u;
    public int v;
    public /* synthetic */ Object w;
    public final /* synthetic */ hu2 x;
    public int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fu2(hu2 hu2Var, ge0 ge0Var) {
        super(ge0Var);
        this.x = hu2Var;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.w = obj;
        this.y |= Integer.MIN_VALUE;
        return this.x.g(null, null, this);
    }
}
