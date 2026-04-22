package defpackage;

import android.util.Log;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class kp3 {
    public int a;
    public int b;
    public final w61 c;
    public final ArrayList d;
    public final HashSet e;
    public boolean f;
    public boolean g;
    public final w71 h;

    public kp3(int i, int i2, w71 w71Var, uz uzVar) {
        w61 w61Var = w71Var.c;
        this.d = new ArrayList();
        this.e = new HashSet();
        this.f = false;
        this.g = false;
        this.a = i;
        this.b = i2;
        this.c = w61Var;
        uzVar.a(new s42(21, this));
        this.h = w71Var;
    }

    public final void a() {
        HashSet hashSet = this.e;
        if (this.f) {
            return;
        }
        this.f = true;
        if (hashSet.isEmpty()) {
            b();
            return;
        }
        ArrayList arrayList = new ArrayList(hashSet);
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            uz uzVar = (uz) obj;
            synchronized (uzVar) {
                try {
                    if (!uzVar.a) {
                        uzVar.a = true;
                        uzVar.c = true;
                        tz tzVar = uzVar.b;
                        if (tzVar != null) {
                            try {
                                tzVar.onCancel();
                            } catch (Throwable th) {
                                synchronized (uzVar) {
                                    uzVar.c = false;
                                    uzVar.notifyAll();
                                    throw th;
                                }
                            }
                        }
                        synchronized (uzVar) {
                            uzVar.c = false;
                            uzVar.notifyAll();
                        }
                    }
                } finally {
                }
            }
        }
    }

    public final void b() {
        if (!this.g) {
            if (m71.H(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: " + this + " has called complete.");
            }
            this.g = true;
            ArrayList arrayList = this.d;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((Runnable) obj).run();
            }
        }
        this.h.k();
    }

    public final void c(int i, int i2) {
        int iQ = nm4.q(i2);
        w61 w61Var = this.c;
        if (iQ == 0) {
            if (this.a != 1) {
                if (m71.H(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: For fragment " + w61Var + " mFinalState = " + s82.B(this.a) + " -> " + s82.B(i) + ". ");
                }
                this.a = i;
                return;
            }
            return;
        }
        if (iQ == 1) {
            if (this.a == 1) {
                if (m71.H(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: For fragment " + w61Var + " mFinalState = REMOVED -> VISIBLE. mLifecycleImpact = " + s82.A(this.b) + " to ADDING.");
                }
                this.a = 2;
                this.b = 2;
                return;
            }
            return;
        }
        if (iQ != 2) {
            return;
        }
        if (m71.H(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: For fragment " + w61Var + " mFinalState = " + s82.B(this.a) + " -> REMOVED. mLifecycleImpact  = " + s82.A(this.b) + " to REMOVING.");
        }
        this.a = 1;
        this.b = 3;
    }

    public final void d() {
        int i = this.b;
        w71 w71Var = this.h;
        if (i != 2) {
            if (i == 3) {
                w61 w61Var = w71Var.c;
                View viewY = w61Var.Y();
                if (m71.H(2)) {
                    Log.v("FragmentManager", "Clearing focus " + viewY.findFocus() + " on view " + viewY + " for Fragment " + w61Var);
                }
                viewY.clearFocus();
                return;
            }
            return;
        }
        w61 w61Var2 = w71Var.c;
        View viewFindFocus = w61Var2.E.findFocus();
        if (viewFindFocus != null) {
            w61Var2.n().k = viewFindFocus;
            if (m71.H(2)) {
                Log.v("FragmentManager", "requestFocus: Saved focused view " + viewFindFocus + " for Fragment " + w61Var2);
            }
        }
        View viewY2 = this.c.Y();
        if (viewY2.getParent() == null) {
            w71Var.b();
            viewY2.setAlpha(0.0f);
        }
        if (viewY2.getAlpha() == 0.0f && viewY2.getVisibility() == 0) {
            viewY2.setVisibility(4);
        }
        u61 u61Var = w61Var2.H;
        viewY2.setAlpha(u61Var == null ? 1.0f : u61Var.j);
    }

    public final String toString() {
        return "Operation {" + Integer.toHexString(System.identityHashCode(this)) + "} {mFinalState = " + s82.B(this.a) + "} {mLifecycleImpact = " + s82.A(this.b) + "} {mFragment = " + this.c + "}";
    }
}
