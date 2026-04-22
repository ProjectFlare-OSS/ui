package defpackage;

import android.util.Log;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class na0 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ n34 c;

    public na0(n34 n34Var, int i, long j) {
        this.c = n34Var;
        this.a = i;
        this.b = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        final n34 n34Var = this.c;
        int i = this.a;
        final long j = this.b;
        synchronized (n34Var) {
            final int i2 = i - 1;
            final ey5 ey5VarJ = ((xa0) n34Var.d).j(3 - i2);
            final gx3 gx3VarB = ((ra0) n34Var.e).b();
            wx4.U(ey5VarJ, gx3VarB).e((ScheduledExecutorService) n34Var.g, new fe0() { // from class: ma0
                @Override // defpackage.fe0
                public final Object b(gx3 gx3Var) throws JSONException {
                    Boolean boolValueOf;
                    n34 n34Var2 = n34Var;
                    ey5 ey5Var = ey5VarJ;
                    gx3 gx3Var2 = gx3VarB;
                    long j2 = j;
                    int i3 = i2;
                    if (!ey5Var.i()) {
                        return wx4.z(new l11("Failed to auto-fetch config update.", ey5Var.f()));
                    }
                    if (!gx3Var2.i()) {
                        return wx4.z(new l11("Failed to get activated config for auto-fetch", gx3Var2.f()));
                    }
                    wa0 wa0Var = (wa0) ey5Var.g();
                    ta0 ta0VarA = (ta0) gx3Var2.g();
                    ta0 ta0Var = wa0Var.b;
                    if (ta0Var != null) {
                        boolValueOf = Boolean.valueOf(ta0Var.f >= j2);
                    } else {
                        boolValueOf = Boolean.valueOf(wa0Var.a == 1);
                    }
                    if (!boolValueOf.booleanValue()) {
                        Log.d("FirebaseRemoteConfig", "Fetched template version is the same as SDK's current version. Retrying fetch.");
                        n34Var2.e(i3, j2);
                        return wx4.A(null);
                    }
                    if (wa0Var.b == null) {
                        Log.d("FirebaseRemoteConfig", "The fetch succeeded, but the backend had no updates.");
                        return wx4.A(null);
                    }
                    if (ta0VarA == null) {
                        ta0VarA = ta0.c().a();
                    }
                    ta0 ta0Var2 = wa0Var.b;
                    JSONObject jSONObject = ta0VarA.e;
                    JSONObject jSONObject2 = ta0Var2.a;
                    JSONObject jSONObject3 = ta0Var2.b;
                    JSONObject jSONObject4 = ta0Var2.e;
                    JSONObject jSONObject5 = ta0.a(new JSONObject(jSONObject2.toString())).b;
                    HashMap mapB = ta0VarA.b();
                    HashMap mapB2 = ta0Var2.b();
                    HashSet hashSet = new HashSet();
                    JSONObject jSONObject6 = ta0VarA.b;
                    Iterator<String> itKeys = jSONObject6.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        if (!jSONObject3.has(next)) {
                            hashSet.add(next);
                        } else if (!jSONObject6.get(next).equals(jSONObject3.get(next))) {
                            hashSet.add(next);
                        } else if ((jSONObject.has(next) && !jSONObject4.has(next)) || (!jSONObject.has(next) && jSONObject4.has(next))) {
                            hashSet.add(next);
                        } else if (jSONObject.has(next) && jSONObject4.has(next) && !jSONObject.getJSONObject(next).toString().equals(jSONObject4.getJSONObject(next).toString())) {
                            hashSet.add(next);
                        } else if (mapB.containsKey(next) != mapB2.containsKey(next)) {
                            hashSet.add(next);
                        } else if (mapB.containsKey(next) && mapB2.containsKey(next) && !((Map) mapB.get(next)).equals(mapB2.get(next))) {
                            hashSet.add(next);
                        } else {
                            jSONObject5.remove(next);
                        }
                    }
                    Iterator<String> itKeys2 = jSONObject5.keys();
                    while (itKeys2.hasNext()) {
                        hashSet.add(itKeys2.next());
                    }
                    if (hashSet.isEmpty()) {
                        Log.d("FirebaseRemoteConfig", "Config was fetched, but no params changed.");
                        return wx4.A(null);
                    }
                    synchronized (n34Var2) {
                        Iterator it = ((LinkedHashSet) n34Var2.b).iterator();
                        while (it.hasNext()) {
                            ((bb0) it.next()).getClass();
                        }
                    }
                    return wx4.A(null);
                }
            });
        }
    }
}
