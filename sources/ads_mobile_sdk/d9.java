package ads_mobile_sdk;

import defpackage.cc4;
import defpackage.dv3;
import defpackage.wx4;
import defpackage.xw;
import defpackage.y44;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class d9 extends dv3 implements defpackage.e91 {
    public int a;
    public final /* synthetic */ defpackage.xh2 b;
    public final /* synthetic */ n9 c;
    public final /* synthetic */ Set d;
    public defpackage.xh2 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d9(defpackage.ee0 ee0Var, defpackage.xh2 xh2Var, n9 n9Var, Set set) {
        super(2, ee0Var);
        this.b = xh2Var;
        this.c = n9Var;
        this.d = set;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new d9(ee0Var, this.b, this.c, this.d);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return ((d9) create((defpackage.kf0) obj, (defpackage.ee0) obj2)).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        defpackage.xh2 xh2Var;
        int i = this.a;
        if (i == 0) {
            wx4.L(obj);
            defpackage.xh2 xh2Var2 = this.b;
            n9 n9Var = this.c;
            Set set = this.d;
            this.e = xh2Var2;
            this.a = 1;
            n9Var.getClass();
            Object objB = n9.b(n9Var, set, this);
            defpackage.lf0 lf0Var = defpackage.lf0.a;
            if (objB == lf0Var) {
                return lf0Var;
            }
            obj = objB;
            xh2Var = xh2Var2;
        } else {
            if (i != 1) {
                xw.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            xh2Var = this.e;
            wx4.L(obj);
        }
        defpackage.q70 q70Var = ((cc4) xh2Var).a;
        y44 y44Var = y44.a;
        q70Var.N(y44Var);
        return y44Var;
    }
}
