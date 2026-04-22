package defpackage;

import android.os.Build;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.Executor;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class k11 {
    public final u01 a;
    public final Executor b;
    public final ra0 c;
    public final ra0 d;
    public final ra0 e;
    public final xa0 f;
    public final za0 g;
    public final eb0 h;
    public final ly2 i;
    public final o14 j;

    public k11(u01 u01Var, Executor executor, ra0 ra0Var, ra0 ra0Var2, ra0 ra0Var3, xa0 xa0Var, za0 za0Var, eb0 eb0Var, ly2 ly2Var, o14 o14Var) {
        this.a = u01Var;
        this.b = executor;
        this.c = ra0Var;
        this.d = ra0Var2;
        this.e = ra0Var3;
        this.f = xa0Var;
        this.g = za0Var;
        this.h = eb0Var;
        this.i = ly2Var;
        this.j = o14Var;
    }

    public static ArrayList d(JSONArray jSONArray) throws JSONException {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            HashMap map = new HashMap();
            JSONObject jSONObject = jSONArray.getJSONObject(i);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, jSONObject.getString(next));
            }
            arrayList.add(map);
        }
        return arrayList;
    }

    public final boolean a(String str) {
        String string;
        Pattern pattern = za0.f;
        Pattern pattern2 = za0.e;
        za0 za0Var = this.g;
        ra0 ra0Var = za0Var.c;
        ta0 ta0VarC = ra0Var.c();
        String string2 = null;
        if (ta0VarC == null) {
            string = null;
        } else {
            try {
                string = ta0VarC.b.getString(str);
            } catch (JSONException unused) {
                string = null;
            }
        }
        if (string != null) {
            if (pattern2.matcher(string).matches()) {
                za0Var.a(str, ra0Var.c());
                return true;
            }
            if (pattern.matcher(string).matches()) {
                za0Var.a(str, ra0Var.c());
                return false;
            }
        }
        ta0 ta0VarC2 = za0Var.d.c();
        if (ta0VarC2 != null) {
            try {
                string2 = ta0VarC2.b.getString(str);
            } catch (JSONException unused2) {
            }
        }
        if (string2 != null) {
            if (pattern2.matcher(string2).matches()) {
                return true;
            }
            if (pattern.matcher(string2).matches()) {
                return false;
            }
        }
        za0.b(str, "Boolean");
        return false;
    }

    public final long b(String str) {
        Long lValueOf;
        za0 za0Var = this.g;
        ra0 ra0Var = za0Var.c;
        ta0 ta0VarC = ra0Var.c();
        Long lValueOf2 = null;
        if (ta0VarC == null) {
            lValueOf = null;
        } else {
            try {
                lValueOf = Long.valueOf(ta0VarC.b.getLong(str));
            } catch (JSONException unused) {
                lValueOf = null;
            }
        }
        if (lValueOf != null) {
            za0Var.a(str, ra0Var.c());
            return lValueOf.longValue();
        }
        ta0 ta0VarC2 = za0Var.d.c();
        if (ta0VarC2 != null) {
            try {
                lValueOf2 = Long.valueOf(ta0VarC2.b.getLong(str));
            } catch (JSONException unused2) {
            }
        }
        if (lValueOf2 != null) {
            return lValueOf2.longValue();
        }
        za0.b(str, "Long");
        return 0L;
    }

    public final void c(boolean z) {
        HttpURLConnection httpURLConnection;
        ly2 ly2Var = this.i;
        synchronized (ly2Var) {
            cb0 cb0Var = (cb0) ly2Var.c;
            synchronized (cb0Var.r) {
                try {
                    cb0Var.e = z;
                    n34 n34Var = cb0Var.g;
                    if (n34Var != null) {
                        n34Var.a = z;
                    }
                    if (Build.VERSION.SDK_INT >= 26 && z && (httpURLConnection = cb0Var.f) != null) {
                        httpURLConnection.disconnect();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (!z) {
                synchronized (ly2Var) {
                    if (!((LinkedHashSet) ly2Var.b).isEmpty()) {
                        ((cb0) ly2Var.c).e(0L);
                    }
                }
            }
        }
    }
}
