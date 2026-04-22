package ads_mobile_sdk;

import defpackage.vn4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class gf1 extends defpackage.ge0 {
    public vn4 a;
    public /* synthetic */ Object b;
    public final /* synthetic */ vn4 c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gf1(vn4 vn4Var, defpackage.ee0 ee0Var) {
        super(ee0Var);
        this.c = vn4Var;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.a(null, this);
    }
}
