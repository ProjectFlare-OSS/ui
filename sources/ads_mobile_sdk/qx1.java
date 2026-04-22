package ads_mobile_sdk;

import android.view.View;
import defpackage.dv3;
import defpackage.q81;
import defpackage.wx4;
import defpackage.xw;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class qx1 extends dv3 implements q81 {
    public int a;
    public final /* synthetic */ dy1 b;
    public final /* synthetic */ View c;
    public final /* synthetic */ om0 d;
    public final /* synthetic */ String e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qx1(dy1 dy1Var, View view, om0 om0Var, String str, defpackage.ee0 ee0Var) {
        super(1, ee0Var);
        this.b = dy1Var;
        this.c = view;
        this.d = om0Var;
        this.e = str;
    }

    public final defpackage.ee0 create(defpackage.ee0 ee0Var) {
        return new qx1(this.b, this.c, this.d, this.e, ee0Var);
    }

    @Override // defpackage.q81
    public final Object invoke(Object obj) {
        return ((qx1) create((defpackage.ee0) obj)).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i = this.a;
        if (i != 0) {
            if (i == 1) {
                wx4.L(obj);
                return obj;
            }
            xw.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        wx4.L(obj);
        qy1 qy1Var = this.b.g;
        View view = this.c;
        om0 om0Var = this.d;
        String str = this.e;
        this.a = 1;
        qy1Var.getClass();
        Object objA = qy1.a(qy1Var, view, om0Var, str, this);
        defpackage.lf0 lf0Var = defpackage.lf0.a;
        return objA == lf0Var ? lf0Var : objA;
    }
}
