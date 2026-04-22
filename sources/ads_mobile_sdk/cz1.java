package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.q81;
import defpackage.wx4;
import defpackage.xq4;
import defpackage.xw;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class cz1 extends dv3 implements q81 {
    public int a;
    public final /* synthetic */ defpackage.f91 b;
    public final /* synthetic */ bs0 c;
    public final /* synthetic */ xq4 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cz1(defpackage.f91 f91Var, bs0 bs0Var, xq4 xq4Var, defpackage.ee0 ee0Var) {
        super(1, ee0Var);
        this.b = f91Var;
        this.c = bs0Var;
        this.d = xq4Var;
    }

    public final defpackage.ee0 create(defpackage.ee0 ee0Var) {
        return new cz1(this.b, this.c, this.d, ee0Var);
    }

    @Override // defpackage.q81
    public final Object invoke(Object obj) {
        return ((cz1) create((defpackage.ee0) obj)).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i = this.a;
        if (i == 0) {
            wx4.L(obj);
            defpackage.f91 f91Var = this.b;
            bs0 bs0Var = this.c;
            xq4 xq4Var = this.d;
            this.a = 1;
            Object objInvoke = f91Var.invoke(bs0Var, xq4Var, this);
            defpackage.lf0 lf0Var = defpackage.lf0.a;
            if (objInvoke == lf0Var) {
                return lf0Var;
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
