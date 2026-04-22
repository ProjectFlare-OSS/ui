package defpackage;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class uv1 {
    public final zv1 a;

    public uv1(zv1 zv1Var) {
        this.a = zv1Var;
    }

    public static zv1 b(Activity activity) {
        j25 j25Var;
        f95 f95Var;
        n95.k(activity, "Activity must not be null");
        if (!(activity instanceof z61)) {
            WeakHashMap weakHashMap = j25.b;
            WeakReference weakReference = (WeakReference) weakHashMap.get(activity);
            if (weakReference != null && (j25Var = (j25) weakReference.get()) != null) {
                return j25Var;
            }
            try {
                j25 j25Var2 = (j25) activity.getFragmentManager().findFragmentByTag("LifecycleFragmentImpl");
                if (j25Var2 == null || j25Var2.isRemoving()) {
                    j25Var2 = new j25();
                    activity.getFragmentManager().beginTransaction().add(j25Var2, "LifecycleFragmentImpl").commitAllowingStateLoss();
                }
                weakHashMap.put(activity, new WeakReference(j25Var2));
                return j25Var2;
            } catch (ClassCastException e) {
                throw new IllegalStateException("Fragment with tag LifecycleFragmentImpl is not a LifecycleFragmentImpl", e);
            }
        }
        z61 z61Var = (z61) activity;
        WeakHashMap weakHashMap2 = f95.W;
        n71 n71VarM = z61Var.m();
        WeakHashMap weakHashMap3 = f95.W;
        WeakReference weakReference2 = (WeakReference) weakHashMap3.get(z61Var);
        if (weakReference2 != null && (f95Var = (f95) weakReference2.get()) != null) {
            return f95Var;
        }
        try {
            f95 f95Var2 = (f95) n71VarM.C("SLifecycleFragmentImpl");
            if (f95Var2 == null || f95Var2.l) {
                f95Var2 = new f95();
                rp rpVar = new rp(n71VarM);
                rpVar.f(0, f95Var2, "SLifecycleFragmentImpl", 1);
                rpVar.d(true);
            }
            weakHashMap3.put(z61Var, new WeakReference(f95Var2));
            return f95Var2;
        } catch (ClassCastException e2) {
            throw new IllegalStateException("Fragment with tag SLifecycleFragmentImpl is not a SupportLifecycleFragmentImpl", e2);
        }
    }

    public final Activity a() {
        Activity activityF = this.a.f();
        n95.j(activityF);
        return activityF;
    }

    public void c(int i, int i2, Intent intent) {
    }

    public void d(Bundle bundle) {
    }

    public void e() {
    }

    public void f(Bundle bundle) {
    }

    public void g() {
    }

    public abstract void h();
}
