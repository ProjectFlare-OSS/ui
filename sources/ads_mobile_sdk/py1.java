package ads_mobile_sdk;

import android.webkit.WebView;
import defpackage.dv3;
import defpackage.q81;
import defpackage.wx4;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class py1 extends dv3 implements q81 {
    public final /* synthetic */ qy1 a;
    public final /* synthetic */ WebView b;
    public final /* synthetic */ boolean c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public py1(qy1 qy1Var, WebView webView, boolean z, defpackage.ee0 ee0Var) {
        super(1, ee0Var);
        this.a = qy1Var;
        this.b = webView;
        this.c = z;
    }

    public final defpackage.ee0 create(defpackage.ee0 ee0Var) {
        return new py1(this.a, this.b, this.c, ee0Var);
    }

    @Override // defpackage.q81
    public final Object invoke(Object obj) {
        return ((py1) create((defpackage.ee0) obj)).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        wx4.L(obj);
        ex1 ex1Var = this.a.c;
        WebView webView = this.b;
        boolean z = this.c;
        ex1Var.getClass();
        webView.getClass();
        return (ya1) ex1Var.f.b("CreateJavaScriptSessionService", new qw1(ex1Var, webView, z));
    }
}
