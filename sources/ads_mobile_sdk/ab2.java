package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.tm4;
import defpackage.wx4;
import defpackage.xv4;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ab2 extends dv3 implements defpackage.e91 {
    public final /* synthetic */ xv4 a;
    public final /* synthetic */ tm4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ab2(xv4 xv4Var, tm4 tm4Var, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.a = xv4Var;
        this.b = tm4Var;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new ab2(this.a, this.b, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return new ab2(this.a, this.b, (defpackage.ee0) obj2).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        wx4.L(obj);
        this.a.a(((eb2) this.b).a);
        return y44.a;
    }
}
