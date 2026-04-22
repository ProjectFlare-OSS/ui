package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.ki4;
import defpackage.wx4;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class zb2 extends dv3 implements defpackage.e91 {
    public final /* synthetic */ gc2 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zb2(gc2 gc2Var, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.a = gc2Var;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new zb2(this.a, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return new zb2(this.a, (defpackage.ee0) obj2).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        wx4.L(obj);
        gc2 gc2Var = this.a;
        if (gc2Var.w.getValue(gc2Var, gc2.y[0]) == null) {
            return y44.a;
        }
        ki4.p();
        return null;
    }
}
