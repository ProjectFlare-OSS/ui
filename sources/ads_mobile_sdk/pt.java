package ads_mobile_sdk;

import defpackage.ev4;
import defpackage.yc2;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class pt extends defpackage.ge0 {
    public zt a;
    public ev4 b;
    public yc2 c;
    public /* synthetic */ Object d;
    public final /* synthetic */ zt e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pt(zt ztVar, defpackage.ee0 ee0Var) {
        super(ee0Var);
        this.e = ztVar;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.a((defpackage.fq1) null, this);
    }
}
