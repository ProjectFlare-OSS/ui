package ads_mobile_sdk;

import defpackage.e73;
import defpackage.yc2;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class hf2 extends defpackage.ge0 {
    public xf2 a;
    public Object b;
    public e73 c;
    public yc2 d;
    public /* synthetic */ Object e;
    public final /* synthetic */ xf2 f;
    public int g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hf2(xf2 xf2Var, defpackage.ee0 ee0Var) {
        super(ee0Var);
        this.f = xf2Var;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.e = obj;
        this.g |= Integer.MIN_VALUE;
        return xf2.a(this.f, this);
    }
}
