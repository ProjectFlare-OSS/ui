package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.mk5;
import defpackage.sj4;
import defpackage.wx4;
import defpackage.xw;
import defpackage.y44;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class md0 extends dv3 implements defpackage.e91 {
    public int a;
    public final /* synthetic */ pd0 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public md0(pd0 pd0Var, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.b = pd0Var;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new md0(this.b, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return new md0(this.b, (defpackage.ee0) obj2).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        List<defpackage.gm2> listE0;
        defpackage.lf0 lf0Var = defpackage.lf0.a;
        int i = this.a;
        if (i == 0) {
            wx4.L(obj);
            pd0 pd0Var = this.b;
            this.a = 1;
            synchronized (pd0Var) {
                listE0 = defpackage.l50.e0(pd0Var.p);
                pd0Var.p.clear();
                pd0Var.q.set(false);
            }
            for (defpackage.gm2 gm2Var : listE0) {
                String str = (String) gm2Var.a;
                String str2 = (String) gm2Var.b;
                sj4 sj4Var = dr0.f;
                mk5.T(wx4.e(defpackage.cg2.b.plus(getContext()).minusKey(l33.b).minusKey(defpackage.tx.q).minusKey(defpackage.tx.y)), null, new bd0(null, pd0Var, str, str2), 3);
            }
            if (y44.a == lf0Var) {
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
