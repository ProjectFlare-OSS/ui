package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.wx4;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class m53 extends dv3 implements defpackage.e91 {
    public /* synthetic */ Object a;

    public m53(defpackage.ee0 ee0Var) {
        super(2, ee0Var);
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        m53 m53Var = new m53(ee0Var);
        m53Var.a = obj;
        return m53Var;
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        m53 m53Var = new m53((defpackage.ee0) obj2);
        m53Var.a = (bs0) obj;
        return m53Var.invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        wx4.L(obj);
        ks0 ks0VarB = ((bs0) this.a).b();
        ks0VarB.l.setValue(ks0VarB, ks0.t[2], Boolean.TRUE);
        return y44.a;
    }
}
