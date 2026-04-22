package ads_mobile_sdk;

import defpackage.yc2;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class hg2 extends defpackage.ge0 {
    public og2 a;
    public yc2 b;
    public /* synthetic */ Object c;
    public final /* synthetic */ og2 d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hg2(og2 og2Var, defpackage.ee0 ee0Var) {
        super(ee0Var);
        this.d = og2Var;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return og2.a(this.d, this);
    }
}
