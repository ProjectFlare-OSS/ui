package ads_mobile_sdk;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class j1 extends defpackage.ge0 {
    public l1 a;
    public p23 b;
    public p23 c;
    public /* synthetic */ Object d;
    public final /* synthetic */ l1 e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1(l1 l1Var, defpackage.ee0 ee0Var) {
        super(ee0Var);
        this.e = l1Var;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return l1.a(this.e, null, 0, this);
    }
}
