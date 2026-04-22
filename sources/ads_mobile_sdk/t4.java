package ads_mobile_sdk;

import android.os.Build;
import android.webkit.WebView;
import defpackage.dw4;
import defpackage.pk4;
import java.util.Collections;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class t4 {
    public final String a;
    public dw4 b;
    public int c;
    public long d;

    public t4(String str) {
        a();
        this.a = str;
        this.b = new dw4(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(r4 r4Var, p4 p4Var, JSONObject jSONObject) {
        String str;
        String str2 = r4Var.g;
        JSONObject jSONObject2 = new JSONObject();
        gy1.a(jSONObject2, "environment", "app");
        gy1.a(jSONObject2, "adSessionType", p4Var.h);
        JSONObject jSONObject3 = new JSONObject();
        gy1.a(jSONObject3, "deviceType", Build.MANUFACTURER + "; " + Build.MODEL);
        gy1.a(jSONObject3, "osVersion", Integer.toString(Build.VERSION.SDK_INT));
        gy1.a(jSONObject3, "os", "Android");
        gy1.a(jSONObject2, "deviceInfo", jSONObject3);
        int iA = mx1.a();
        if (iA == 1) {
            str = "ctv";
        } else if (iA == 2) {
            str = "mobile";
        } else {
            if (iA != 3) {
                throw null;
            }
            str = "other";
        }
        gy1.a(jSONObject2, "deviceCategory", str);
        JSONArray jSONArray = new JSONArray();
        jSONArray.put("clid");
        jSONArray.put("vlid");
        gy1.a(jSONObject2, "supports", jSONArray);
        JSONObject jSONObject4 = new JSONObject();
        gy1.a(jSONObject4, "partnerName", p4Var.a.a);
        gy1.a(jSONObject4, "partnerVersion", p4Var.a.b);
        gy1.a(jSONObject2, "omidNativeInfo", jSONObject4);
        JSONObject jSONObject5 = new JSONObject();
        gy1.a(jSONObject5, "libraryVersion", "1.5.2-google_20241009");
        gy1.a(jSONObject5, "appId", f41.b.a.getApplicationContext().getPackageName());
        gy1.a(jSONObject2, "app", jSONObject5);
        String str3 = p4Var.g;
        if (str3 != null) {
            gy1.a(jSONObject2, "contentUrl", str3);
        }
        String str4 = p4Var.f;
        if (str4 != null) {
            gy1.a(jSONObject2, "customReferenceData", str4);
        }
        JSONObject jSONObject6 = new JSONObject();
        Iterator it = Collections.unmodifiableList(p4Var.c).iterator();
        if (it.hasNext()) {
            throw pk4.i(it);
        }
        kx1.a.a((WebView) this.b.get(), "startSession", str2, jSONObject2, jSONObject6, jSONObject);
    }

    public void b() {
        this.b.clear();
    }

    public void c() {
    }

    public void a(r4 r4Var, p4 p4Var) {
        a(r4Var, p4Var, null);
    }

    public final void a() {
        this.d = System.nanoTime();
        this.c = 1;
    }

    public final void a(WebView webView) {
        this.b = new dw4(webView);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(o4 o4Var) {
        kx1 kx1Var = kx1.a;
        WebView webView = (WebView) this.b.get();
        String str = this.a;
        JSONObject jSONObject = new JSONObject();
        gy1.a(jSONObject, "impressionOwner", o4Var.a);
        gy1.a(jSONObject, "mediaEventsOwner", o4Var.b);
        gy1.a(jSONObject, "creativeType", o4Var.d);
        gy1.a(jSONObject, "impressionType", o4Var.e);
        gy1.a(jSONObject, "isolateVerificationScripts", Boolean.valueOf(o4Var.c));
        kx1Var.a(webView, "init", jSONObject, str);
    }
}
