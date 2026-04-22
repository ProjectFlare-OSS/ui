package ads_mobile_sdk;

import org.chromium.net.CronetEngine;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class wz extends defpackage.ge0 {
    public xz a;
    public CronetEngine.Builder b;
    public Long c;
    public CronetEngine.Builder d;
    public /* synthetic */ Object e;
    public final /* synthetic */ xz f;
    public int g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wz(xz xzVar, defpackage.ee0 ee0Var) {
        super(ee0Var);
        this.f = xzVar;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.e = obj;
        this.g |= Integer.MIN_VALUE;
        return xz.a(this.f, (CronetEngine.Builder) null, (Long) null, this);
    }
}
