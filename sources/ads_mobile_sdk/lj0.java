package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.wx4;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class lj0 extends dv3 implements defpackage.e91 {
    public /* synthetic */ Object a;

    public lj0(defpackage.ee0 ee0Var) {
        super(2, ee0Var);
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        lj0 lj0Var = new lj0(ee0Var);
        lj0Var.a = obj;
        return lj0Var;
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        lj0 lj0Var = new lj0((defpackage.ee0) obj2);
        lj0Var.a = (bs0) obj;
        return lj0Var.invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        wx4.L(obj);
        ks0 ks0VarB = ((bs0) this.a).b();
        ks0VarB.l.setValue(ks0VarB, ks0.t[2], Boolean.TRUE);
        return y44.a;
    }
}
