package ads_mobile_sdk;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class jk1 extends defpackage.ge0 {
    public /* synthetic */ Object a;
    public int b;
    public final /* synthetic */ kk1 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jk1(kk1 kk1Var, defpackage.ee0 ee0Var) {
        super(ee0Var);
        this.c = kk1Var;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.emit(null, this);
    }
}
