package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class oh3 extends ge0 {
    public ph3 t;
    public /* synthetic */ Object u;
    public final /* synthetic */ ph3 v;
    public int w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oh3(ph3 ph3Var, ge0 ge0Var) {
        super(ge0Var);
        this.v = ph3Var;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.u = obj;
        this.w |= Integer.MIN_VALUE;
        return ph3.a(this.v, this);
    }
}
