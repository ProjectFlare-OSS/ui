package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.wx4;
import defpackage.xw;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class xy1 extends dv3 implements defpackage.e91 {
    public int a;
    public final /* synthetic */ defpackage.ym0 b;
    public final /* synthetic */ mz1 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xy1(defpackage.ym0 ym0Var, mz1 mz1Var, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.b = ym0Var;
        this.c = mz1Var;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new xy1(this.b, this.c, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return new xy1(this.b, this.c, (defpackage.ee0) obj2).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        defpackage.lf0 lf0Var = defpackage.lf0.a;
        int i = this.a;
        if (i == 0) {
            wx4.L(obj);
            defpackage.ym0 ym0Var = this.b;
            this.a = 1;
            obj = ym0Var.d(this);
            if (obj == lf0Var) {
                return lf0Var;
            }
        } else {
            if (i != 1) {
                xw.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            wx4.L(obj);
        }
        bs0 bs0Var = (bs0) obj;
        ks0 ks0VarB = bs0Var != null ? bs0Var.b() : null;
        if (ks0VarB != null) {
            ks0VarB.r = this.c.h;
        }
        return y44.a;
    }
}
