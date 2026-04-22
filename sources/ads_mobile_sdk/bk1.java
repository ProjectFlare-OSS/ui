package ads_mobile_sdk;

import defpackage.yc2;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class bk1 extends defpackage.ge0 {
    public dk1 a;
    public f93 b;
    public yc2 c;
    public /* synthetic */ Object d;
    public final /* synthetic */ dk1 e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bk1(dk1 dk1Var, defpackage.ee0 ee0Var) {
        super(ee0Var);
        this.e = dk1Var;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return dk1.a(this.e, null, this);
    }
}
