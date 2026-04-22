package ads_mobile_sdk;

import defpackage.as4;
import defpackage.dv3;
import defpackage.wx4;
import defpackage.xw;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class jn0 extends dv3 implements defpackage.e91 {
    public int a;
    public final /* synthetic */ vn0 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jn0(vn0 vn0Var, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.b = vn0Var;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new jn0(this.b, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return new jn0(this.b, (defpackage.ee0) obj2).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i = this.a;
        y44 y44Var = y44.a;
        defpackage.lf0 lf0Var = defpackage.lf0.a;
        if (i == 0) {
            wx4.L(obj);
            cm0 cm0Var = this.b.e;
            cm0Var.getClass();
            int i2 = defpackage.es0.d;
            long j = ((defpackage.es0) cm0Var.a("gads:timeout_for_show_call_succeed:ms", new defpackage.es0(as4.G(3000, defpackage.gs0.MILLISECONDS)), vl.j)).a;
            this.a = 1;
            if (defpackage.rx.t(j, this) != lf0Var) {
            }
        }
        if (i != 1) {
            if (i == 2) {
                wx4.L(obj);
                vn0 vn0Var = this.b;
                this.a = 3;
                return vn0Var.b(this) != lf0Var ? lf0Var : y44Var;
            }
            if (i == 3) {
                wx4.L(obj);
                return y44Var;
            }
            xw.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        wx4.L(obj);
        if (!this.b.n.get()) {
            fp0.c("Full screen Activity took too long to start.", null);
            vn0 vn0Var2 = this.b;
            this.a = 2;
            if (vn0Var2.c(this) != lf0Var) {
                vn0 vn0Var3 = this.b;
                this.a = 3;
                if (vn0Var3.b(this) != lf0Var) {
                }
            }
        }
    }
}
