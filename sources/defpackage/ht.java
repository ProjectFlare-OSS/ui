package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ht extends ge0 {
    public /* synthetic */ Object t;
    public int u;
    public final /* synthetic */ jt v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ht(jt jtVar, ee0 ee0Var) {
        super(ee0Var);
        this.v = jtVar;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.t = obj;
        this.u |= Integer.MIN_VALUE;
        return this.v.emit(null, this);
    }
}
