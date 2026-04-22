package defpackage;

import ads_mobile_sdk.c93;
import ads_mobile_sdk.gy1;
import ads_mobile_sdk.l43;
import ads_mobile_sdk.r4;
import ads_mobile_sdk.s4;
import ads_mobile_sdk.s7;
import ads_mobile_sdk.sm2;
import ads_mobile_sdk.sw2;
import ads_mobile_sdk.wm2;
import android.util.Log;
import android.view.View;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class zo4 implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        l43 l43Var = l43.g;
        l43Var.getClass();
        l43Var.b.clear();
        Iterator it = Collections.unmodifiableCollection(s4.c.b).iterator();
        while (it.hasNext()) {
            ((r4) it.next()).getClass();
        }
        l43Var.f = System.nanoTime();
        l43Var.d.a();
        long jNanoTime = System.nanoTime();
        sm2 sm2Var = l43Var.c.b;
        if (l43Var.d.f.size() > 0) {
            for (String str : l43Var.d.f) {
                JSONObject jSONObjectA = sm2Var.a(null);
                View view = (View) l43Var.d.c.get(str);
                c93 c93Var = l43Var.c.a;
                String str2 = (String) l43Var.d.g.get(str);
                if (str2 != null) {
                    JSONObject jSONObjectA2 = c93Var.a(view);
                    try {
                        jSONObjectA2.put("adSessionId", str);
                    } catch (JSONException e) {
                        Log.e("OMIDLIB", "Error with setting ad session id", e);
                    }
                    try {
                        jSONObjectA2.put("notVisibleReason", str2);
                    } catch (JSONException e2) {
                        Log.e("OMIDLIB", "Error with setting not visible reason", e2);
                    }
                    gy1.a(jSONObjectA, jSONObjectA2);
                }
                gy1.a(jSONObjectA);
                HashSet hashSet = new HashSet();
                hashSet.add(str);
                sw2 sw2Var = l43Var.e;
                sw2Var.b.a(new rs4(sw2Var, hashSet, jSONObjectA, jNanoTime, 0));
            }
        }
        if (l43Var.d.e.size() > 0) {
            JSONObject jSONObjectA3 = sm2Var.a(null);
            sm2Var.a(null, jSONObjectA3, l43Var, true, false);
            gy1.a(jSONObjectA3);
            sw2 sw2Var2 = l43Var.e;
            sw2Var2.b.a(new rs4(sw2Var2, l43Var.d.e, jSONObjectA3, jNanoTime, 1));
        } else {
            sw2 sw2Var3 = l43Var.e;
            sw2Var3.b.a(new sq4(sw2Var3));
        }
        s7 s7Var = l43Var.d;
        s7Var.a.clear();
        s7Var.b.clear();
        s7Var.c.clear();
        s7Var.d.clear();
        s7Var.e.clear();
        s7Var.f.clear();
        s7Var.g.clear();
        s7Var.j = false;
        s7Var.h.clear();
        System.nanoTime();
        if (l43Var.a.size() > 0) {
            Iterator it2 = l43Var.a.iterator();
            if (it2.hasNext()) {
                throw pk4.i(it2);
            }
        }
        wm2.d.a();
    }
}
