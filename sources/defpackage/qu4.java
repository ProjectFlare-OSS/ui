package defpackage;

import ads_mobile_sdk.ds0;
import ads_mobile_sdk.ks0;
import ads_mobile_sdk.qs0;
import android.net.Uri;
import android.webkit.WebView;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class qu4 extends ks0 {
    @Override // ads_mobile_sdk.ks0, android.webkit.WebViewClient
    public final void onLoadResource(WebView webView, String str) throws Throwable {
        webView.getClass();
        str.getClass();
        Uri uri = Uri.parse(str);
        ks0.s.getClass();
        if (qk4.a(uri)) {
            mk5.d0(zv0.a, new ds0(this, uri, null));
        } else {
            mk5.T(this.c, null, new qs0(this, str, null), 3);
        }
    }
}
