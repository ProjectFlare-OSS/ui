package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.n80;
import defpackage.wx4;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class an0 extends dv3 implements defpackage.e91 {
    public final /* synthetic */ n80 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public an0(n80 n80Var, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.a = n80Var;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new an0(this.a, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return new an0(this.a, (defpackage.ee0) obj2).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        wx4.L(obj);
        this.a.finish();
        return y44.a;
    }
}
