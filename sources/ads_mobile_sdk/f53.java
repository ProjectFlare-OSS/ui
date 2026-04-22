package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.wx4;
import defpackage.xw;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class f53 extends dv3 implements defpackage.e91 {
    public int a;
    public final /* synthetic */ h53 b;
    public final /* synthetic */ ss0 c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;
    public final /* synthetic */ String f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f53(h53 h53Var, ss0 ss0Var, String str, String str2, String str3, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.b = h53Var;
        this.c = ss0Var;
        this.d = str;
        this.e = str2;
        this.f = str3;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new f53(this.b, this.c, this.d, this.e, this.f, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return ((f53) create((defpackage.kf0) obj, (defpackage.ee0) obj2)).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i = this.a;
        if (i == 0) {
            wx4.L(obj);
            h53 h53Var = this.b;
            bs0 bs0Var = this.c.a;
            String str = this.d;
            String str2 = this.e;
            String str3 = this.f;
            this.a = 1;
            int i2 = h53.W;
            Object objA = h53Var.a(bs0Var, str, str2, str3, this);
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
