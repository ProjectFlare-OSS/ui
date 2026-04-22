package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.wx4;
import defpackage.xq4;
import defpackage.xw;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class sx1 extends dv3 implements defpackage.e91 {
    public Object a;
    public int b;
    public final /* synthetic */ ss0 c;
    public final /* synthetic */ dy1 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sx1(dy1 dy1Var, ss0 ss0Var, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.c = ss0Var;
        this.d = dy1Var;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new sx1(this.d, this.c, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        ss0 ss0Var = this.c;
        return new sx1(this.d, ss0Var, (defpackage.ee0) obj2).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        sx1 sx1Var;
        bs0 bs0Var;
        xq4 xq4Var;
        int i = this.b;
        y44 y44Var = y44.a;
        defpackage.lf0 lf0Var = defpackage.lf0.a;
        if (i == 0) {
            wx4.L(obj);
            bs0 bs0Var2 = this.c.a;
            dy1 dy1Var = this.d;
            h1 h1Var = dy1Var.d;
            tz1 tz1Var = h1Var.R;
            sz1 sz1Var = tz1Var.a;
            l12 l12Var = tz1Var.b;
            sz1 sz1Var2 = sz1.VIDEO;
            fx0 fx0Var = sz1Var == sz1Var2 ? fx0.b : h1Var.F == d1.ONE_PIXEL ? fx0.e : fx0.d;
            cx cxVar = sz1Var == sz1Var2 ? cx.e : cx.c;
            ex1 ex1Var = dy1Var.e;
            l12 l12Var2 = l12.c;
            String str = h1Var.x;
            this.a = bs0Var2;
            this.b = 1;
            ex1Var.getClass();
            sx1Var = this;
            obj = ex1.a(ex1Var, bs0Var2, l12Var2, fx0Var, cxVar, l12Var, str, sx1Var);
            if (obj != lf0Var) {
                bs0Var = bs0Var2;
            }
            return lf0Var;
        }
        if (i != 1) {
            if (i != 2) {
                xw.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            xq4Var = (xq4) this.a;
            wx4.L(obj);
            sx1Var = this;
            sx1Var.d.i = xq4Var;
            return y44Var;
        }
        bs0Var = (bs0) this.a;
        wx4.L(obj);
        sx1Var = this;
        xq4 xq4Var2 = (xq4) obj;
        if (xq4Var2 == null) {
            return y44Var;
        }
        sx1Var.d.e.a(xq4Var2, sx1Var.c);
        ex1 ex1Var2 = sx1Var.d.e;
        ex1Var2.getClass();
        defpackage.fq1 fq1Var = new defpackage.fq1();
        sx1Var.a = xq4Var2;
        sx1Var.b = 2;
        if (bs0Var.a(fq1Var, "onSdkLoaded", sx1Var) != lf0Var) {
            xq4Var = xq4Var2;
            sx1Var.d.i = xq4Var;
            return y44Var;
        }
        return lf0Var;
    }
}
