package ads_mobile_sdk;

import android.view.View;
import defpackage.dv3;
import defpackage.wx4;
import defpackage.xq4;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class vy1 extends dv3 implements defpackage.f91 {
    public /* synthetic */ xq4 a;
    public final /* synthetic */ mz1 b;
    public final /* synthetic */ View c;
    public final /* synthetic */ om0 d;
    public final /* synthetic */ String e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vy1(mz1 mz1Var, View view, om0 om0Var, String str, defpackage.ee0 ee0Var) {
        super(3, ee0Var);
        this.b = mz1Var;
        this.c = view;
        this.d = om0Var;
        this.e = str;
    }

    @Override // defpackage.f91
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        vy1 vy1Var = new vy1(this.b, this.c, this.d, this.e, (defpackage.ee0) obj3);
        vy1Var.a = (xq4) obj2;
        return vy1Var.invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        wx4.L(obj);
        xq4 xq4Var = this.a;
        ex1 ex1Var = this.b.f;
        View view = this.c;
        om0 om0Var = this.d;
        String str = this.e;
        ex1Var.getClass();
        xq4Var.getClass();
        view.getClass();
        om0Var.getClass();
        return y44.a;
    }
}
