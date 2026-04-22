package ads_mobile_sdk;

import android.graphics.Rect;
import defpackage.dv3;
import defpackage.wx4;
import defpackage.xw;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ck1 extends dv3 implements defpackage.e91 {
    public int a;
    public final /* synthetic */ dk1 b;
    public final /* synthetic */ bs0 c;
    public final /* synthetic */ Rect d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ck1(dk1 dk1Var, bs0 bs0Var, Rect rect, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.b = dk1Var;
        this.c = bs0Var;
        this.d = rect;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new ck1(this.b, this.c, this.d, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return ((ck1) create((defpackage.kf0) obj, (defpackage.ee0) obj2)).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i = this.a;
        y44 y44Var = y44.a;
        if (i == 0) {
            wx4.L(obj);
            vh1 vh1Var = this.b.a;
            bs0 bs0Var = this.c;
            Rect rect = this.d;
            int i2 = rect.left;
            int i3 = rect.top;
            int iWidth = rect.width();
            int iHeight = this.d.height();
            this.a = 1;
            vh1Var.getClass();
            defpackage.fq1 fq1Var = new defpackage.fq1();
            fq1Var.u(new Integer(i2), "x");
            fq1Var.u(new Integer(i3), "y");
            fq1Var.u(new Integer(iWidth), "width");
            fq1Var.u(new Integer(iHeight), "height");
            Object objA = bs0Var.a(fq1Var, "onDefaultPositionReceived", this);
            defpackage.lf0 lf0Var = defpackage.lf0.a;
            if (objA != lf0Var) {
                objA = y44Var;
            }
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
        return y44Var;
    }
}
