package ads_mobile_sdk;

import defpackage.yx4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class pk0 extends defpackage.ge0 {
    public rk0 a;
    public yx4 b;
    public /* synthetic */ Object c;
    public final /* synthetic */ rk0 d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pk0(rk0 rk0Var, defpackage.ee0 ee0Var) {
        super(ee0Var);
        this.d = rk0Var;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return rk0.b(this.d, (yx4) null, this);
    }
}
