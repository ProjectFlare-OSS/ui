package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class tz0 extends ge0 {
    public uz0 t;
    public Object u;
    public Object v;
    public yz0 w;
    public /* synthetic */ Object x;
    public final /* synthetic */ uz0 y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tz0(uz0 uz0Var, ge0 ge0Var) {
        super(ge0Var);
        this.y = uz0Var;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        return this.y.b(null, this);
    }
}
