package ads_mobile_sdk;

import defpackage.bq4;
import defpackage.dv3;
import defpackage.rl4;
import defpackage.wx4;
import defpackage.xw;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class nk extends dv3 implements defpackage.e91 {
    public int a;
    public final /* synthetic */ ok b;
    public final /* synthetic */ ss0 c;
    public final /* synthetic */ bq4 d;
    public final /* synthetic */ bs0 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nk(ok okVar, ss0 ss0Var, bq4 bq4Var, bs0 bs0Var, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.b = okVar;
        this.c = ss0Var;
        this.d = bq4Var;
        this.e = bs0Var;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new nk(this.b, this.c, this.d, this.e, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return ((nk) create((defpackage.kf0) obj, (defpackage.ee0) obj2)).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i = this.a;
        if (i == 0) {
            wx4.L(obj);
            ok okVar = this.b;
            ss0 ss0Var = this.c;
            h1 h1Var = okVar.f;
            hc0 hc0VarB = this.d.b();
            this.a = 1;
            Object objA = rl4.a(okVar, ss0Var, h1Var, hc0VarB, this);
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
        this.e.onPause();
        return y44.a;
    }
}
