package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class p0 extends ge0 {
    public sb3 t;
    public /* synthetic */ Object u;
    public final /* synthetic */ kt v;
    public int w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(kt ktVar, ee0 ee0Var) {
        super(ee0Var);
        this.v = ktVar;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.u = obj;
        this.w |= Integer.MIN_VALUE;
        return this.v.collect(null, this);
    }
}
