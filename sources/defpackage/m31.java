package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class m31 extends ge0 {
    public /* synthetic */ Object t;
    public int u;
    public final /* synthetic */ n31 v;
    public Object w;
    public j31 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m31(n31 n31Var, ee0 ee0Var) {
        super(ee0Var);
        this.v = n31Var;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.t = obj;
        this.u |= Integer.MIN_VALUE;
        return this.v.collect(null, this);
    }
}
