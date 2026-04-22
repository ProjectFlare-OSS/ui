package ads_mobile_sdk;

import android.view.View;
import defpackage.dv3;
import defpackage.q81;
import defpackage.wx4;
import defpackage.xq4;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class yx1 extends dv3 implements q81 {
    public final /* synthetic */ dy1 a;
    public final /* synthetic */ xq4 b;
    public final /* synthetic */ View c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yx1(dy1 dy1Var, xq4 xq4Var, View view, defpackage.ee0 ee0Var) {
        super(1, ee0Var);
        this.a = dy1Var;
        this.b = xq4Var;
        this.c = view;
    }

    public final defpackage.ee0 create(defpackage.ee0 ee0Var) {
        return new yx1(this.a, this.b, this.c, ee0Var);
    }

    @Override // defpackage.q81
    public final Object invoke(Object obj) {
        return ((yx1) create((defpackage.ee0) obj)).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        wx4.L(obj);
        this.a.e.a(this.b, this.c);
        return y44.a;
    }
}
