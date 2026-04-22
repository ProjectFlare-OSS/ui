package ads_mobile_sdk;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import defpackage.do4;
import defpackage.gn4;
import defpackage.up4;
import defpackage.vk5;
import defpackage.zo4;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class l43 implements gn4 {
    public static final l43 g = new l43();
    public static final Handler h = new Handler(Looper.getMainLooper());
    public static Handler i = null;
    public static final zo4 j = new zo4();
    public static final up4 k = new up4();
    public long f;
    public final ArrayList a = new ArrayList();
    public final ArrayList b = new ArrayList();
    public final s7 d = new s7();
    public final k82 c = new k82();
    public final sw2 e = new sw2(new ix1());

    public final void a(View view, do4 do4Var, JSONObject jSONObject, boolean z) {
        Object obj;
        boolean z2;
        if (vk5.c(view) == null) {
            s7 s7Var = this.d;
            char c = s7Var.d.contains(view) ? (char) 1 : s7Var.j ? (char) 2 : (char) 3;
            if (c == 3) {
                return;
            }
            JSONObject jSONObjectA = do4Var.a(view);
            gy1.a(jSONObject, jSONObjectA);
            s7 s7Var2 = this.d;
            if (s7Var2.a.size() == 0) {
                obj = null;
            } else {
                Object obj2 = (String) s7Var2.a.get(view);
                if (obj2 != null) {
                    s7Var2.a.remove(view);
                }
                obj = obj2;
            }
            boolean z3 = false;
            if (obj != null) {
                try {
                    jSONObjectA.put("adSessionId", obj);
                } catch (JSONException e) {
                    Log.e("OMIDLIB", "Error with setting ad session id", e);
                }
                s7 s7Var3 = this.d;
                if (s7Var3.i.containsKey(view)) {
                    s7Var3.i.put(view, Boolean.TRUE);
                } else {
                    z3 = true;
                }
                try {
                    jSONObjectA.put("hasWindowFocus", Boolean.valueOf(z3));
                } catch (JSONException e2) {
                    Log.e("OMIDLIB", "Error with setting has window focus", e2);
                }
                boolean zContains = this.d.h.contains(obj);
                Object objValueOf = Boolean.valueOf(zContains);
                if (zContains) {
                    try {
                        jSONObjectA.put("isPipActive", objValueOf);
                    } catch (JSONException e3) {
                        Log.e("OMIDLIB", "Error with setting is picture-in-picture active", e3);
                    }
                }
                this.d.j = true;
                return;
            }
            s7 s7Var4 = this.d;
            r7 r7Var = (r7) s7Var4.b.get(view);
            if (r7Var != null) {
                s7Var4.b.remove(view);
            }
            if (r7Var != null) {
                nm0 nm0Var = r7Var.a;
                JSONArray jSONArray = new JSONArray();
                ArrayList arrayList = r7Var.b;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj3 = arrayList.get(i2);
                    i2++;
                    jSONArray.put((String) obj3);
                }
                try {
                    jSONObjectA.put("isFriendlyObstructionFor", jSONArray);
                    jSONObjectA.put("friendlyObstructionClass", nm0Var.b);
                    jSONObjectA.put("friendlyObstructionPurpose", nm0Var.c);
                    jSONObjectA.put("friendlyObstructionReason", nm0Var.d);
                } catch (JSONException e4) {
                    Log.e("OMIDLIB", "Error with setting friendly obstruction", e4);
                }
                z2 = true;
            } else {
                z2 = false;
            }
            do4Var.a(view, jSONObjectA, this, c == 1, z || z2);
        }
    }
}
