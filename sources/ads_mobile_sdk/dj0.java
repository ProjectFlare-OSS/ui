package ads_mobile_sdk;

import defpackage.rl4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class dj0 extends defpackage.ge0 {
    public ss0 a;
    public h1 b;
    public hc0 c;
    public /* synthetic */ Object d;
    public final /* synthetic */ rl4 e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dj0(rl4 rl4Var, defpackage.ee0 ee0Var) {
        super(ee0Var);
        this.e = rl4Var;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return rl4.a(this.e, null, null, null, this);
    }
}
