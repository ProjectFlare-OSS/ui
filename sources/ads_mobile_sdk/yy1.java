package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.v33;
import defpackage.wx4;
import defpackage.xq4;
import defpackage.xw;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class yy1 extends dv3 implements defpackage.e91 {
    public xq4 a;
    public int b;
    public final /* synthetic */ mz1 c;
    public final /* synthetic */ bs0 d;
    public final /* synthetic */ String e;
    public final /* synthetic */ v33 f;
    public final /* synthetic */ fx0 g;
    public final /* synthetic */ v33 h;
    public final /* synthetic */ boolean i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yy1(mz1 mz1Var, bs0 bs0Var, String str, v33 v33Var, fx0 fx0Var, v33 v33Var2, boolean z, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.c = mz1Var;
        this.d = bs0Var;
        this.e = str;
        this.f = v33Var;
        this.g = fx0Var;
        this.h = v33Var2;
        this.i = z;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new yy1(this.c, this.d, this.e, this.f, this.g, this.h, this.i, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return ((yy1) create((defpackage.kf0) obj, (defpackage.ee0) obj2)).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        yy1 yy1Var;
        int i = this.b;
        defpackage.lf0 lf0Var = defpackage.lf0.a;
        if (i == 0) {
            wx4.L(obj);
            mz1 mz1Var = this.c;
            ex1 ex1Var = mz1Var.f;
            bs0 bs0Var = this.d;
            String str = this.e;
            String str2 = mz1Var.e.x;
            Object obj2 = this.f.a;
            if (obj2 == null) {
                defpackage.um1.w("creativeType");
                throw null;
            }
            cx cxVar = (cx) obj2;
            fx0 fx0Var = this.g;
            l12 l12Var = l12.c;
            Object obj3 = this.h.a;
            if (obj3 == null) {
                defpackage.um1.w("videoEventsOwner");
                throw null;
            }
            this.b = 1;
            ex1Var.getClass();
            yy1Var = this;
            obj = ex1.a(ex1Var, bs0Var, str, str2, cxVar, fx0Var, l12Var, (l12) obj3, yy1Var);
            if (obj != lf0Var) {
            }
            return lf0Var;
        }
        if (i != 1) {
            if (i != 2) {
                xw.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            xq4 xq4Var = this.a;
            wx4.L(obj);
            return xq4Var;
        }
        wx4.L(obj);
        yy1Var = this;
        xq4 xq4Var2 = (xq4) obj;
        if (xq4Var2 == null) {
            return null;
        }
        mz1 mz1Var2 = yy1Var.c;
        bs0 bs0Var2 = yy1Var.d;
        boolean z = yy1Var.i;
        if (mz1Var2.m) {
            mz1Var2.f.a(xq4Var2, bs0Var2);
        }
        if (z) {
            ex1 ex1Var2 = mz1Var2.f;
            ex1Var2.getClass();
            defpackage.fq1 fq1Var = new defpackage.fq1();
            yy1Var.a = xq4Var2;
            yy1Var.b = 2;
            if (bs0Var2.a(fq1Var, "onSdkLoaded", yy1Var) == lf0Var) {
                return lf0Var;
            }
        }
        return xq4Var2;
    }
}
