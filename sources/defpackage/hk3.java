package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class hk3 extends ge0 {
    public String t;
    public fk3 u;
    public /* synthetic */ Object v;
    public final /* synthetic */ ik3 w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hk3(ik3 ik3Var, ee0 ee0Var) {
        super(ee0Var);
        this.w = ik3Var;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        return ik3.a(this.w, null, null, this);
    }
}
