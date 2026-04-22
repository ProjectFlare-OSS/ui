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
public final class ua2 extends dv3 implements defpackage.f91 {
    public int a;
    public final /* synthetic */ ye0 b;
    public final /* synthetic */ xv4 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ua2(ye0 ye0Var, xv4 xv4Var, defpackage.ee0 ee0Var) {
        super(3, ee0Var);
        this.b = ye0Var;
        this.c = xv4Var;
    }

    @Override // defpackage.f91
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        return new ua2(this.b, this.c, (defpackage.ee0) obj3).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i = this.a;
        if (i == 0) {
            wx4.L(obj);
            ye0 ye0Var = this.b;
            ta2 ta2Var = new ta2(this.c, null);
            this.a = 1;
            Object objP0 = mk5.p0(ye0Var, ta2Var, this);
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
