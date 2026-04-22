package defpackage;

import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class mx2 extends xv0 {
    final /* synthetic */ nx2 this$0;

    /* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
    public static final class a extends xv0 {
        final /* synthetic */ nx2 this$0;

        public a(nx2 nx2Var) {
            this.this$0 = nx2Var;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(Activity activity) {
            activity.getClass();
            this.this$0.a();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(Activity activity) {
            activity.getClass();
            nx2 nx2Var = this.this$0;
            int i = nx2Var.a + 1;
            nx2Var.a = i;
            if (i == 1 && nx2Var.d) {
                nx2Var.f.e(rv1.ON_START);
                nx2Var.d = false;
            }
        }
    }

    public mx2(nx2 nx2Var) {
        this.this$0 = nx2Var;
    }

    @Override // defpackage.xv0, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        if (Build.VERSION.SDK_INT < 29) {
            int i = q53.b;
            Fragment fragmentFindFragmentByTag = activity.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag");
            fragmentFindFragmentByTag.getClass();
            ((q53) fragmentFindFragmentByTag).a = this.this$0.h;
        }
    }

    @Override // defpackage.xv0, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        activity.getClass();
        nx2 nx2Var = this.this$0;
        int i = nx2Var.b - 1;
        nx2Var.b = i;
        if (i == 0) {
            Handler handler = nx2Var.e;
            handler.getClass();
            handler.postDelayed(nx2Var.g, 700L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        wk.m(activity, new a(this.this$0));
    }

    @Override // defpackage.xv0, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        activity.getClass();
        nx2 nx2Var = this.this$0;
        int i = nx2Var.a - 1;
        nx2Var.a = i;
        if (i == 0 && nx2Var.c) {
            nx2Var.f.e(rv1.ON_STOP);
            nx2Var.d = true;
        }
    }
}
