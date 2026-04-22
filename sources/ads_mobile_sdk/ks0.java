package ads_mobile_sdk;

import android.content.Intent;
import android.net.Uri;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import defpackage.fw4;
import defpackage.is3;
import defpackage.jc2;
import defpackage.mk5;
import defpackage.oo4;
import defpackage.qk4;
import defpackage.sp3;
import defpackage.y44;
import defpackage.zy4;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ks0 extends WebViewClient {
    public static final qk4 s;
    public static final /* synthetic */ defpackage.dr1[] t;
    public final oo4 a;
    public final bs0 b;
    public final defpackage.kf0 c;
    public final dr0 d;
    public final g6 e;
    public final cm0 f;
    public final oy2 g;
    public final AtomicBoolean h;
    public final AtomicBoolean i;
    public final AtomicInteger j;
    public final oy2 k;
    public final oy2 l;
    public final oy2 m;
    public zy4 n;
    public fw4 o;
    public final oy2 p;
    public final AtomicBoolean q;
    public volatile zl2 r;

    static {
        jc2 jc2Var = new jc2(ks0.class, "loadedDeferred", "getLoadedDeferred()Lkotlinx/coroutines/CompletableDeferred;", 0);
        defpackage.x33.a.getClass();
        t = new defpackage.dr1[]{jc2Var, new jc2(ks0.class, "encounteredError", "getEncounteredError()Lcom/google/android/libraries/ads/mobile/sdk/internal/util/GmaResult$WebError;", 0), new jc2(ks0.class, "followUrls", "getFollowUrls()Z", 0), new jc2(ks0.class, "adEventEmitter", "getAdEventEmitter()Lcom/google/android/libraries/ads/mobile/sdk/internal/event/InternalAdEventListener;", 0), new jc2(ks0.class, "onJavascriptReadyListener", "getOnJavascriptReadyListener()Lcom/google/android/libraries/ads/mobile/sdk/internal/webview/JavascriptReadyListener;", 0)};
        s = new qk4();
    }

    public ks0(oo4 oo4Var, bs0 bs0Var, defpackage.kf0 kf0Var, dr0 dr0Var, g6 g6Var, cm0 cm0Var) {
        oo4Var.getClass();
        bs0Var.getClass();
        kf0Var.getClass();
        dr0Var.getClass();
        g6Var.getClass();
        cm0Var.getClass();
        this.a = oo4Var;
        this.b = bs0Var;
        this.c = kf0Var;
        this.d = dr0Var;
        this.e = g6Var;
        this.f = cm0Var;
        this.g = new oy2(null);
        this.h = new AtomicBoolean(false);
        this.i = new AtomicBoolean(false);
        this.j = new AtomicInteger(0);
        this.k = new oy2(null);
        this.l = new oy2(Boolean.FALSE);
        this.m = new oy2(null);
        this.p = new oy2(null);
        this.q = new AtomicBoolean(false);
    }

    public final cm0 a() {
        return this.f;
    }

    public final bs0 b() {
        return this.b;
    }

    public final zy4 c() {
        return this.n;
    }

    public final zl2 d() {
        return this.r;
    }

    public final fw4 e() {
        return this.o;
    }

    public final void f() {
        oy2 oy2Var = this.k;
        defpackage.dr1[] dr1VarArr = t;
        qp0 qp0Var = (qp0) oy2Var.getValue(this, dr1VarArr[1]);
        if (qp0Var != null) {
            defpackage.p70 p70Var = (defpackage.p70) this.g.getValue(this, dr1VarArr[0]);
            if (p70Var != null) {
                ((defpackage.q70) p70Var).N(qp0Var);
            }
            this.g.setValue(this, dr1VarArr[0], null);
            return;
        }
        if (this.b.j.get()) {
            rp0 rp0Var = rp0.c;
            defpackage.p70 p70Var2 = (defpackage.p70) this.g.getValue(this, dr1VarArr[0]);
            if (p70Var2 != null) {
                ((defpackage.q70) p70Var2).N(rp0Var);
            }
            this.g.setValue(this, dr1VarArr[0], null);
            return;
        }
        if (this.i.get()) {
            rp0 rp0Var2 = rp0.c;
            defpackage.p70 p70Var3 = (defpackage.p70) this.g.getValue(this, dr1VarArr[0]);
            if (p70Var3 != null) {
                ((defpackage.q70) p70Var3).N(rp0Var2);
            }
            this.g.setValue(this, dr1VarArr[0], null);
            return;
        }
        if (!this.h.get() || this.j.get() > 0) {
            return;
        }
        op0 op0Var = new op0(y44.a);
        defpackage.p70 p70Var4 = (defpackage.p70) this.g.getValue(this, dr1VarArr[0]);
        if (p70Var4 != null) {
            ((defpackage.q70) p70Var4).N(op0Var);
        }
        this.g.setValue(this, dr1VarArr[0], null);
    }

    @Override // android.webkit.WebViewClient
    public void onLoadResource(WebView webView, String str) throws Throwable {
        webView.getClass();
        str.getClass();
        Uri uri = Uri.parse(str);
        s.getClass();
        if (qk4.a(uri)) {
            mk5.d0(defpackage.zv0.a, new ds0(this, uri, null));
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) throws Throwable {
        webView.getClass();
        str.getClass();
        this.h.set(true);
        jq1 jq1Var = (jq1) this.p.getValue(this, t[4]);
        if (jq1Var != null) {
            mk5.d0(defpackage.zv0.a, new iq1(jq1Var.a, jq1Var.b, null));
        }
        f();
        if (this.b.j.get()) {
            defpackage.kf0 kf0Var = this.c;
            gs0 gs0Var = new gs0(this, null);
            kf0Var.getClass();
            mk5.T(kf0Var, defpackage.zv0.a, new q33(gs0Var, null), 2);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i, String str, String str2) {
        super.onReceivedError(webView, i, str, str2);
        this.k.setValue(this, t[1], new qp0(i, str, str2));
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        webView.getClass();
        renderProcessGoneDetail.getClass();
        this.b.a(renderProcessGoneDetail.rendererPriorityAtExit(), renderProcessGoneDetail.didCrash());
        return true;
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) throws Throwable {
        webView.getClass();
        webResourceRequest.getClass();
        qk4 qk4Var = s;
        Uri url = webResourceRequest.getUrl();
        url.getClass();
        qk4Var.getClass();
        if (qk4.a(url)) {
            Uri url2 = webResourceRequest.getUrl();
            url2.getClass();
            mk5.d0(defpackage.zv0.a, new ds0(this, url2, null));
            return true;
        }
        if (((Boolean) this.l.getValue(this, t[2])).booleanValue()) {
            Uri url3 = webResourceRequest.getUrl();
            url3.getClass();
            if (is3.G(url3.getScheme(), "http", true) || is3.G(url3.getScheme(), "https", true)) {
                if (!this.q.getAndSet(true)) {
                    r33.a(this.c, new hs0(this, webResourceRequest, null));
                }
                return super.shouldOverrideUrlLoading(webView, webResourceRequest);
            }
        }
        if (this.b.willNotDraw()) {
            sp3 sp3Var = fp0.a;
            fp0.b("Non-creative WebView unable to handle URL: " + webResourceRequest.getUrl(), null);
            return true;
        }
        Intent intent = new Intent("android.intent.action.VIEW");
        g6 g6Var = this.e;
        Uri url4 = webResourceRequest.getUrl();
        url4.getClass();
        intent.setData(g6Var.a(url4, this.b));
        zl2 zl2Var = this.r;
        if (zl2Var != null && !zl2Var.a()) {
            mk5.T(this.c, null, new is0(this, webResourceRequest, null), 3);
            return true;
        }
        if (this.d.a(intent) && !this.q.getAndSet(true)) {
            r33.a(this.c, new js0(this, webResourceRequest, null));
        }
        return true;
    }
}
