package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class g41 extends ge0 {
    public /* synthetic */ Object t;
    public int u;
    public final /* synthetic */ w31 v;
    public Object w;
    public j31 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g41(w31 w31Var, ee0 ee0Var) {
        super(ee0Var);
        this.v = w31Var;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.t = obj;
        this.u |= Integer.MIN_VALUE;
        return this.v.emit(null, this);
    }
}
