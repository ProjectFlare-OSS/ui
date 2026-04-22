package defpackage;

import android.util.Log;
import android.view.ViewGroup;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import java.util.Locale;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class i65 extends WebViewClient {
    public final /* synthetic */ n65 a;

    public /* synthetic */ i65(n65 n65Var) {
        Objects.requireNonNull(n65Var);
        this.a = n65Var;
    }

    @Override // android.webkit.WebViewClient
    public final void onLoadResource(WebView webView, String str) {
        int i = n65.d;
        if (str == null || !str.startsWith("consent://")) {
            return;
        }
        this.a.b.r(str);
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        n65 n65Var = this.a;
        if (n65Var.c) {
            return;
        }
        Log.d("UserMessagingPlatform", "Wall html loaded.");
        n65Var.c = true;
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i, String str, String str2) {
        xa0 xa0Var = this.a.b;
        xa0Var.getClass();
        Locale locale = Locale.US;
        ((o55) xa0Var.g).b(new td5(2, "WebResourceError(" + i + ", " + str2 + "): " + str));
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        if (webView == null) {
            return true;
        }
        String str = true != renderProcessGoneDetail.didCrash() ? "was stopped by system" : "crashed";
        Log.w("UserMessagingPlatform", "WebView render process " + str + ". Renderer priority at exit: " + renderProcessGoneDetail.rendererPriorityAtExit());
        ViewGroup viewGroup = (ViewGroup) webView.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(webView);
        }
        webView.destroy();
        return true;
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        String string = webResourceRequest.getUrl().toString();
        int i = n65.d;
        if (string == null || !string.startsWith("consent://")) {
            return false;
        }
        this.a.b.r(string);
        return true;
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        int i = n65.d;
        if (str == null || !str.startsWith("consent://")) {
            return false;
        }
        this.a.b.r(str);
        return true;
    }
}
