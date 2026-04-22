package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.ed4;
import defpackage.ei4;
import defpackage.wx4;
import defpackage.y44;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class lb3 extends dv3 implements defpackage.e91 {
    public final /* synthetic */ defpackage.xx2 a;
    public final /* synthetic */ ac3 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lb3(defpackage.xx2 xx2Var, ac3 ac3Var, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.a = xx2Var;
        this.b = ac3Var;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new lb3(this.a, this.b, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return new lb3(this.a, this.b, (defpackage.ee0) obj2).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        wx4.L(obj);
        defpackage.xx2 xx2Var = this.a;
        cm0 cm0Var = this.b.c;
        cm0Var.getClass();
        Set<String> setH0 = defpackage.l50.h0((List) cm0Var.a("gads:webview_quic_hints_domain_list", ei4.s("https://googleads.g.doubleclick.net", "https://pagead2.googlesyndication.com", "https://pubads.g.doubleclick.net", "https://redirector.gvt1.com", "https://redirector.gvt1-cn.com", "https://static.doubleclick.net", "https://s0.2mdn.net", "https://s1.2mdn.net", "https://tpc.googlesyndication.com", "https://www.gstatic.com", "https://lh3.googleusercontent.com"), vl.g));
        defpackage.yx2 yx2Var = (defpackage.yx2) xx2Var;
        yx2Var.getClass();
        if (!ed4.m.b()) {
            throw ed4.a();
        }
        yx2Var.a.addQuicHints(setH0);
        return y44.a;
    }
}
