package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.mk5;
import defpackage.wx4;
import defpackage.xw;
import defpackage.y25;
import defpackage.y44;
import defpackage.ye0;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class vb3 extends dv3 implements defpackage.e91 {
    public int a;
    public final /* synthetic */ ac3 b;
    public final /* synthetic */ defpackage.xx2 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vb3(defpackage.xx2 xx2Var, ac3 ac3Var, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.b = ac3Var;
        this.c = xx2Var;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new vb3(this.c, this.b, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        ac3 ac3Var = this.b;
        return new vb3(this.c, ac3Var, (defpackage.ee0) obj2).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i = this.a;
        y44 y44Var = y44.a;
        if (i == 0) {
            wx4.L(obj);
            this.b.i.getClass();
            if (!y25.u("PRECONNECT")) {
                r33.a("Preconnect is not supported", null, 6);
                return y44Var;
            }
            ac3 ac3Var = this.b;
            ye0 ye0Var = ac3Var.d;
            ub3 ub3Var = new ub3(this.c, ac3Var, null);
            this.a = 1;
            Object objP0 = mk5.p0(ye0Var, ub3Var, this);
            defpackage.lf0 lf0Var = defpackage.lf0.a;
            if (objP0 == lf0Var) {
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
