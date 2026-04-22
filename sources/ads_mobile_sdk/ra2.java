package ads_mobile_sdk;

import defpackage.xv4;
import defpackage.ye0;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ra2 extends defpackage.ge0 {
    public db2 a;
    public xv4 b;
    public ye0 c;
    public /* synthetic */ Object d;
    public final /* synthetic */ db2 e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ra2(db2 db2Var, defpackage.ee0 ee0Var) {
        super(ee0Var);
        this.e = db2Var;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return db2.a(this.e, null, this);
    }
}
