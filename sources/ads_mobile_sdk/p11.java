package ads_mobile_sdk;

import defpackage.yc2;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class p11 extends defpackage.ge0 {
    public Object a;
    public yc2 b;
    public boolean c;
    public /* synthetic */ Object d;
    public final /* synthetic */ t11 e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p11(t11 t11Var, defpackage.ee0 ee0Var) {
        super(ee0Var);
        this.e = t11Var;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return t11.a(this.e, false, (defpackage.ee0) this);
    }
}
