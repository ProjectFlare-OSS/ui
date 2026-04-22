package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.e6;
import defpackage.wx4;
import defpackage.xw;
import defpackage.y44;
import defpackage.zj4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class d11 extends dv3 implements defpackage.e91 {
    public int a;
    public final /* synthetic */ t11 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d11(t11 t11Var, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.b = t11Var;
    }

    public static final void a(e6 e6Var) {
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new d11(this.b, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return new d11(this.b, (defpackage.ee0) obj2).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i = this.a;
        if (i == 0) {
            wx4.L(obj);
            t11 t11Var = this.b;
            p01 p01Var = p01.GESTURE;
            zj4 zj4Var = new zj4(1);
            this.a = 1;
            t11Var.getClass();
            Object objA = t11.a(t11Var, p01Var, zj4Var, this);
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
