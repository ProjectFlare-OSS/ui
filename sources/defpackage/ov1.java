package defpackage;

import android.content.Context;
import android.webkit.WebSettings;
import android.webkit.WebView;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ov1 {
    public final Context a;
    public final String b;
    public final String c;
    public final String d;
    public final boolean e;

    static {
        new ig2("LicensesDialog", "http://psdev.de/LicensesDialog", "Copyright 2013-2016 Philip Schiffer", new dh(0));
    }

    public ov1(Context context, String str, String str2, String str3, boolean z) {
        this.a = context;
        this.b = str2;
        this.c = str;
        this.d = str3;
        this.e = z;
    }

    public final void a() {
        Context context = this.a;
        WebView webView = new WebView(context);
        WebSettings settings = webView.getSettings();
        settings.setSupportMultipleWindows(true);
        if (this.e && y25.u("FORCE_DARK")) {
            if ((context.getResources().getConfiguration().uiMode & 48) == 32) {
                uc4.a(settings, 2);
            } else {
                uc4.a(settings, 0);
            }
        }
        webView.setWebChromeClient(new mv1(context));
        webView.loadDataWithBaseURL(null, this.c, "text/html", "utf-8", null);
        y75 y75Var = new y75(context, 1, (byte) 0);
        wa waVar = (wa) y75Var.c;
        waVar.d = this.b;
        waVar.t = webView;
        y75Var.m(this.d, new k(9));
        ab abVarD = y75Var.d();
        abVarD.setOnDismissListener(new kv1(this));
        abVarD.setOnShowListener(new lv1());
        abVarD.show();
    }
}
