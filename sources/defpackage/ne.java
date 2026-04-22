package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityManager;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import com.google.android.material.behavior.HideViewOnScrollBehavior;
import com.tombayley.volumepanel.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ne implements View.OnAttachStateChangeListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ne(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    private final void a(View view) {
    }

    private final void b(View view) {
    }

    private final void c(View view) {
    }

    private final void d(View view) {
    }

    private final void e(View view) {
    }

    private final void f(View view) {
    }

    private final void g(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        t62 t62Var;
        l35 l35Var;
        s62 s62Var;
        switch (this.a) {
            case 0:
                oe oeVar = (oe) this.b;
                Context context = view.getContext();
                if (oeVar.a) {
                    return;
                }
                context.getApplicationContext().registerComponentCallbacks((me) oeVar.e);
                oeVar.a = true;
                return;
            case 1:
                return;
            case 2:
                rw0 rw0Var = (rw0) this.b;
                AccessibilityManager accessibilityManager = rw0Var.t;
                if (rw0Var.u == null || accessibilityManager == null || !rw0Var.isAttachedToWindow()) {
                    return;
                }
                accessibilityManager.addTouchExplorationStateChangeListener(rw0Var.u);
                return;
            case 3:
                View view2 = (View) this.b;
                view2.removeOnAttachStateChangeListener(this);
                WeakHashMap weakHashMap = s94.a;
                h94.c(view2);
                return;
            case 4:
            case 5:
                return;
            case 6:
                view.getClass();
                mj2 mj2Var = (mj2) this.b;
                s42 s42Var = mj2Var.k;
                s62 s62Var2 = mj2Var.j;
                gj2 gj2Var = mj2Var.l;
                s42Var.getClass();
                s62Var2.getClass();
                gj2Var.getClass();
                y62 y62Var = (y62) s42Var.b;
                ArrayList arrayList = y62Var.b;
                y62.a();
                ArrayList arrayList2 = y62Var.b;
                int size = arrayList2.size();
                int i = 0;
                int i2 = 0;
                while (true) {
                    if (i2 >= size) {
                        i2 = -1;
                    } else if (((t62) arrayList2.get(i2)).b != gj2Var) {
                        i2++;
                    }
                }
                if (i2 < 0) {
                    t62Var = new t62(y62Var, gj2Var);
                    arrayList.add(t62Var);
                } else {
                    t62Var = (t62) arrayList.get(i2);
                }
                t62Var.getClass();
                SystemClock.elapsedRealtime();
                s62 s62Var3 = t62Var.c;
                s62Var3.a();
                s62Var2.a();
                if (!s62Var3.b.containsAll(s62Var2.b)) {
                    s62 s62Var4 = t62Var.c;
                    if (s62Var4 == null) {
                        xw.l("selector must not be null");
                        return;
                    }
                    s62Var4.a();
                    ArrayList<String> arrayList3 = !s62Var4.b.isEmpty() ? new ArrayList<>(s62Var4.b) : null;
                    ArrayList arrayListB = s62Var2.b();
                    if (!arrayListB.isEmpty()) {
                        int size2 = arrayListB.size();
                        while (i < size2) {
                            Object obj = arrayListB.get(i);
                            i++;
                            String str = (String) obj;
                            if (str == null) {
                                xw.l("category must not be null");
                                return;
                            }
                            if (arrayList3 == null) {
                                arrayList3 = new ArrayList<>();
                            }
                            if (!arrayList3.contains(str)) {
                                arrayList3.add(str);
                            }
                        }
                    }
                    if (arrayList3 == null) {
                        s62Var = s62.c;
                    } else {
                        Bundle bundle = new Bundle();
                        bundle.putStringArrayList("controlCategories", arrayList3);
                        s62Var = new s62(bundle, arrayList3);
                    }
                    t62Var.c = s62Var;
                    y62.b().i();
                }
                ku kuVar = mj2Var.d;
                lj2 lj2Var = mj2Var.G;
                kuVar.getClass();
                lj2Var.getClass();
                ju juVar = kuVar.c;
                juVar.obtainMessage(3, lj2Var).sendToTarget();
                juVar.sendEmptyMessage(2);
                o14 o14Var = mj2Var.c;
                if (o14Var == null || (l35Var = (l35) o14Var.d) == null) {
                    return;
                }
                ej2 ej2Var = mj2Var.h;
                synchronized (((ArrayList) l35Var.e)) {
                    ((ArrayList) l35Var.e).add(ej2Var);
                }
                return;
            case 7:
            case 8:
            default:
                return;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        AccessibilityManager accessibilityManager;
        AccessibilityManager accessibilityManager2;
        AccessibilityManager accessibilityManager3;
        l35 l35Var;
        boolean z = false;
        switch (this.a) {
            case 0:
                oe oeVar = (oe) this.b;
                Context context = view.getContext();
                if (oeVar.a) {
                    context.getApplicationContext().unregisterComponentCallbacks((me) oeVar.e);
                    oeVar.a = false;
                    return;
                }
                return;
            case 1:
                i00 i00Var = (i00) this.b;
                ViewTreeObserver viewTreeObserver = i00Var.y;
                if (viewTreeObserver != null) {
                    if (!viewTreeObserver.isAlive()) {
                        i00Var.y = view.getViewTreeObserver();
                    }
                    i00Var.y.removeGlobalOnLayoutListener(i00Var.j);
                }
                view.removeOnAttachStateChangeListener(this);
                return;
            case 2:
                rw0 rw0Var = (rw0) this.b;
                AccessibilityManager.TouchExplorationStateChangeListener touchExplorationStateChangeListener = rw0Var.u;
                if (touchExplorationStateChangeListener == null || (accessibilityManager = rw0Var.t) == null) {
                    return;
                }
                accessibilityManager.removeTouchExplorationStateChangeListener(touchExplorationStateChangeListener);
                return;
            case 3:
                return;
            case 4:
                HideBottomViewOnScrollBehavior hideBottomViewOnScrollBehavior = (HideBottomViewOnScrollBehavior) this.b;
                bf1 bf1Var = hideBottomViewOnScrollBehavior.h;
                if (bf1Var == null || (accessibilityManager2 = hideBottomViewOnScrollBehavior.g) == null) {
                    return;
                }
                accessibilityManager2.removeTouchExplorationStateChangeListener(bf1Var);
                hideBottomViewOnScrollBehavior.h = null;
                return;
            case 5:
                HideViewOnScrollBehavior hideViewOnScrollBehavior = (HideViewOnScrollBehavior) this.b;
                bf1 bf1Var2 = hideViewOnScrollBehavior.c;
                if (bf1Var2 == null || (accessibilityManager3 = hideViewOnScrollBehavior.b) == null) {
                    return;
                }
                accessibilityManager3.removeTouchExplorationStateChangeListener(bf1Var2);
                hideViewOnScrollBehavior.c = null;
                return;
            case 6:
                view.getClass();
                mj2 mj2Var = (mj2) this.b;
                mj2Var.getClass();
                mj2Var.k.r(mj2Var.l);
                ku kuVar = mj2Var.d;
                lj2 lj2Var = mj2Var.G;
                kuVar.getClass();
                lj2Var.getClass();
                kuVar.c.obtainMessage(4, lj2Var).sendToTarget();
                o14 o14Var = mj2Var.c;
                if (o14Var == null || (l35Var = (l35) o14Var.d) == null) {
                    return;
                }
                ej2 ej2Var = mj2Var.h;
                synchronized (((ArrayList) l35Var.e)) {
                    ((ArrayList) l35Var.e).remove(ej2Var);
                }
                return;
            case 7:
                pq3 pq3Var = (pq3) this.b;
                ViewTreeObserver viewTreeObserver2 = pq3Var.p;
                if (viewTreeObserver2 != null) {
                    if (!viewTreeObserver2.isAlive()) {
                        pq3Var.p = view.getViewTreeObserver();
                    }
                    pq3Var.p.removeGlobalOnLayoutListener(pq3Var.j);
                }
                view.removeOnAttachStateChangeListener(this);
                return;
            case 8:
                i0 i0Var = (i0) this.b;
                ViewParent parent = i0Var.getParent();
                Iterator it = (parent == null ? fw0.a : new i01(new b7(12, parent), oa4.a, 1)).iterator();
                while (true) {
                    if (it.hasNext()) {
                        Object obj = (ViewParent) it.next();
                        if (obj instanceof View) {
                            View view2 = (View) obj;
                            view2.getClass();
                            Object tag = view2.getTag(R.id.is_pooling_container_tag);
                            Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
                            if (bool != null ? bool.booleanValue() : false) {
                                z = true;
                            }
                        }
                    }
                }
                if (z) {
                    return;
                }
                i0Var.c();
                return;
            default:
                view.removeOnAttachStateChangeListener(this);
                ((nq3) this.b).c(null);
                return;
        }
    }
}
