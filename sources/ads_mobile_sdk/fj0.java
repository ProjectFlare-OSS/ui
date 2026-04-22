package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.wx4;
import defpackage.y44;
import defpackage.z15;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class fj0 extends dv3 implements defpackage.e91 {
    public /* synthetic */ Object a;
    public final /* synthetic */ z15 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fj0(z15 z15Var, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.b = z15Var;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        fj0 fj0Var = new fj0(this.b, ee0Var);
        fj0Var.a = obj;
        return fj0Var;
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        fj0 fj0Var = new fj0(this.b, (defpackage.ee0) obj2);
        fj0Var.a = (bs0) obj;
        return fj0Var.invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        wx4.L(obj);
        ((bs0) this.a).n = this.b;
        return y44.a;
    }
}
