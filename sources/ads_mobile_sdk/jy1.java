package ads_mobile_sdk;

import defpackage.ly4;
import defpackage.yc2;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class jy1 extends defpackage.ge0 {
    public qy1 a;
    public Object b;
    public yc2 c;
    public /* synthetic */ Object d;
    public final /* synthetic */ qy1 e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jy1(qy1 qy1Var, defpackage.ee0 ee0Var) {
        super(ee0Var);
        this.e = qy1Var;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return qy1.a(this.e, (ly4) null, this);
    }
}
