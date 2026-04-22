package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.wx4;
import defpackage.xw;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class q33 extends dv3 implements defpackage.e91 {
    public int a;
    public /* synthetic */ Object b;
    public final /* synthetic */ defpackage.e91 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q33(defpackage.e91 e91Var, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.c = e91Var;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        q33 q33Var = new q33(this.c, ee0Var);
        q33Var.b = obj;
        return q33Var;
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        q33 q33Var = new q33(this.c, (defpackage.ee0) obj2);
        q33Var.b = (defpackage.kf0) obj;
        return q33Var.invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i = this.a;
        if (i == 0) {
            wx4.L(obj);
            defpackage.kf0 kf0Var = (defpackage.kf0) this.b;
            c33.a(c33.b(), null);
            defpackage.e91 e91Var = this.c;
            this.a = 1;
            Object objInvoke = e91Var.invoke(kf0Var, this);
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
