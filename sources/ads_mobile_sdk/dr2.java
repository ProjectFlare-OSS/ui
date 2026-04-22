package ads_mobile_sdk;

import defpackage.ol3;
import defpackage.pl3;
import defpackage.yc2;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class dr2 extends defpackage.ge0 {
    public hr2 a;
    public String b;
    public ol3 c;
    public pl3 d;
    public yc2 e;
    public /* synthetic */ Object f;
    public final /* synthetic */ hr2 g;
    public int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dr2(hr2 hr2Var, defpackage.ee0 ee0Var) {
        super(ee0Var);
        this.g = hr2Var;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.f = obj;
        this.h |= Integer.MIN_VALUE;
        return this.g.a(null, null, null, this);
    }
}
