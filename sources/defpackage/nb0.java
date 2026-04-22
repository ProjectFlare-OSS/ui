package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class nb0 extends ge0 {
    public /* synthetic */ Object A;
    public final /* synthetic */ ob0 B;
    public int C;
    public boolean t;
    public Object u;
    public Object v;
    public v33 w;
    public ye0 x;
    public v33 y;
    public uk5 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nb0(ob0 ob0Var, ge0 ge0Var) {
        super(ge0Var);
        this.B = ob0Var;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.A = obj;
        this.C |= Integer.MIN_VALUE;
        return this.B.o(false, null, this);
    }
}
