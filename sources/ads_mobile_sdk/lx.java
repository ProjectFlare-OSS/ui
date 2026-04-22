package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.wx4;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class lx extends dv3 implements defpackage.e91 {
    public /* synthetic */ Object a;
    public final /* synthetic */ bj1 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lx(bj1 bj1Var, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.b = bj1Var;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        lx lxVar = new lx(this.b, ee0Var);
        lxVar.a = obj;
        return lxVar;
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        lx lxVar = new lx(this.b, (defpackage.ee0) obj2);
        lxVar.a = (bs0) obj;
        return lxVar.invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        wx4.L(obj);
        ((bs0) this.a).b().n = this.b;
        return y44.a;
    }
}
