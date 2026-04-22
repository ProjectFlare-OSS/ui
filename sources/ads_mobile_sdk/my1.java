package ads_mobile_sdk;

import android.view.View;
import defpackage.dv3;
import defpackage.q81;
import defpackage.wx4;
import defpackage.xw;
import defpackage.y44;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class my1 extends dv3 implements q81 {
    public int a;
    public final /* synthetic */ ss0 b;
    public final /* synthetic */ qy1 c;
    public final /* synthetic */ ya1 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public my1(ss0 ss0Var, qy1 qy1Var, ya1 ya1Var, defpackage.ee0 ee0Var) {
        super(1, ee0Var);
        this.b = ss0Var;
        this.c = qy1Var;
        this.d = ya1Var;
    }

    public final defpackage.ee0 create(defpackage.ee0 ee0Var) {
        return new my1(this.b, this.c, this.d, ee0Var);
    }

    @Override // defpackage.q81
    public final Object invoke(Object obj) {
        return ((my1) create((defpackage.ee0) obj)).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i = this.a;
        if (i == 0) {
            wx4.L(obj);
            ss0 ss0Var = this.b;
            ss0Var.getClass();
            ArrayList arrayList = new ArrayList();
            int childCount = ss0Var.getChildCount();
            int i2 = 0;
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = ss0Var.getChildAt(i3);
                if (!defpackage.um1.d(childAt, ss0Var.a)) {
                    childAt.getClass();
                    arrayList.add(childAt);
                }
            }
            qy1 qy1Var = this.c;
            ya1 ya1Var = this.d;
            int size = arrayList.size();
            while (i2 < size) {
                Object obj2 = arrayList.get(i2);
                i2++;
                View view = (View) obj2;
                ex1 ex1Var = qy1Var.c;
                om0 om0Var = om0.OTHER;
                ex1Var.getClass();
                ya1Var.getClass();
                view.getClass();
                om0Var.getClass();
            }
            bs0 bs0Var = this.b.a;
            defpackage.fq1 fq1Var = new defpackage.fq1();
            this.a = 1;
            Object objA = bs0Var.a(fq1Var, "onSdkLoaded", this);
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
