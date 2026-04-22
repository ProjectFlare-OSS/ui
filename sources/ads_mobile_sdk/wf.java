package ads_mobile_sdk;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class wf extends defpackage.ge0 {
    public yf a;
    public /* synthetic */ Object b;
    public final /* synthetic */ yf c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wf(yf yfVar, defpackage.ee0 ee0Var) {
        super(ee0Var);
        this.c = yfVar;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return yf.a(this.c, this);
    }
}
