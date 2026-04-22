package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class r31 extends ge0 {
    public aq0 t;
    public /* synthetic */ Object u;
    public final /* synthetic */ aq0 v;
    public int w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r31(aq0 aq0Var, ee0 ee0Var) {
        super(ee0Var);
        this.v = aq0Var;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.u = obj;
        this.w |= Integer.MIN_VALUE;
        return this.v.emit(null, this);
    }
}
