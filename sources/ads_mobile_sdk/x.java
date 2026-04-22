package ads_mobile_sdk;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import defpackage.as4;
import defpackage.ir4;
import defpackage.mk5;
import defpackage.mr4;
import defpackage.ow;
import defpackage.sp3;
import defpackage.y44;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class x extends lz0 implements Application.ActivityLifecycleCallbacks {
    public final Application c;
    public final WeakReference d;
    public final defpackage.kf0 e;
    public final cm0 f;
    public final mr4 g;
    public final LinkedHashSet h;
    public r i;
    public Activity j;
    public boolean k;
    public defpackage.ep1 l;
    public boolean m;
    public boolean n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(Context context, Application application, WeakReference weakReference, defpackage.kf0 kf0Var, cm0 cm0Var, mr4 mr4Var) {
        super(iq0.CUI_NAME_SDKINIT_ACTIVITY_TRACKER, 2);
        context.getClass();
        application.getClass();
        weakReference.getClass();
        kf0Var.getClass();
        cm0Var.getClass();
        mr4Var.getClass();
        this.c = application;
        this.d = weakReference;
        this.e = kf0Var;
        this.f = cm0Var;
        this.g = mr4Var;
        this.h = new LinkedHashSet();
        this.i = r.NONE;
        this.n = ow.c(context);
    }

    public final void a(Activity activity, r rVar) {
        activity.getClass();
        rVar.getClass();
        synchronized (this) {
            try {
                if (activity.equals(this.j)) {
                    this.i = rVar;
                } else {
                    if (rVar.a < this.i.a) {
                        return;
                    }
                    this.j = activity;
                    this.i = rVar;
                }
                if (rVar == r.RESUMED) {
                    this.k = false;
                    if (c()) {
                        fp0.b("App is now foregrounded", null);
                        this.n = false;
                        defpackage.ep1 ep1Var = this.l;
                        if (ep1Var != null) {
                            ep1Var.c(null);
                        }
                        this.l = null;
                        this.m = true;
                        int i = defpackage.es0.d;
                        this.g.getClass();
                        long jH = as4.H(SystemClock.elapsedRealtime(), defpackage.gs0.MILLISECONDS);
                        for (ir4 ir4Var : this.h) {
                            defpackage.kf0 kf0Var = this.e;
                            t tVar = new t(ir4Var, jH, null);
                            defpackage.zv0 zv0Var = defpackage.zv0.a;
                            kf0Var.getClass();
                            mk5.T(kf0Var, zv0Var, new q33(tVar, null), 2);
                        }
                    }
                } else if (rVar == r.STOPPED) {
                    this.k = true;
                    defpackage.kf0 kf0Var2 = this.e;
                    v vVar = new v(this, null);
                    defpackage.zv0 zv0Var2 = defpackage.zv0.a;
                    kf0Var2.getClass();
                    this.l = mk5.T(kf0Var2, zv0Var2, new q33(vVar, null), 2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Activity b() {
        Activity activity;
        synchronized (this) {
            activity = this.j;
        }
        return activity;
    }

    public final boolean c() {
        boolean z;
        synchronized (this) {
            z = this.n;
        }
        return z;
    }

    @Override // ads_mobile_sdk.lz0
    public final Object e(defpackage.ee0 ee0Var) {
        return a(this);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        a(activity, r.CREATED);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        activity.getClass();
        synchronized (this) {
            if (activity.equals(this.j)) {
                this.j = null;
                this.i = r.NONE;
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        activity.getClass();
        a(activity, r.PAUSED);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        activity.getClass();
        a(activity, r.RESUMED);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        activity.getClass();
        bundle.getClass();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        activity.getClass();
        a(activity, r.STARTED);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        activity.getClass();
        a(activity, r.STOPPED);
    }

    public static op0 a(x xVar) {
        synchronized (xVar) {
            Context context = (Context) xVar.d.get();
            if (context != null && (context instanceof Activity)) {
                xVar.j = (Activity) context;
                xVar.i = r.INITIAL;
            }
        }
        xVar.c.registerActivityLifecycleCallbacks(xVar);
        boolean zC = xVar.c();
        sp3 sp3Var = fp0.a;
        fp0.b("App is initially ".concat(zC ? "backgrounded" : "foregrounded"), null);
        int i = defpackage.es0.d;
        xVar.g.getClass();
        long jH = as4.H(SystemClock.elapsedRealtime(), defpackage.gs0.MILLISECONDS);
        Iterator it = xVar.h.iterator();
        while (it.hasNext()) {
            r33.a(xVar.e, new w(zC, (ir4) it.next(), jH, null));
        }
        return new op0(y44.a);
    }
}
