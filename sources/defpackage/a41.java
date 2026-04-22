package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class a41 extends ge0 {
    public w31 t;
    public /* synthetic */ Object u;
    public int v;
    public final /* synthetic */ w31 w;
    public Object x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a41(w31 w31Var, ee0 ee0Var) {
        super(ee0Var);
        this.w = w31Var;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.u = obj;
        this.v |= Integer.MIN_VALUE;
        return this.w.emit(null, this);
    }
}
