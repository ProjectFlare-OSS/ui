package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.wx4;
import defpackage.xw;
import defpackage.y44;
import defpackage.yx4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class fk0 extends dv3 implements defpackage.e91 {
    public int a;
    public final /* synthetic */ rk0 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fk0(rk0 rk0Var, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.b = rk0Var;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new fk0(this.b, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return new fk0(this.b, (defpackage.ee0) obj2).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i = this.a;
        if (i == 0) {
            wx4.L(obj);
            yx4 yx4Var = (yx4) this.b.c.get();
            if (yx4Var != null) {
                rk0 rk0Var = this.b;
                this.a = 1;
                Object objB = rk0.b(rk0Var, yx4Var, this);
                defpackage.lf0 lf0Var = defpackage.lf0.a;
                if (objB == lf0Var) {
                    return lf0Var;
                }
            }
        } else {
            if (i != 1) {
                xw.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            wx4.L(obj);
        }
        return y44.a;
    }
}
