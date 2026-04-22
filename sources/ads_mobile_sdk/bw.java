package ads_mobile_sdk;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class bw extends defpackage.ge0 {
    public fw a;
    public String b;
    public cu c;
    public /* synthetic */ Object d;
    public final /* synthetic */ fw e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bw(fw fwVar, defpackage.ee0 ee0Var) {
        super(ee0Var);
        this.e = fwVar;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.a((String) null, this);
    }
}
