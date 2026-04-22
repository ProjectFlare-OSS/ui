package ads_mobile_sdk;

import android.os.Handler;
import android.webkit.WebView;
import defpackage.dw4;
import defpackage.ki4;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class pm1 extends t4 {
    public WebView e;
    public Long f;
    public final Map g;
    public final String h;

    public pm1(String str, String str2, Map map) {
        super(str);
        this.f = null;
        this.g = map;
        this.h = str2;
    }

    @Override // ads_mobile_sdk.t4
    public final void a(r4 r4Var, p4 p4Var) {
        JSONObject jSONObject = new JSONObject();
        Map mapUnmodifiableMap = Collections.unmodifiableMap(p4Var.d);
        Iterator it = mapUnmodifiableMap.keySet().iterator();
        if (!it.hasNext()) {
            a(r4Var, p4Var, jSONObject);
        } else {
            mapUnmodifiableMap.get((String) it.next()).getClass();
            ki4.p();
        }
    }

    @Override // ads_mobile_sdk.t4
    public final void b() {
        this.b.clear();
        new Handler().postDelayed(new om1(this), Math.max(4000 - (this.f == null ? 4000L : (System.nanoTime() - this.f.longValue()) / 1000000), 2000L));
        this.e = null;
    }

    @Override // ads_mobile_sdk.t4
    public final void c() {
        WebView webView = new WebView(f41.b.a);
        this.e = webView;
        webView.getSettings().setJavaScriptEnabled(true);
        this.e.getSettings().setAllowContentAccess(false);
        this.e.getSettings().setAllowFileAccess(false);
        this.e.setWebViewClient(new nm1(this));
        this.b = new dw4(this.e);
        kx1.a(this.e, this.h);
        Iterator it = this.g.keySet().iterator();
        if (!it.hasNext()) {
            this.f = Long.valueOf(System.nanoTime());
            return;
        }
        this.g.get((String) it.next()).getClass();
        ki4.p();
    }
}
