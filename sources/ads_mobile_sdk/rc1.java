package ads_mobile_sdk;

import defpackage.yc2;
import defpackage.yi4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class rc1 extends defpackage.ge0 {
    public tc1 a;
    public String b;
    public yi4 c;
    public Object d;
    public yc2 e;
    public /* synthetic */ Object f;
    public final /* synthetic */ tc1 g;
    public int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rc1(tc1 tc1Var, defpackage.ee0 ee0Var) {
        super(ee0Var);
        this.g = tc1Var;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.f = obj;
        this.h |= Integer.MIN_VALUE;
        return tc1.a(this.g, (String) null, (yi4) null, this);
    }
}
