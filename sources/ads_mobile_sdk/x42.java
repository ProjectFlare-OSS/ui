package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.wx4;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class x42 extends dv3 implements defpackage.e91 {
    public /* synthetic */ Object a;
    public final /* synthetic */ zl2 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x42(zl2 zl2Var, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.b = zl2Var;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        x42 x42Var = new x42(this.b, ee0Var);
        x42Var.a = obj;
        return x42Var;
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        x42 x42Var = new x42(this.b, (defpackage.ee0) obj2);
        x42Var.a = (bs0) obj;
        return x42Var.invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        wx4.L(obj);
        ((bs0) this.a).b().r = this.b;
        return y44.a;
    }
}
