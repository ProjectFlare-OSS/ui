package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.ev4;
import defpackage.ln4;
import defpackage.wx4;
import defpackage.xw;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class f51 extends dv3 implements defpackage.e91 {
    public j22 a;
    public int b;
    public final /* synthetic */ g51 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f51(g51 g51Var, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.c = g51Var;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new f51(this.c, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return new f51(this.c, (defpackage.ee0) obj2).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        j22 j22Var;
        int i = this.b;
        defpackage.lf0 lf0Var = defpackage.lf0.a;
        if (i == 0) {
            wx4.L(obj);
            g51 g51Var = this.c;
            j22Var = g51Var.e;
            ln4 ln4Var = g51Var.d;
            this.a = j22Var;
            this.b = 1;
            obj = ln4Var.a(this);
            if (obj != lf0Var) {
            }
        }
        if (i != 1) {
            if (i == 2) {
                wx4.L(obj);
                return obj;
            }
            xw.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        j22Var = this.a;
        wx4.L(obj);
        ev4 ev4Var = (ev4) obj;
        if (ev4Var instanceof ip0) {
            return (ip0) ev4Var;
        }
        ev4Var.getClass();
        co2 co2Var = (co2) ((op0) ev4Var).b;
        this.a = null;
        this.b = 2;
        Object objA = j22Var.a(co2Var, this);
        return objA == lf0Var ? lf0Var : objA;
    }
}
