package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class h14 extends ge0 {
    public i14 t;
    public /* synthetic */ Object u;
    public final /* synthetic */ i14 v;
    public int w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h14(i14 i14Var, ee0 ee0Var) {
        super(ee0Var);
        this.v = i14Var;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.u = obj;
        this.w |= Integer.MIN_VALUE;
        return i14.d(this.v, null, this);
    }
}
