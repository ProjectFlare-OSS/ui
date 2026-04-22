package ads_mobile_sdk;

import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class vc3 extends defpackage.ge0 {
    public xc3 a;
    public Uri b;
    public String c;
    public String d;
    public /* synthetic */ Object e;
    public final /* synthetic */ xc3 f;
    public int g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vc3(xc3 xc3Var, defpackage.ee0 ee0Var) {
        super(ee0Var);
        this.f = xc3Var;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.e = obj;
        this.g |= Integer.MIN_VALUE;
        return this.f.a(null, this);
    }
}
