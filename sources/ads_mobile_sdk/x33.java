package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.q81;
import defpackage.wx4;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class x33 extends dv3 implements q81 {
    public final /* synthetic */ f43 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x33(f43 f43Var, defpackage.ee0 ee0Var) {
        super(1, ee0Var);
        this.a = f43Var;
    }

    @Override // defpackage.q81
    public final Object invoke(Object obj) {
        return new x33(this.a, (defpackage.ee0) obj).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        wx4.L(obj);
        f43 f43Var = this.a;
        return f43Var.o.a(f43Var.p, f43Var.f.a.a.e());
    }
}
