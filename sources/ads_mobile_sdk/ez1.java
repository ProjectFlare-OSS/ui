package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.wx4;
import defpackage.xq4;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ez1 extends dv3 implements defpackage.e91 {
    public final /* synthetic */ mz1 a;
    public final /* synthetic */ xq4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ez1(mz1 mz1Var, xq4 xq4Var, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.a = mz1Var;
        this.b = xq4Var;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new ez1(this.a, this.b, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return new ez1(this.a, this.b, (defpackage.ee0) obj2).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        wx4.L(obj);
        ex1 ex1Var = this.a.f;
        xq4 xq4Var = this.b;
        ex1Var.getClass();
        xq4Var.getClass();
        return (y44) ex1Var.f.b("FinishOmidSession", new tw1(xq4Var));
    }
}
