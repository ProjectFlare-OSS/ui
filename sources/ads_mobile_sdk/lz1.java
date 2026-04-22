package ads_mobile_sdk;

import android.view.View;
import defpackage.dv3;
import defpackage.wx4;
import defpackage.xq4;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class lz1 extends dv3 implements defpackage.f91 {
    public /* synthetic */ xq4 a;
    public final /* synthetic */ mz1 b;
    public final /* synthetic */ View c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lz1(mz1 mz1Var, View view, defpackage.ee0 ee0Var) {
        super(3, ee0Var);
        this.b = mz1Var;
        this.c = view;
    }

    @Override // defpackage.f91
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        lz1 lz1Var = new lz1(this.b, this.c, (defpackage.ee0) obj3);
        lz1Var.a = (xq4) obj2;
        return lz1Var.invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        wx4.L(obj);
        this.b.f.a(this.a, this.c);
        this.b.n.add(this.c);
        return y44.a;
    }
}
