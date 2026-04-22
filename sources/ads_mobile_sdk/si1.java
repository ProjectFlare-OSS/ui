package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.wx4;
import defpackage.xw;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class si1 extends dv3 implements defpackage.e91 {
    public int a;
    public final /* synthetic */ ti1 b;
    public final /* synthetic */ bs0 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public si1(ti1 ti1Var, bs0 bs0Var, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.b = ti1Var;
        this.c = bs0Var;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new si1(this.b, this.c, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return new si1(this.b, this.c, (defpackage.ee0) obj2).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i = this.a;
        y44 y44Var = y44.a;
        if (i == 0) {
            wx4.L(obj);
            ti1 ti1Var = this.b;
            vh1 vh1Var = ti1Var.c;
            bs0 bs0Var = this.c;
            String str = ti1Var.d;
            this.a = 1;
            vh1Var.getClass();
            defpackage.fq1 fq1Var = new defpackage.fq1();
            fq1Var.w("js", str);
            Object objA = bs0Var.a(fq1Var, "onReadyEventReceived", this);
            defpackage.lf0 lf0Var = defpackage.lf0.a;
            if (objA != lf0Var) {
                objA = y44Var;
            }
            if (objA == lf0Var) {
                return lf0Var;
            }
        } else {
            if (i != 1) {
                xw.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            wx4.L(obj);
        }
        return y44Var;
    }
}
