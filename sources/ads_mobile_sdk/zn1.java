package ads_mobile_sdk;

import android.view.ViewGroup;
import defpackage.dv3;
import defpackage.wx4;
import defpackage.xw;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class zn1 extends dv3 implements defpackage.e91 {
    public int a;
    public final /* synthetic */ bo1 b;
    public final /* synthetic */ ViewGroup c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zn1(bo1 bo1Var, ViewGroup viewGroup, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.b = bo1Var;
        this.c = viewGroup;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new zn1(this.b, this.c, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return new zn1(this.b, this.c, (defpackage.ee0) obj2).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objA;
        String strE;
        int i = this.a;
        y44 y44Var = y44.a;
        if (i != 0) {
            if (i == 1) {
                wx4.L(obj);
                return y44Var;
            }
            xw.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        wx4.L(obj);
        bo1 bo1Var = this.b;
        boolean z = this.c != null;
        this.a = 1;
        cl1 cl1Var = bo1Var.c;
        bs0 bs0Var = cl1Var.j;
        defpackage.lf0 lf0Var = defpackage.lf0.a;
        if (bs0Var == null || cl1Var.a != 6 || (strE = bo1Var.g.e()) == null || (objA = bo1Var.f.a(strE, this, z)) != lf0Var) {
            objA = y44Var;
        }
        return objA == lf0Var ? lf0Var : y44Var;
    }
}
