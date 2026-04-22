package ads_mobile_sdk;

import defpackage.ay4;
import defpackage.dv3;
import defpackage.mk5;
import defpackage.wx4;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class xo2 extends dv3 implements defpackage.e91 {
    public final /* synthetic */ yo2 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xo2(yo2 yo2Var, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.a = yo2Var;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new xo2(this.a, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return new xo2(this.a, (defpackage.ee0) obj2).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        wx4.L(obj);
        yo2 yo2Var = this.a;
        ay4 ay4Var = yo2Var.i;
        if (ay4Var != null) {
            int i = yo2Var.h;
            t11 t11Var = (t11) ay4Var;
            cm0 cm0Var = t11Var.i;
            cm0Var.getClass();
            if (i == ((Number) cm0Var.a("gads:inspector:shake_count", 3, vl.f)).intValue()) {
                defpackage.kf0 kf0Var = t11Var.d;
                d11 d11Var = new d11(t11Var, null);
                kf0Var.getClass();
                mk5.T(kf0Var, defpackage.zv0.a, new q33(d11Var, null), 2);
            }
        }
        return y44.a;
    }
}
