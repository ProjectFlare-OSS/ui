package ads_mobile_sdk;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class rm extends defpackage.ge0 {
    public sm a;
    public double b;
    public boolean c;
    public /* synthetic */ Object d;
    public final /* synthetic */ sm e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rm(sm smVar, defpackage.ee0 ee0Var) {
        super(ee0Var);
        this.e = smVar;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return sm.a(this.e, null, 0.0d, false, this);
    }
}
