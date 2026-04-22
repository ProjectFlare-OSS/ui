package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class u31 extends ge0 {
    public /* synthetic */ Object t;
    public int u;
    public final /* synthetic */ pt v;
    public w31 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u31(pt ptVar, ee0 ee0Var) {
        super(ee0Var);
        this.v = ptVar;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.t = obj;
        this.u |= Integer.MIN_VALUE;
        return this.v.collect(null, this);
    }
}
