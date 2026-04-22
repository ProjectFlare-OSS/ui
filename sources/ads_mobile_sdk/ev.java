package ads_mobile_sdk;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ev extends defpackage.ge0 {
    public fw a;
    public cu b;
    public boolean c;
    public /* synthetic */ Object d;
    public final /* synthetic */ fw e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ev(fw fwVar, defpackage.ee0 ee0Var) {
        super(ee0Var);
        this.e = fwVar;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return fw.a(this.e, false, (defpackage.ee0) this);
    }
}
