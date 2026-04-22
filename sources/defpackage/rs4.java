package defpackage;

import ads_mobile_sdk.gy1;
import ads_mobile_sdk.h;
import ads_mobile_sdk.kx1;
import ads_mobile_sdk.r4;
import ads_mobile_sdk.s4;
import ads_mobile_sdk.sw2;
import ads_mobile_sdk.t4;
import android.text.TextUtils;
import android.webkit.WebView;
import java.util.Collections;
import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class rs4 extends h {
    public final /* synthetic */ int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rs4(sw2 sw2Var, HashSet hashSet, JSONObject jSONObject, long j, int i) {
        super(sw2Var, hashSet, jSONObject, j);
        this.f = i;
    }

    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        switch (this.f) {
            case 0:
                return this.d.toString();
            default:
                if (gy1.c(this.d, ((sw2) this.b).a)) {
                    return null;
                }
                in4 in4Var = this.b;
                JSONObject jSONObject = this.d;
                ((sw2) in4Var).a = jSONObject;
                return jSONObject.toString();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ads_mobile_sdk.hx1
    public final void onPostExecute(String str) {
        s4 s4Var;
        switch (this.f) {
            case 0:
                s4 s4Var2 = s4.c;
                if (s4Var2 != null) {
                    for (r4 r4Var : Collections.unmodifiableCollection(s4Var2.a)) {
                        if (this.c.contains(r4Var.g)) {
                            t4 t4Var = r4Var.d;
                            if (this.e >= t4Var.d && t4Var.c != 3) {
                                t4Var.c = 3;
                                kx1.a.a((WebView) t4Var.b.get(), "setNativeViewHierarchy", str, t4Var.a);
                            }
                        }
                    }
                }
                super.onPostExecute(str);
                break;
            default:
                if (!TextUtils.isEmpty(str) && (s4Var = s4.c) != null) {
                    for (r4 r4Var2 : Collections.unmodifiableCollection(s4Var.a)) {
                        if (this.c.contains(r4Var2.g)) {
                            t4 t4Var2 = r4Var2.d;
                            if (this.e >= t4Var2.d) {
                                t4Var2.c = 2;
                                kx1.a.a((WebView) t4Var2.b.get(), "setNativeViewHierarchy", str, t4Var2.a);
                            }
                        }
                    }
                }
                super.onPostExecute(str);
                break;
        }
    }

    @Override // ads_mobile_sdk.hx1, android.os.AsyncTask
    public final /* bridge */ /* synthetic */ void onPostExecute(Object obj) {
        switch (this.f) {
            case 0:
                onPostExecute((String) obj);
                break;
            default:
                onPostExecute((String) obj);
                break;
        }
    }
}
