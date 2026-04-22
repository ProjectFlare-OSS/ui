package ads_mobile_sdk;

import android.net.Uri;
import android.util.Log;
import android.webkit.WebView;
import defpackage.pk4;
import defpackage.sc4;
import defpackage.xq4;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class wa1 {
    public final /* synthetic */ ya1 a;

    public wa1(ya1 ya1Var) {
        this.a = ya1Var;
    }

    public final void onPostMessage(WebView webView, sc4 sc4Var, Uri uri, boolean z, defpackage.eo1 eo1Var) {
        int i = sc4Var.b;
        if (i != 0) {
            throw new IllegalStateException(pk4.q(new StringBuilder("Wrong data accessor type detected. "), i != 0 ? i != 1 ? "Unknown" : "ArrayBuffer" : "String", " expected, but got ", "String"));
        }
        try {
            JSONObject jSONObject = new JSONObject(sc4Var.a);
            String string = jSONObject.getString("method");
            String string2 = jSONObject.getJSONObject("data").getString("adSessionId");
            if (string.equals("startSession")) {
                this.a.a(string2);
                return;
            }
            if (string.equals("finishSession")) {
                ya1 ya1Var = this.a;
                xq4 xq4Var = (xq4) ya1Var.e.get(string2);
                if (xq4Var != null) {
                    xq4Var.a();
                    ya1Var.e.remove(string2);
                }
            }
        } catch (JSONException e) {
            Log.e("OMIDLIB", "Error parsing JS message in JavaScriptSessionService.", e);
        }
    }
}
