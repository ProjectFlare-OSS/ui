package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.vl5;
import defpackage.wx4;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class x31 extends dv3 implements defpackage.e91 {
    public final /* synthetic */ c41 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x31(c41 c41Var, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.a = c41Var;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new x31(this.a, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return new x31(this.a, (defpackage.ee0) obj2).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        wx4.L(obj);
        n31 n31Var = this.a.h.b;
        if (n31Var != null) {
            n31Var.a = 3;
            if (n31Var.e != null) {
                vl5.f("Unbinding from service.");
                n31Var.b.unbindService(n31Var.e);
                n31Var.e = null;
            }
            n31Var.d = null;
        }
        return y44.a;
    }
}
