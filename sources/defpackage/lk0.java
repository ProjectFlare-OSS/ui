package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class lk0 extends ge0 {
    public o14 t;
    public /* synthetic */ Object u;
    public final /* synthetic */ o14 v;
    public int w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lk0(o14 o14Var, ge0 ge0Var) {
        super(ge0Var);
        this.v = o14Var;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.u = obj;
        this.w |= Integer.MIN_VALUE;
        return this.v.r(this);
    }
}
