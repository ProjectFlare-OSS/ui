package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.mk5;
import defpackage.wx4;
import defpackage.xw;
import defpackage.y44;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class im1 extends dv3 implements defpackage.e91 {
    public int a;
    public /* synthetic */ Object b;
    public final /* synthetic */ defpackage.pp1 c;
    public final /* synthetic */ int d;
    public final /* synthetic */ lm1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public im1(int i, lm1 lm1Var, defpackage.pp1 pp1Var, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.c = pp1Var;
        this.d = i;
        this.e = lm1Var;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        im1 im1Var = new im1(this.d, this.e, this.c, ee0Var);
        im1Var.b = obj;
        return im1Var;
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return ((im1) create((defpackage.tx2) obj, (defpackage.ee0) obj2)).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i = this.a;
        if (i == 0) {
            wx4.L(obj);
            defpackage.tx2 tx2Var = (defpackage.tx2) this.b;
            int size = this.c.a.size();
            ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < this.d; i2++) {
                lm1 lm1Var = this.e;
                arrayList.add(mk5.T(lm1Var.s, null, new hm1(lm1Var, i2, size, this.c, tx2Var, null), 3));
            }
            this.a = 1;
            Object objZ = defpackage.t83.z(arrayList, this);
            defpackage.lf0 lf0Var = defpackage.lf0.a;
            if (objZ == lf0Var) {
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
