package defpackage;

import android.app.Application;
import android.content.Context;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class q11 {
    public final a11 a;
    public final xh3 b;

    public q11(a11 a11Var, xh3 xh3Var, ye0 ye0Var, vh3 vh3Var) {
        a11Var.getClass();
        xh3Var.getClass();
        ye0Var.getClass();
        vh3Var.getClass();
        this.a = a11Var;
        this.b = xh3Var;
        Log.d("FirebaseSessions", "Initializing Firebase Sessions 3.0.4.");
        a11Var.a();
        Context applicationContext = a11Var.a.getApplicationContext();
        if (applicationContext instanceof Application) {
            ((Application) applicationContext).registerActivityLifecycleCallbacks(vh3Var);
            mk5.T(wx4.e(ye0Var), null, new i5(this, vh3Var, (ee0) null, 13), 3);
        } else {
            Log.e("FirebaseSessions", "Failed to register lifecycle callbacks, unexpected context " + applicationContext.getClass() + '.');
        }
    }
}
