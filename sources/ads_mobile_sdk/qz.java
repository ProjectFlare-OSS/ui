package ads_mobile_sdk;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class qz extends defpackage.ge0 {
    public xz a;
    public tv0 b;
    public tv0 c;
    public String d;
    public /* synthetic */ Object e;
    public final /* synthetic */ xz f;
    public int g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qz(xz xzVar, defpackage.ee0 ee0Var) {
        super(ee0Var);
        this.f = xzVar;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.e = obj;
        this.g |= Integer.MIN_VALUE;
        return this.f.a((String) null, (Map) null, this);
    }
}
