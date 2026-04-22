package ads_mobile_sdk;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class zi1 extends defpackage.ge0 {
    public bj1 a;
    public tv0 b;
    public String c;
    public /* synthetic */ Object d;
    public final /* synthetic */ bj1 e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zi1(bj1 bj1Var, defpackage.ee0 ee0Var) {
        super(ee0Var);
        this.e = bj1Var;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.a(null, null, this);
    }
}
