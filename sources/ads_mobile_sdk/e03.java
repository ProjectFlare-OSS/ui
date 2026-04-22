package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.mk5;
import defpackage.wx4;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class e03 extends dv3 implements defpackage.e91 {
    public final /* synthetic */ f03 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e03(f03 f03Var, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.a = f03Var;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new e03(this.a, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return new e03(this.a, (defpackage.ee0) obj2).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        defpackage.zv0 zv0Var = defpackage.zv0.a;
        wx4.L(obj);
        a03 a03Var = (a03) this.a.c;
        g1 g1Var = a03Var.b.n0;
        if (g1Var == g1.THIRD_PARTY_SDK_CALLBACK) {
            defpackage.kf0 kf0Var = a03Var.a;
            pz2 pz2Var = new pz2(a03Var, null);
            kf0Var.getClass();
            mk5.T(kf0Var, zv0Var, new q33(pz2Var, null), 2);
        } else if (g1Var == g1.ON_AD_SHOW) {
            defpackage.kf0 kf0Var2 = a03Var.a;
            qz2 qz2Var = new qz2(a03Var, null);
            kf0Var2.getClass();
            a03Var.g = mk5.T(kf0Var2, zv0Var, new q33(qz2Var, null), 2);
        }
        return y44.a;
    }
}
