package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class j34 extends ge0 {
    public final /* synthetic */ n34 A;
    public int B;
    public au2 t;
    public String u;
    public String[] v;
    public int w;
    public int x;
    public int y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j34(n34 n34Var, ge0 ge0Var) {
        super(ge0Var);
        this.A = n34Var;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.z = obj;
        this.B |= Integer.MIN_VALUE;
        return n34.c(this.A, null, 0, this);
    }
}
