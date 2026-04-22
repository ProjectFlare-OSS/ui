package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.m81;
import defpackage.wx4;
import defpackage.xw;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class d03 extends dv3 implements defpackage.e91 {
    public int a;
    public final /* synthetic */ f03 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d03(f03 f03Var, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.b = f03Var;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new d03(this.b, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return new d03(this.b, (defpackage.ee0) obj2).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i = this.a;
        if (i == 0) {
            wx4.L(obj);
            e2 e2Var = this.b.b;
            m81 m81Var = new m81(4, "Mediation adapter failed to show Ad.");
            this.a = 1;
            Object objA = e2Var.a(m81Var, this);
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
