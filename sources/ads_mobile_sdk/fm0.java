package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.mk5;
import defpackage.ul4;
import defpackage.wx4;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class fm0 extends dv3 implements defpackage.e91 {
    public final /* synthetic */ gm0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fm0(gm0 gm0Var, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.a = gm0Var;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new fm0(this.a, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return new fm0(this.a, (defpackage.ee0) obj2).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        wx4.L(obj);
        gm0 gm0Var = this.a;
        ul4 ul4Var = gm0Var.m;
        if (ul4Var != null) {
            int i = gm0Var.j;
            t11 t11Var = (t11) ul4Var;
            cm0 cm0Var = t11Var.i;
            cm0Var.getClass();
            if (i == ((Number) cm0Var.a("gads:inspector:flick_count", 2, vl.f)).intValue()) {
                defpackage.kf0 kf0Var = t11Var.d;
                c11 c11Var = new c11(t11Var, null);
                kf0Var.getClass();
                mk5.T(kf0Var, defpackage.zv0.a, new q33(c11Var, null), 2);
            }
        }
        return y44.a;
    }
}
