package defpackage;

import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class y71 {
    public static final x71 a = x71.a;

    public static x71 a(w61 w61Var) {
        while (w61Var != null) {
            if (w61Var.z()) {
                w61Var.t();
            }
            w61Var = w61Var.u;
        }
        return a;
    }

    public static void b(yb4 yb4Var) {
        if (m71.H(3)) {
            Log.d("FragmentManager", "StrictMode violation in ".concat(yb4Var.a.getClass().getName()), yb4Var);
        }
    }

    public static final void c(w61 w61Var, String str) {
        str.getClass();
        b(new s71(w61Var, "Attempting to reuse fragment " + w61Var + " with previous ID " + str));
        a(w61Var).getClass();
    }
}
