package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.ed4;
import defpackage.ei4;
import defpackage.wx4;
import defpackage.y44;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ub3 extends dv3 implements defpackage.e91 {
    public final /* synthetic */ ac3 a;
    public final /* synthetic */ defpackage.xx2 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ub3(defpackage.xx2 xx2Var, ac3 ac3Var, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.a = ac3Var;
        this.b = xx2Var;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new ub3(this.b, this.a, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        ac3 ac3Var = this.a;
        return new ub3(this.b, ac3Var, (defpackage.ee0) obj2).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        wx4.L(obj);
        cm0 cm0Var = this.a.c;
        cm0Var.getClass();
        for (String str : (List) cm0Var.a("gads:webview_preconnect_domain_list", ei4.s("https://fonts.googleapis.com", "https://googleads.g.doubleclick.net", "https://lh3.googleusercontent.com", "https://pagead2.googlesyndication.com", "https://pubads.g.doubleclick.net", "https://redirector.gvt1.com", "https://redirector.gvt1-cn.com", "https://static.doubleclick.net", "https://s0.2mdn.net", "https://s1.2mdn.net", "https://tpc.googlesyndication.com", "https://www.googletagservices.com", "https://www.gstatic.com", "https://lh3.googleusercontent.com"), vl.g)) {
            defpackage.yx2 yx2Var = (defpackage.yx2) this.b;
            yx2Var.getClass();
            if (!ed4.l.b()) {
                throw ed4.a();
            }
            yx2Var.a.preconnect(str);
        }
        return y44.a;
    }
}
