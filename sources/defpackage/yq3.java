package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class yq3 extends ge0 {
    public int A;
    public zq3 t;
    public j31 u;
    public ar3 v;
    public ep1 w;
    public Object x;
    public /* synthetic */ Object y;
    public final /* synthetic */ zq3 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yq3(zq3 zq3Var, ee0 ee0Var) {
        super(ee0Var);
        this.z = zq3Var;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        this.y = obj;
        this.A |= Integer.MIN_VALUE;
        this.z.collect(null, this);
        return lf0.a;
    }
}
