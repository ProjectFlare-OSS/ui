package ads_mobile_sdk;

import defpackage.yc2;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class g40 extends defpackage.ge0 {
    public n40 a;
    public String b;
    public String c;
    public yc2 d;
    public /* synthetic */ Object e;
    public final /* synthetic */ n40 f;
    public int g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g40(n40 n40Var, defpackage.ee0 ee0Var) {
        super(ee0Var);
        this.f = n40Var;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.e = obj;
        this.g |= Integer.MIN_VALUE;
        return this.f.a((String) null, (List) null, this);
    }
}
