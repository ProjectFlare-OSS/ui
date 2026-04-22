package ads_mobile_sdk;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class jn1 extends defpackage.ge0 {
    public ln1 a;
    public String b;
    public long c;
    public long d;
    public /* synthetic */ Object e;
    public final /* synthetic */ ln1 f;
    public int g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jn1(ln1 ln1Var, defpackage.ee0 ee0Var) {
        super(ee0Var);
        this.f = ln1Var;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.e = obj;
        this.g |= Integer.MIN_VALUE;
        return this.f.b(this);
    }
}
