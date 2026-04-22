package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class s31 extends ge0 {
    public t31 t;
    public Object u;
    public /* synthetic */ Object v;
    public final /* synthetic */ t31 w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s31(t31 t31Var, ee0 ee0Var) {
        super(ee0Var);
        this.w = t31Var;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        return this.w.emit(null, this);
    }
}
