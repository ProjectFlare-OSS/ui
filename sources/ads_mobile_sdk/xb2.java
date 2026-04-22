package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.ev4;
import defpackage.ts4;
import defpackage.wx4;
import defpackage.xv4;
import defpackage.xw;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class xb2 extends dv3 implements defpackage.e91 {
    public int a;
    public final /* synthetic */ xv4 b;
    public final /* synthetic */ ev4 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xb2(defpackage.ee0 ee0Var, xv4 xv4Var, ev4 ev4Var) {
        super(2, ee0Var);
        this.b = xv4Var;
        this.c = ev4Var;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new xb2(ee0Var, this.b, this.c);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return new xb2((defpackage.ee0) obj2, this.b, this.c).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i = this.a;
        if (i == 0) {
            wx4.L(obj);
            xv4 xv4Var = this.b;
            if (xv4Var != null) {
                ts4 ts4Var = (ts4) ((op0) this.c).b;
                this.a = 1;
                Object objA = xv4Var.a(ts4Var, this);
                defpackage.lf0 lf0Var = defpackage.lf0.a;
                if (objA == lf0Var) {
                    return lf0Var;
                }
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
