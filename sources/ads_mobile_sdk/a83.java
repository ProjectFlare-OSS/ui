package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.kk0;
import defpackage.wx4;
import defpackage.xw;
import defpackage.y44;
import defpackage.yc2;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class a83 extends dv3 implements defpackage.e91 {
    public yc2 a;
    public d83 b;
    public String c;
    public int d;
    public final /* synthetic */ d83 e;
    public final /* synthetic */ String f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a83(d83 d83Var, String str, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.e = d83Var;
        this.f = str;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new a83(this.e, this.f, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return new a83(this.e, this.f, (defpackage.ee0) obj2).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        d83 d83Var;
        yc2 yc2Var;
        String str;
        int i = this.d;
        y44 y44Var = y44.a;
        defpackage.lf0 lf0Var = defpackage.lf0.a;
        if (i == 0) {
            wx4.L(obj);
            ll0 ll0Var = this.e.c;
            String str2 = this.f;
            str2.getClass();
            this.d = 1;
            Object objA = ((kk0) ll0Var.a.get()).a(new gl0(str2, null), this);
            if (objA != lf0Var) {
                objA = y44Var;
            }
            if (objA != lf0Var) {
            }
            return lf0Var;
        }
        if (i != 1) {
            if (i != 2) {
                xw.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str = this.c;
            d83Var = this.b;
            yc2Var = this.a;
            wx4.L(obj);
            try {
                str.getClass();
                int i2 = d83.k;
                d83Var.a(str);
                return y44Var;
            } finally {
                yc2Var.c(null);
            }
        }
        wx4.L(obj);
        d83 d83Var2 = this.e;
        yc2 yc2Var2 = d83Var2.h;
        String str3 = this.f;
        this.a = yc2Var2;
        this.b = d83Var2;
        this.c = str3;
        this.d = 2;
        if (yc2Var2.b(this) != lf0Var) {
            d83Var = d83Var2;
            yc2Var = yc2Var2;
            str = str3;
            str.getClass();
            int i22 = d83.k;
            d83Var.a(str);
            return y44Var;
        }
        return lf0Var;
    }
}
