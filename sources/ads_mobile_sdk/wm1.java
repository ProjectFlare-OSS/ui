package ads_mobile_sdk;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class wm1 extends defpackage.ge0 {
    public Object a;
    public Object b;
    public /* synthetic */ Object c;
    public final /* synthetic */ bn1 d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wm1(bn1 bn1Var, defpackage.ee0 ee0Var) {
        super(ee0Var);
        this.d = bn1Var;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.e(this);
    }
}
