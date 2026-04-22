package ads_mobile_sdk;

import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class bv0 extends defpackage.ge0 {
    public Object a;
    public Object b;
    public defpackage.sh2 c;
    public UUID d;
    public int e;
    public /* synthetic */ Object f;
    public final /* synthetic */ dv0 g;
    public int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bv0(dv0 dv0Var, defpackage.ee0 ee0Var) {
        super(ee0Var);
        this.g = dv0Var;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.f = obj;
        this.h |= Integer.MIN_VALUE;
        return this.g.a((defpackage.s53) null, (defpackage.sh2) null, this);
    }
}
