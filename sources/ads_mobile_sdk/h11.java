package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.wx4;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class h11 extends dv3 implements defpackage.e91 {
    public final /* synthetic */ defpackage.vh2 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h11(defpackage.ee0 ee0Var, defpackage.vh2 vh2Var) {
        super(2, ee0Var);
        this.a = vh2Var;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new h11(ee0Var, this.a);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return new h11((defpackage.ee0) obj2, this.a).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        wx4.L(obj);
        this.a.a(t11.I);
        return y44.a;
    }
}
