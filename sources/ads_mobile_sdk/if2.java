package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.q81;
import defpackage.wx4;
import defpackage.xw;
import defpackage.y44;
import defpackage.yc2;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class if2 extends dv3 implements q81 {
    public yc2 a;
    public xf2 b;
    public int c;
    public final /* synthetic */ xf2 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public if2(xf2 xf2Var, defpackage.ee0 ee0Var) {
        super(1, ee0Var);
        this.d = xf2Var;
    }

    @Override // defpackage.q81
    public final Object invoke(Object obj) {
        return new if2(this.d, (defpackage.ee0) obj).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        xf2 xf2Var;
        yc2 yc2Var;
        int i = this.c;
        if (i == 0) {
            wx4.L(obj);
            xf2Var = this.d;
            yc2 yc2Var2 = xf2Var.f;
            this.a = yc2Var2;
            this.b = xf2Var;
            this.c = 1;
            Object objB = yc2Var2.b(this);
            defpackage.lf0 lf0Var = defpackage.lf0.a;
            if (objB == lf0Var) {
                return lf0Var;
            }
            yc2Var = yc2Var2;
        } else {
            if (i != 1) {
                xw.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            xf2Var = this.b;
            yc2Var = this.a;
            wx4.L(obj);
        }
        try {
            return new defpackage.es0(xf2Var.n);
        } finally {
            yc2Var.c(null);
        }
    }
}
