package ads_mobile_sdk;

import defpackage.rp4;
import defpackage.yc2;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class o32 extends defpackage.ge0 {
    public q32 a;
    public Object b;
    public rp4 c;
    public yc2 d;
    public /* synthetic */ Object e;
    public final /* synthetic */ q32 f;
    public int g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o32(q32 q32Var, defpackage.ee0 ee0Var) {
        super(ee0Var);
        this.f = q32Var;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.e = obj;
        this.g |= Integer.MIN_VALUE;
        return this.f.a(null, null, this);
    }
}
