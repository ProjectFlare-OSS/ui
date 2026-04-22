package ads_mobile_sdk;

import defpackage.yc2;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class cl0 extends defpackage.ge0 {
    public ll0 a;
    public yc2 b;
    public /* synthetic */ Object c;
    public final /* synthetic */ ll0 d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cl0(ll0 ll0Var, defpackage.ee0 ee0Var) {
        super(ee0Var);
        this.d = ll0Var;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return ll0.b(this.d, this);
    }
}
