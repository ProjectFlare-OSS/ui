package defpackage;

import android.app.Activity;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ki {
    public static OnBackInvokedDispatcher a(Activity activity) {
        return activity.getOnBackInvokedDispatcher();
    }

    public static OnBackInvokedCallback b(Object obj, qi qiVar) {
        Objects.requireNonNull(qiVar);
        ji jiVar = new ji(0, qiVar);
        o3.m(obj).registerOnBackInvokedCallback(1000000, jiVar);
        return jiVar;
    }

    public static void c(Object obj, Object obj2) {
        o3.m(obj).unregisterOnBackInvokedCallback(o3.h(obj2));
    }
}
