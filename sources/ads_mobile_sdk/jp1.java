package ads_mobile_sdk;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class jp1 extends defpackage.ge0 {
    public String a;
    public /* synthetic */ Object b;
    public final /* synthetic */ np1 c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jp1(np1 np1Var, defpackage.ee0 ee0Var) {
        super(ee0Var);
        this.c = np1Var;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return np1.a(this.c, (defpackage.fq1) null, this);
    }
}
