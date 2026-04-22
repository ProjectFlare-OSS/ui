package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.mk5;
import defpackage.wx4;
import defpackage.xv4;
import defpackage.xw;
import defpackage.y44;
import defpackage.ye0;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class xa2 extends dv3 implements defpackage.f91 {
    public int a;
    public /* synthetic */ Throwable b;
    public final /* synthetic */ db2 c;
    public final /* synthetic */ ye0 d;
    public final /* synthetic */ xv4 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xa2(db2 db2Var, ye0 ye0Var, xv4 xv4Var, defpackage.ee0 ee0Var) {
        super(3, ee0Var);
        this.c = db2Var;
        this.d = ye0Var;
        this.e = xv4Var;
    }

    @Override // defpackage.f91
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        xa2 xa2Var = new xa2(this.c, this.d, this.e, (defpackage.ee0) obj3);
        xa2Var.b = (Throwable) obj2;
        return xa2Var.invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i = this.a;
        if (i == 0) {
            wx4.L(obj);
            Throwable th = this.b;
            db2 db2Var = this.c;
            jp0 jp0Var = new jp0(th, null, null, 6);
            db2Var.getClass();
            defpackage.zy1 zy1Var = new defpackage.zy1(jp0Var.a().a(), defpackage.nl1.e(jp0Var), null);
            ye0 ye0Var = this.d;
            wa2 wa2Var = new wa2(zy1Var, this.e, null);
            this.a = 1;
            Object objP0 = mk5.p0(ye0Var, wa2Var, this);
            defpackage.lf0 lf0Var = defpackage.lf0.a;
            if (objP0 == lf0Var) {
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
