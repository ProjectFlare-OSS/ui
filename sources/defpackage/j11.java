package defpackage;

import android.util.Log;
import com.google.firebase.crashlytics.internal.CrashlyticsRemoteConfigListener;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executor;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j11 implements du3, fe0 {
    public final /* synthetic */ k11 a;

    public /* synthetic */ j11(k11 k11Var) {
        this.a = k11Var;
    }

    @Override // defpackage.fe0
    public Object b(gx3 gx3Var) {
        boolean z;
        k11 k11Var = this.a;
        if (gx3Var.i()) {
            ra0 ra0Var = k11Var.c;
            synchronized (ra0Var) {
                ra0Var.c = wx4.A(null);
            }
            fb0 fb0Var = ra0Var.b;
            synchronized (fb0Var) {
                fb0Var.a.deleteFile(fb0Var.b);
            }
            ta0 ta0Var = (ta0) gx3Var.g();
            z = true;
            if (ta0Var != null) {
                JSONArray jSONArray = ta0Var.d;
                u01 u01Var = k11Var.a;
                if (u01Var != null) {
                    try {
                        u01Var.c(k11.d(jSONArray));
                    } catch (JSONException e) {
                        Log.e("FirebaseRemoteConfig", "Could not parse ABT experiments from the JSON response.", e);
                    } catch (w2 e2) {
                        Log.w("FirebaseRemoteConfig", "Could not update ABT experiments.", e2);
                    }
                }
                o14 o14Var = k11Var.j;
                try {
                    xo xoVarL = ((l92) o14Var.c).l(ta0Var);
                    Iterator it = ((Set) o14Var.e).iterator();
                    while (it.hasNext()) {
                        ((Executor) o14Var.d).execute(new l83((CrashlyticsRemoteConfigListener) it.next(), xoVarL, 1));
                    }
                } catch (m11 e3) {
                    Log.w("FirebaseRemoteConfig", "Exception publishing RolloutsState to subscribers. Continuing to listen for changes.", e3);
                }
            } else {
                Log.e("FirebaseRemoteConfig", "Activated configs written to disk are null.");
            }
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override // defpackage.du3
    public gx3 then(Object obj) {
        k11 k11Var = this.a;
        gx3 gx3VarB = k11Var.c.b();
        gx3 gx3VarB2 = k11Var.d.b();
        return wx4.U(gx3VarB, gx3VarB2).e(k11Var.b, new j(k11Var, gx3VarB, gx3VarB2, 9));
    }
}
