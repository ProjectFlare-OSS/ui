package ads_mobile_sdk;

import android.webkit.WebView;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class jx1 implements Runnable {
    public final /* synthetic */ WebView a;
    public final /* synthetic */ String b;
    public final /* synthetic */ kx1 c;

    public jx1(kx1 kx1Var, WebView webView, String str) {
        this.c = kx1Var;
        this.a = webView;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        kx1 kx1Var = this.c;
        WebView webView = this.a;
        String str = this.b;
        kx1Var.getClass();
        kx1.a(webView, str);
    }
}
