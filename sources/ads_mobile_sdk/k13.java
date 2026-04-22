package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.mk5;
import defpackage.sj4;
import defpackage.wx4;
import defpackage.y44;
import defpackage.y84;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class k13 extends dv3 implements defpackage.e91 {
    public final /* synthetic */ y84 a;
    public final /* synthetic */ boolean b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k13(y84 y84Var, defpackage.ee0 ee0Var, boolean z) {
        super(2, ee0Var);
        this.a = y84Var;
        this.b = z;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new k13(this.a, ee0Var, this.b);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return new k13(this.a, (defpackage.ee0) obj2, this.b).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        wx4.L(obj);
        sj4 sj4Var = dr0.f;
        mk5.T(wx4.e(defpackage.cg2.b.plus(getContext()).minusKey(l33.b).minusKey(defpackage.tx.q).minusKey(defpackage.tx.y)), null, new j13(this.a, null, this.b), 3);
        return y44.a;
    }
}
