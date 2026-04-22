package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class q10 extends ge0 {
    public r10 t;
    public Object u;
    public ep1 v;
    public /* synthetic */ Object w;
    public final /* synthetic */ r10 x;
    public int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q10(r10 r10Var, ee0 ee0Var) {
        super(ee0Var);
        this.x = r10Var;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.w = obj;
        this.y |= Integer.MIN_VALUE;
        return this.x.emit(null, this);
    }
}
