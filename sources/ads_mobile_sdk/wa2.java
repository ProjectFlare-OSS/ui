package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.mk5;
import defpackage.sj4;
import defpackage.wx4;
import defpackage.xv4;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class wa2 extends dv3 implements defpackage.e91 {
    public final /* synthetic */ xv4 a;
    public final /* synthetic */ defpackage.zy1 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wa2(defpackage.zy1 zy1Var, xv4 xv4Var, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.a = xv4Var;
        this.b = zy1Var;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new wa2(this.b, this.a, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        xv4 xv4Var = this.a;
        return new wa2(this.b, xv4Var, (defpackage.ee0) obj2).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        wx4.L(obj);
        sj4 sj4Var = dr0.f;
        xv4 xv4Var = this.a;
        mk5.T(wx4.e(defpackage.cg2.b.plus(getContext()).minusKey(l33.b).minusKey(defpackage.tx.q).minusKey(defpackage.tx.y)), null, new va2(this.b, xv4Var, null), 3);
        return y44.a;
    }
}
