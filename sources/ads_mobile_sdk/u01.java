package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.wx4;
import defpackage.xw;
import defpackage.y44;
import defpackage.yc2;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class u01 extends dv3 implements defpackage.e91 {
    public yc2 a;
    public t11 b;
    public int c;
    public final /* synthetic */ t11 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u01(t11 t11Var, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.d = t11Var;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new u01(this.d, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return new u01(this.d, (defpackage.ee0) obj2).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        t11 t11Var;
        yc2 yc2Var;
        yc2 yc2Var2;
        int i = this.c;
        defpackage.lf0 lf0Var = defpackage.lf0.a;
        try {
            if (i == 0) {
                wx4.L(obj);
                t11Var = this.d;
                yc2 yc2Var3 = t11Var.w;
                this.a = yc2Var3;
                this.b = t11Var;
                this.c = 1;
                if (yc2Var3.b(this) != lf0Var) {
                    yc2Var = yc2Var3;
                }
                return lf0Var;
            }
            if (i != 1) {
                if (i != 2) {
                    xw.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yc2Var2 = this.a;
                try {
                    wx4.L(obj);
                    y44 y44Var = y44.a;
                    yc2Var2.c(null);
                    return y44Var;
                } catch (Throwable th) {
                    th = th;
                    yc2Var = yc2Var2;
                    yc2Var.c(null);
                    throw th;
                }
            }
            t11Var = this.b;
            yc2 yc2Var4 = this.a;
            wx4.L(obj);
            yc2Var = yc2Var4;
            Long l = new Long(Long.MAX_VALUE);
            this.a = yc2Var;
            this.b = null;
            this.c = 2;
            if (t11.a(t11Var, null, null, null, "{}", l, null, null, null, this, 231) != lf0Var) {
                yc2Var2 = yc2Var;
                y44 y44Var2 = y44.a;
                yc2Var2.c(null);
                return y44Var2;
            }
            return lf0Var;
        } catch (Throwable th2) {
            th = th2;
            yc2Var.c(null);
            throw th;
        }
    }
}
