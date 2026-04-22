package ads_mobile_sdk;

import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class vp1 extends defpackage.ge0 {
    public xp1 a;
    public p23 b;
    public Closeable c;
    public bs0 d;
    public /* synthetic */ Object e;
    public final /* synthetic */ xp1 f;
    public int g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vp1(xp1 xp1Var, defpackage.ee0 ee0Var) {
        super(ee0Var);
        this.f = xp1Var;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.e = obj;
        this.g |= Integer.MIN_VALUE;
        return xp1.a(this.f, null, this);
    }
}
