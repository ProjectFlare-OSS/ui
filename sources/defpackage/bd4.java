package defpackage;

import android.content.pm.PackageInfo;
import android.net.Uri;
import android.webkit.WebView;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class bd4 {
    public static final WeakHashMap a;

    static {
        Uri.parse("*");
        Uri.parse("");
        a = new WeakHashMap();
    }

    public static PackageInfo a() {
        return (PackageInfo) Class.forName("android.webkit.WebViewFactory").getMethod("getLoadedPackageInfo", null).invoke(null, null);
    }

    public static hd4 b(WebView webView) {
        if (!ed4.k.b()) {
            return new hd4(gd4.a.createWebView(webView));
        }
        WeakHashMap weakHashMap = a;
        hd4 hd4Var = (hd4) weakHashMap.get(webView);
        if (hd4Var != null) {
            return hd4Var;
        }
        hd4 hd4Var2 = new hd4(gd4.a.createWebView(webView));
        weakHashMap.put(webView, hd4Var2);
        return hd4Var2;
    }
}
