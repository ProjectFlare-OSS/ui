package defpackage;

import android.app.Activity;
import android.app.Application;
import android.app.Dialog;
import android.os.Bundle;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class g55 implements Application.ActivityLifecycleCallbacks {
    public final Activity a;
    public final /* synthetic */ o55 b;

    public g55(o55 o55Var, Activity activity) {
        Objects.requireNonNull(o55Var);
        this.b = o55Var;
        this.a = activity;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        o55 o55Var = this.b;
        Dialog dialog = o55Var.g;
        AtomicReference atomicReference = o55Var.l;
        if (dialog == null || !o55Var.m) {
            return;
        }
        dialog.setOwnerActivity(activity);
        o65 o65Var = o55Var.b;
        if (o65Var != null) {
            o65Var.a = activity;
        }
        g55 g55Var = (g55) atomicReference.getAndSet(null);
        if (g55Var != null) {
            g55Var.b.a.unregisterActivityLifecycleCallbacks(g55Var);
            g55 g55Var2 = new g55(o55Var, activity);
            o55Var.a.registerActivityLifecycleCallbacks(g55Var2);
            atomicReference.set(g55Var2);
        }
        Dialog dialog2 = o55Var.g;
        if (dialog2 != null) {
            dialog2.show();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        Dialog dialog;
        if (activity != this.a) {
            return;
        }
        boolean zIsChangingConfigurations = activity.isChangingConfigurations();
        o55 o55Var = this.b;
        if (zIsChangingConfigurations && o55Var.m && (dialog = o55Var.g) != null) {
            dialog.dismiss();
            return;
        }
        td5 td5Var = new td5(3, "Activity is destroyed.");
        Dialog dialog2 = o55Var.g;
        if (dialog2 != null) {
            dialog2.dismiss();
            o55Var.g = null;
        }
        o55Var.b.a = null;
        g55 g55Var = (g55) o55Var.l.getAndSet(null);
        if (g55Var != null) {
            g55Var.b.a.unregisterActivityLifecycleCallbacks(g55Var);
        }
        gc0 gc0Var = (gc0) o55Var.k.getAndSet(null);
        if (gc0Var == null) {
            return;
        }
        o55Var.c(td5Var);
        gc0Var.a(td5Var.a());
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }
}
