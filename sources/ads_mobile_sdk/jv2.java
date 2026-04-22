package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.gi4;
import defpackage.pl3;
import defpackage.wx4;
import defpackage.xw;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class jv2 extends dv3 implements defpackage.e91 {
    public int a;
    public final /* synthetic */ gi4 b;
    public final /* synthetic */ bt2 c;
    public final /* synthetic */ pl3 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jv2(gi4 gi4Var, bt2 bt2Var, pl3 pl3Var, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.b = gi4Var;
        this.c = bt2Var;
        this.d = pl3Var;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new jv2(this.b, this.c, this.d, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return ((jv2) create((defpackage.kf0) obj, (defpackage.ee0) obj2)).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i = this.a;
        if (i == 0) {
            wx4.L(obj);
            gi4 gi4Var = this.b;
            bt2 bt2Var = this.c;
            pl3 pl3Var = this.d;
            this.a = 1;
            Object objB = gi4Var.b(bt2Var, pl3Var, this);
            defpackage.lf0 lf0Var = defpackage.lf0.a;
            if (objB == lf0Var) {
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
