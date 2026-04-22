package ads_mobile_sdk;

import android.view.View;
import defpackage.dv3;
import defpackage.wx4;
import defpackage.xq4;
import defpackage.y44;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class gz1 extends dv3 implements defpackage.f91 {
    public /* synthetic */ xq4 a;
    public final /* synthetic */ mz1 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gz1(mz1 mz1Var, defpackage.ee0 ee0Var) {
        super(3, ee0Var);
        this.b = mz1Var;
    }

    @Override // defpackage.f91
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        gz1 gz1Var = new gz1(this.b, (defpackage.ee0) obj3);
        gz1Var.a = (xq4) obj2;
        return gz1Var.invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        wx4.L(obj);
        xq4 xq4Var = this.a;
        List list = this.b.n;
        list.getClass();
        defpackage.q50.I(list);
        List list2 = this.b.n;
        list2.getClass();
        View view = (View) defpackage.l50.W(list2);
        if (view != null) {
            this.b.f.a(xq4Var, view);
        }
        return y44.a;
    }
}
