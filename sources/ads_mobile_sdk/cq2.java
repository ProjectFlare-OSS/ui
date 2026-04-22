package ads_mobile_sdk;

import defpackage.yc2;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class cq2 extends defpackage.ge0 {
    public iq2 a;
    public defpackage.p70 b;
    public yc2 c;
    public boolean d;
    public /* synthetic */ Object e;
    public final /* synthetic */ iq2 f;
    public int g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cq2(iq2 iq2Var, defpackage.ee0 ee0Var) {
        super(ee0Var);
        this.f = iq2Var;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.e = obj;
        this.g |= Integer.MIN_VALUE;
        return this.f.b(false, this);
    }
}
