package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class k34 extends ge0 {
    public int A;
    public au2 t;
    public String u;
    public String[] v;
    public int w;
    public int x;
    public /* synthetic */ Object y;
    public final /* synthetic */ n34 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k34(n34 n34Var, ge0 ge0Var) {
        super(ge0Var);
        this.z = n34Var;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.y = obj;
        this.A |= Integer.MIN_VALUE;
        return n34.d(this.z, null, 0, this);
    }
}
