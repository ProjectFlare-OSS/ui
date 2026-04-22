package ads_mobile_sdk;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class rd extends defpackage.ge0 {
    public ud a;
    public /* synthetic */ Object b;
    public final /* synthetic */ ud c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rd(ud udVar, defpackage.ee0 ee0Var) {
        super(ee0Var);
        this.c = udVar;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return ud.c(this.c, this);
    }
}
