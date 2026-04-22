package ads_mobile_sdk;

import org.chromium.net.CronetEngine;
import org.chromium.net.CronetProvider;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class b00 extends defpackage.ge0 {
    public d00 a;
    public CronetProvider b;
    public defpackage.p70 c;
    public CronetEngine.Builder d;
    public /* synthetic */ Object e;
    public final /* synthetic */ d00 f;
    public int g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b00(d00 d00Var, defpackage.ee0 ee0Var) {
        super(ee0Var);
        this.f = d00Var;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.e = obj;
        this.g |= Integer.MIN_VALUE;
        return d00.a(this.f, null, null, this);
    }
}
