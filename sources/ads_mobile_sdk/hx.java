package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.wx4;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class hx extends dv3 implements defpackage.e91 {
    public /* synthetic */ Object a;
    public final /* synthetic */ e2 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hx(e2 e2Var, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.b = e2Var;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        hx hxVar = new hx(this.b, ee0Var);
        hxVar.a = obj;
        return hxVar;
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        hx hxVar = new hx(this.b, (defpackage.ee0) obj2);
        hxVar.a = (bs0) obj;
        return hxVar.invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        wx4.L(obj);
        ks0 ks0VarB = ((bs0) this.a).b();
        ks0VarB.m.setValue(ks0VarB, ks0.t[3], this.b);
        return y44.a;
    }
}
