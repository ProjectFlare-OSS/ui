package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class zk0 extends ge0 {
    public gl0 t;
    public vq3 u;
    public boolean v;
    public /* synthetic */ Object w;
    public final /* synthetic */ gl0 x;
    public int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zk0(gl0 gl0Var, ee0 ee0Var) {
        super(ee0Var);
        this.x = gl0Var;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.w = obj;
        this.y |= Integer.MIN_VALUE;
        return gl0.e(this.x, false, this);
    }
}
