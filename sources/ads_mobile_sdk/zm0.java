package ads_mobile_sdk;

import defpackage.yc2;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class zm0 extends defpackage.ge0 {
    public Object a;
    public yc2 b;
    public /* synthetic */ Object c;
    public final /* synthetic */ vn0 d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zm0(vn0 vn0Var, defpackage.ee0 ee0Var) {
        super(ee0Var);
        this.d = vn0Var;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return vn0.a(this.d, this);
    }
}
