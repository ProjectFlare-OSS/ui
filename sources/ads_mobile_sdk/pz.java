package ads_mobile_sdk;

import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class pz extends defpackage.ge0 {
    public xz a;
    public wv0 b;
    public UUID c;
    public /* synthetic */ Object d;
    public final /* synthetic */ xz e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pz(xz xzVar, defpackage.ee0 ee0Var) {
        super(ee0Var);
        this.e = xzVar;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.a((wv0) null, (UUID) null, this);
    }
}
