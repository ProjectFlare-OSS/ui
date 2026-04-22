package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.mk5;
import defpackage.wx4;
import defpackage.xw;
import defpackage.y25;
import defpackage.y44;
import defpackage.ye0;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ob3 extends dv3 implements defpackage.e91 {
    public ac3 a;
    public int b;
    public final /* synthetic */ ac3 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ob3(ac3 ac3Var, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.c = ac3Var;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new ob3(this.c, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return new ob3(this.c, (defpackage.ee0) obj2).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        ac3 ac3Var;
        int i = this.b;
        y44 y44Var = y44.a;
        if (i == 0) {
            wx4.L(obj);
            this.c.i.getClass();
            if (!y25.u("MULTI_PROFILE")) {
                r33.a("MultiProfile is not supported", null, 6);
                return y44Var;
            }
            ac3 ac3Var2 = this.c;
            ye0 ye0Var = ac3Var2.d;
            nb3 nb3Var = new nb3(ac3Var2, null);
            this.a = ac3Var2;
            this.b = 1;
            Object objP0 = mk5.p0(ye0Var, nb3Var, this);
            defpackage.lf0 lf0Var = defpackage.lf0.a;
            if (objP0 == lf0Var) {
                return lf0Var;
            }
            obj = objP0;
            ac3Var = ac3Var2;
        } else {
            if (i != 1) {
                xw.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ac3Var = this.a;
            wx4.L(obj);
        }
        ac3Var.l = (defpackage.xx2) obj;
        return y44Var;
    }
}
