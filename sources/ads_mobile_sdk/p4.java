package ads_mobile_sdk;

import android.webkit.WebView;
import defpackage.xw;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class p4 {
    public final p22 a;
    public final WebView b;
    public final ArrayList c = new ArrayList();
    public final HashMap d = new HashMap();
    public final String e = null;
    public final String f;
    public final String g;
    public final q4 h;

    public p4(p22 p22Var, WebView webView, String str, String str2, q4 q4Var) {
        this.a = p22Var;
        this.b = webView;
        this.h = q4Var;
        this.g = str;
        this.f = str2;
    }

    public static p4 a(p22 p22Var, WebView webView, String str, String str2) {
        if (p22Var == null) {
            xw.l("Partner is null");
            return null;
        }
        if (webView == null) {
            xw.l("WebView is null");
            return null;
        }
        if (str2 == null || str2.length() <= 256) {
            return new p4(p22Var, webView, str, str2, q4.b);
        }
        xw.l("CustomReferenceData is greater than 256 characters");
        return null;
    }

    public static p4 b(p22 p22Var, WebView webView, String str, String str2) {
        if (p22Var == null) {
            xw.l("Partner is null");
            return null;
        }
        if (webView == null) {
            xw.l("WebView is null");
            return null;
        }
        if (str2 == null || str2.length() <= 256) {
            return new p4(p22Var, webView, str, str2, q4.c);
        }
        xw.l("CustomReferenceData is greater than 256 characters");
        return null;
    }

    public final String c() {
        return this.e;
    }

    public final WebView d() {
        return this.b;
    }

    public final q4 a() {
        return this.h;
    }

    public final Map b() {
        return Collections.unmodifiableMap(this.d);
    }
}
