package ads_mobile_sdk;

import android.net.Uri;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import defpackage.fp4;
import defpackage.mk5;
import defpackage.oo4;
import defpackage.vl4;
import defpackage.zy4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ps0 extends ks0 {
    public final fp4 u;
    public final vl4 v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ps0(oo4 oo4Var, bs0 bs0Var, defpackage.kf0 kf0Var, dr0 dr0Var, g6 g6Var, cm0 cm0Var, fp4 fp4Var, vl4 vl4Var) {
        super(oo4Var, bs0Var, kf0Var, dr0Var, g6Var, cm0Var);
        oo4Var.getClass();
        bs0Var.getClass();
        kf0Var.getClass();
        dr0Var.getClass();
        g6Var.getClass();
        cm0Var.getClass();
        vl4Var.getClass();
        this.u = fp4Var;
        this.v = vl4Var;
    }

    public final fp4 g() {
        return this.u;
    }

    public final vl4 h() {
        return this.v;
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        Uri url = webResourceRequest != null ? webResourceRequest.getUrl() : null;
        if (url == null) {
            return null;
        }
        mk5.T(this.c, null, new ls0(url, webResourceRequest, this, null), 3);
        zy4 zy4Var = this.n;
        defpackage.zv0 zv0Var = defpackage.zv0.a;
        WebResourceResponse webResourceResponse = zy4Var != null ? (WebResourceResponse) mk5.d0(zv0Var, new os0(zy4Var, this, webResourceRequest, null)) : null;
        if (webResourceResponse != null) {
            return webResourceResponse;
        }
        cm0 cm0Var = this.f;
        cm0Var.getClass();
        return ((Boolean) cm0Var.a("gads_analytics_events_via_webview_requests", Boolean.FALSE, vl.b)).booleanValue() ? (WebResourceResponse) mk5.d0(zv0Var, new ms0(url, webResourceRequest, this, null)) : (WebResourceResponse) mk5.d0(zv0Var, new ns0(url, webResourceRequest, this, null));
    }
}
