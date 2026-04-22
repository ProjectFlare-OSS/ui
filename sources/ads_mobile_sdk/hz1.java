package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.wx4;
import defpackage.xw;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class hz1 extends dv3 implements defpackage.f91 {
    public int a;
    public /* synthetic */ bs0 b;

    public hz1(defpackage.ee0 ee0Var) {
        super(3, ee0Var);
    }

    @Override // defpackage.f91
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        hz1 hz1Var = new hz1((defpackage.ee0) obj3);
        hz1Var.b = (bs0) obj;
        return hz1Var.invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i = this.a;
        if (i == 0) {
            wx4.L(obj);
            bs0 bs0Var = this.b;
            defpackage.fq1 fq1Var = new defpackage.fq1();
            this.a = 1;
            Object objA = bs0Var.a(fq1Var, "onSdkAdUserInteractionClick", this);
            defpackage.lf0 lf0Var = defpackage.lf0.a;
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
        return y44.a;
    }
}
