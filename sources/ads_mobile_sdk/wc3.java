package ads_mobile_sdk;

import android.os.Bundle;
import defpackage.dv3;
import defpackage.wx4;
import defpackage.xw;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class wc3 extends dv3 implements defpackage.e91 {
    public int a;
    public final /* synthetic */ xc3 b;
    public final /* synthetic */ mi0 c;
    public final /* synthetic */ String d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wc3(xc3 xc3Var, mi0 mi0Var, String str, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.b = xc3Var;
        this.c = mi0Var;
        this.d = str;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new wc3(this.b, this.c, this.d, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return ((wc3) create((defpackage.kf0) obj, (defpackage.ee0) obj2)).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i = this.a;
        if (i == 0) {
            wx4.L(obj);
            xc3 xc3Var = this.b;
            pi0 pi0Var = xc3Var.a;
            mi0 mi0Var = this.c;
            Bundle bundle = xc3Var.e.q;
            String str = this.d;
            this.a = 1;
            pi0Var.getClass();
            y44 y44VarA = pi0.a(pi0Var, mi0Var, bundle, str);
            defpackage.lf0 lf0Var = defpackage.lf0.a;
            if (y44VarA == lf0Var) {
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
