package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class q41 extends nt1 implements q81 {
    public final /* synthetic */ v33 i;
    public final /* synthetic */ int j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q41(v33 v33Var, int i) {
        super(1);
        this.i = v33Var;
        this.j = i;
    }

    @Override // defpackage.q81
    public final Object invoke(Object obj) {
        Boolean boolValueOf = Boolean.valueOf(((v41) obj).f0(this.j));
        this.i.a = boolValueOf;
        return boolValueOf;
    }
}
