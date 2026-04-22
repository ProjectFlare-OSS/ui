package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class f53 extends ge0 {
    public Object t;
    public yc2 u;
    public /* synthetic */ Object v;
    public final /* synthetic */ g53 w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f53(g53 g53Var, ge0 ge0Var) {
        super(ge0Var);
        this.w = g53Var;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        return this.w.b(this);
    }
}
