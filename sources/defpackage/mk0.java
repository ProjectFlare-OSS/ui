package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class mk0 extends ge0 {
    public int A;
    public Object t;
    public Object u;
    public Object v;
    public v33 w;
    public gl0 x;
    public /* synthetic */ Object y;
    public final /* synthetic */ nk0 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mk0(nk0 nk0Var, ge0 ge0Var) {
        super(ge0Var);
        this.z = nk0Var;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.y = obj;
        this.A |= Integer.MIN_VALUE;
        return this.z.a(null, this);
    }
}
