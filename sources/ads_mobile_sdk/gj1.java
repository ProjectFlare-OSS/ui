package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.wx4;
import defpackage.xw;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class gj1 extends dv3 implements defpackage.e91 {
    public int a;
    public final /* synthetic */ String b;
    public final /* synthetic */ lj1 c;
    public final /* synthetic */ bs0 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gj1(String str, lj1 lj1Var, bs0 bs0Var, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.b = str;
        this.c = lj1Var;
        this.d = bs0Var;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new gj1(this.b, this.c, this.d, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return ((gj1) create((defpackage.kf0) obj, (defpackage.ee0) obj2)).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i = this.a;
        if (i == 0) {
            wx4.L(obj);
            r33.a(this.b, null, 6);
            vh1 vh1Var = this.c.a;
            bs0 bs0Var = this.d;
            String str = this.b;
            this.a = 1;
            vh1Var.getClass();
            Object objA = vh1.a(bs0Var, str, "resize", this);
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
