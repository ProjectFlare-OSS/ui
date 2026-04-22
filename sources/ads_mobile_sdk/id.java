package ads_mobile_sdk;

import defpackage.as4;
import defpackage.dv3;
import defpackage.wx4;
import defpackage.xw;
import defpackage.y44;
import defpackage.yc2;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class id extends dv3 implements defpackage.e91 {
    public yc2 a;
    public ud b;
    public int c;
    public final /* synthetic */ ud d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public id(ud udVar, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.d = udVar;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new id(this.d, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return new id(this.d, (defpackage.ee0) obj2).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        ud udVar;
        yc2 yc2Var;
        int i = this.c;
        if (i == 0) {
            wx4.L(obj);
            udVar = this.d;
            yc2 yc2Var2 = udVar.u;
            this.a = yc2Var2;
            this.b = udVar;
            this.c = 1;
            Object objB = yc2Var2.b(this);
            defpackage.lf0 lf0Var = defpackage.lf0.a;
            if (objB == lf0Var) {
                return lf0Var;
            }
            yc2Var = yc2Var2;
        } else {
            if (i != 1) {
                xw.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            udVar = this.b;
            yc2Var = this.a;
            wx4.L(obj);
        }
        try {
            int i2 = defpackage.es0.d;
            udVar.f.getClass();
            udVar.v = as4.H(System.currentTimeMillis(), defpackage.gs0.MILLISECONDS);
            y44 y44Var = y44.a;
            yc2Var.c(null);
            ud udVar2 = this.d;
            if (udVar2.q != cd.NO_ANR) {
                udVar2.w.l(y44Var);
            }
            return y44Var;
        } catch (Throwable th) {
            yc2Var.c(null);
            throw th;
        }
    }
}
