package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.dx4;
import defpackage.n80;
import defpackage.wx4;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class bk0 extends dv3 implements defpackage.e91 {
    public final /* synthetic */ dx4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bk0(dx4 dx4Var, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.a = dx4Var;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new bk0(this.a, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return new bk0(this.a, (defpackage.ee0) obj2).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        wx4.L(obj);
        dx4 dx4Var = this.a;
        yr yrVar = yr.CUSTOM;
        vn0 vn0Var = (vn0) dx4Var;
        vn0Var.getClass();
        yrVar.getClass();
        vn0Var.t = yrVar;
        n80 n80Var = vn0Var.l;
        if (n80Var != null) {
            n80Var.finish();
        }
        return y44.a;
    }
}
