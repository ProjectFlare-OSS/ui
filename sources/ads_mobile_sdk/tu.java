package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.ev4;
import defpackage.q81;
import defpackage.wx4;
import defpackage.xw;
import defpackage.y44;
import defpackage.yc2;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class tu extends dv3 implements q81 {
    public ev4 a;
    public yc2 b;
    public fw c;
    public int d;
    public final /* synthetic */ fw e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tu(fw fwVar, defpackage.ee0 ee0Var) {
        super(1, ee0Var);
        this.e = fwVar;
    }

    @Override // defpackage.q81
    public final Object invoke(Object obj) {
        return new tu(this.e, (defpackage.ee0) obj).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        fw fwVar;
        ev4 ev4Var;
        yc2 yc2Var;
        int i = this.d;
        defpackage.lf0 lf0Var = defpackage.lf0.a;
        if (i == 0) {
            wx4.L(obj);
            yf yfVar = this.e.k;
            this.d = 1;
            yfVar.getClass();
            obj = yf.a(yfVar, this);
            if (obj != lf0Var) {
            }
            return lf0Var;
        }
        if (i != 1) {
            if (i != 2) {
                xw.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fwVar = this.c;
            yc2Var = this.b;
            ev4Var = this.a;
            wx4.L(obj);
            try {
                fwVar.J = (ho) ((op0) ev4Var).b;
                return ev4Var;
            } finally {
                yc2Var.c(null);
            }
        }
        wx4.L(obj);
        ev4 ev4Var2 = (ev4) obj;
        if (!(ev4Var2 instanceof op0)) {
            return ev4Var2;
        }
        fwVar = this.e;
        yc2 yc2Var2 = fwVar.I;
        this.a = ev4Var2;
        this.b = yc2Var2;
        this.c = fwVar;
        this.d = 2;
        if (yc2Var2.b(this) != lf0Var) {
            ev4Var = ev4Var2;
            yc2Var = yc2Var2;
            fwVar.J = (ho) ((op0) ev4Var).b;
            return ev4Var;
        }
        return lf0Var;
    }
}
