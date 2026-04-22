package defpackage;

import android.window.OnBackInvokedDispatcher;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ii2 {
    public final Runnable a;
    public final aw3 b = new aw3(new b7(6, this));

    public ii2(Runnable runnable) {
        this.a = runnable;
    }

    public final void a(bw1 bw1Var, ei2 ei2Var) {
        bw1Var.getClass();
        ei2Var.getClass();
        tv1 lifecycle = bw1Var.getLifecycle();
        if (((dw1) lifecycle).d == sv1.a) {
            return;
        }
        di2 di2VarCreateNavigationEventHandler$activity = ei2Var.createNavigationEventHandler$activity(new fi2(bw1Var, ei2Var));
        di2VarCreateNavigationEventHandler$activity.b(false);
        o14 o14Var = b().c;
        o14Var.getClass();
        if (((LinkedHashSet) o14Var.d).add(di2VarCreateNavigationEventHandler$activity)) {
            ee2 ee2Var = (ee2) o14Var.c;
            ee2Var.getClass();
            if (di2VarCreateNavigationEventHandler$activity.e != null) {
                m23.p(di2VarCreateNavigationEventHandler$activity, "' is already registered with a dispatcher", "Handler '");
                return;
            } else {
                ee2Var.e.addFirst(di2VarCreateNavigationEventHandler$activity);
                di2VarCreateNavigationEventHandler$activity.e = o14Var;
                ee2Var.b();
            }
        }
        hi2 hi2Var = new hi2(di2VarCreateNavigationEventHandler$activity, this, lifecycle);
        lifecycle.a(hi2Var);
        ei2Var.addCloseable$activity(hi2Var);
    }

    public final gi2 b() {
        return (gi2) this.b.getValue();
    }

    public final void c() {
        b().a();
    }

    public final void d(OnBackInvokedDispatcher onBackInvokedDispatcher) {
        b().c.f(new bi2(onBackInvokedDispatcher, 0), 1);
        b().c.f(new bi2(onBackInvokedDispatcher, 1000000), 0);
    }
}
