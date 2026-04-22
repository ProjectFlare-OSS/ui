package ads_mobile_sdk;

import android.webkit.WebResourceRequest;
import defpackage.dv3;
import defpackage.wx4;
import defpackage.xw;
import defpackage.y44;
import defpackage.zy4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class os0 extends dv3 implements defpackage.e91 {
    public int a;
    public final /* synthetic */ zy4 b;
    public final /* synthetic */ ps0 c;
    public final /* synthetic */ WebResourceRequest d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public os0(zy4 zy4Var, ps0 ps0Var, WebResourceRequest webResourceRequest, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.b = zy4Var;
        this.c = ps0Var;
        this.d = webResourceRequest;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new os0(this.b, this.c, this.d, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return ((os0) create((defpackage.kf0) obj, (defpackage.ee0) obj2)).invokeSuspend(y44.a);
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
        zy4 zy4Var = this.b;
        bs0 bs0Var = this.c.b;
        WebResourceRequest webResourceRequest = this.d;
        this.a = 1;
        Object objA = ((bj1) zy4Var).a(bs0Var, webResourceRequest, this);
        defpackage.lf0 lf0Var = defpackage.lf0.a;
        return objA == lf0Var ? lf0Var : objA;
    }
}
