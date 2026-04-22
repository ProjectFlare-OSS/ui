package ads_mobile_sdk;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class pb1 extends defpackage.ge0 {
    public tb1 a;
    public /* synthetic */ Object b;
    public final /* synthetic */ tb1 c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pb1(tb1 tb1Var, defpackage.ee0 ee0Var) {
        super(ee0Var);
        this.c = tb1Var;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return tb1.a(this.c, (String) null, this);
    }
}
