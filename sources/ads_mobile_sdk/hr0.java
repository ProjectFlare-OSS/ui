package ads_mobile_sdk;

import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class hr0 extends defpackage.ge0 {
    public bs0 a;
    public Object b;
    public String c;
    public UUID d;
    public defpackage.p70 e;
    public /* synthetic */ Object f;
    public final /* synthetic */ bs0 g;
    public int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hr0(bs0 bs0Var, defpackage.ee0 ee0Var) {
        super(ee0Var);
        this.g = bs0Var;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.f = obj;
        this.h |= Integer.MIN_VALUE;
        return this.g.a(null, null, null, this);
    }
}
