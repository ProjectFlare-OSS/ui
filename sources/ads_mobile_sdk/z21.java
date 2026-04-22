package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.wx4;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class z21 extends dv3 implements defpackage.e91 {
    public final /* synthetic */ y21 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z21(y21 y21Var, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.a = y21Var;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new z21(this.a, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        y21 y21Var = this.a;
        new z21(y21Var, (defpackage.ee0) obj2);
        wx4.L(y44.a);
        return y21Var;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        wx4.L(obj);
        return this.a;
    }
}
