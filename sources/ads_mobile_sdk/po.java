package ads_mobile_sdk;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class po extends defpackage.ge0 {
    public /* synthetic */ Object a;
    public final /* synthetic */ qo b;
    public int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public po(qo qoVar, defpackage.ee0 ee0Var) {
        super(ee0Var);
        this.b = qoVar;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.c |= Integer.MIN_VALUE;
        return qo.c(this.b, this);
    }
}
