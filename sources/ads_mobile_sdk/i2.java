package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.q81;
import defpackage.wx4;
import defpackage.xw;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class i2 extends dv3 implements q81 {
    public int a;
    public final /* synthetic */ j2 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i2(j2 j2Var, defpackage.ee0 ee0Var) {
        super(1, ee0Var);
        this.b = j2Var;
    }

    @Override // defpackage.q81
    public final Object invoke(Object obj) {
        return new i2(this.b, (defpackage.ee0) obj).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i = this.a;
        if (i != 0) {
            if (i == 1) {
                wx4.L(obj);
                return obj;
            }
            xw.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        wx4.L(obj);
        fw fwVar = this.b.l;
        this.a = 1;
        Object objK = fwVar.k(this);
        defpackage.lf0 lf0Var = defpackage.lf0.a;
        return objK == lf0Var ? lf0Var : objK;
    }
}
