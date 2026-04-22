package defpackage;

import android.app.Activity;
import android.app.FragmentManager;
import android.os.Build;
import defpackage.q53;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class o53 {
    /* JADX WARN: Multi-variable type inference failed */
    public static void a(Activity activity, rv1 rv1Var) {
        rv1Var.getClass();
        if (activity instanceof bw1) {
            tv1 lifecycle = ((bw1) activity).getLifecycle();
            if (lifecycle instanceof dw1) {
                ((dw1) lifecycle).e(rv1Var);
            }
        }
    }

    public static void b(Activity activity) {
        if (Build.VERSION.SDK_INT >= 29) {
            q53.a.Companion.getClass();
            activity.registerActivityLifecycleCallbacks(new q53.a());
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        if (fragmentManager.findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag") == null) {
            fragmentManager.beginTransaction().add(new q53(), "androidx.lifecycle.LifecycleDispatcher.report_fragment_tag").commit();
            fragmentManager.executePendingTransactions();
        }
    }
}
