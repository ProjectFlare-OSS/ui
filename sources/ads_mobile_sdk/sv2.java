package ads_mobile_sdk;

import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class sv2 extends defpackage.ge0 {
    public uv2 a;
    public p23 b;
    public Closeable c;
    public bs0 d;
    public /* synthetic */ Object e;
    public final /* synthetic */ uv2 f;
    public int g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sv2(uv2 uv2Var, defpackage.ee0 ee0Var) {
        super(ee0Var);
        this.f = uv2Var;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.e = obj;
        this.g |= Integer.MIN_VALUE;
        return uv2.a(this.f, this);
    }
}
