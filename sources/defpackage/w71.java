package defpackage;

import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentContainerView;
import com.tombayley.volumepanel.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class w71 {
    public final xg0 a;
    public final o14 b;
    public final w61 c;
    public boolean d = false;
    public int e = -1;

    public w71(xg0 xg0Var, o14 o14Var, ClassLoader classLoader, h71 h71Var, t71 t71Var) {
        this.a = xg0Var;
        this.b = o14Var;
        w61 w61VarA = h71Var.a(t71Var.a);
        Bundle bundle = t71Var.j;
        if (bundle != null) {
            bundle.setClassLoader(classLoader);
        }
        w61VarA.a0(bundle);
        w61VarA.e = t71Var.b;
        w61VarA.m = t71Var.c;
        w61VarA.o = true;
        w61VarA.v = t71Var.d;
        w61VarA.w = t71Var.e;
        w61VarA.x = t71Var.f;
        w61VarA.A = t71Var.g;
        w61VarA.l = t71Var.h;
        w61VarA.z = t71Var.i;
        w61VarA.y = t71Var.k;
        w61VarA.M = sv1.values()[t71Var.l];
        Bundle bundle2 = t71Var.m;
        if (bundle2 != null) {
            w61VarA.b = bundle2;
        } else {
            w61VarA.b = new Bundle();
        }
        this.c = w61VarA;
        if (m71.H(2)) {
            Log.v("FragmentManager", "Instantiated fragment " + w61VarA);
        }
    }

    public final void a() {
        boolean zH = m71.H(3);
        w61 w61Var = this.c;
        if (zH) {
            Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + w61Var);
        }
        Bundle bundle = w61Var.b;
        w61Var.t.O();
        w61Var.a = 3;
        w61Var.C = false;
        w61Var.C();
        if (!w61Var.C) {
            throw new hu3(nm4.i("Fragment ", w61Var, " did not call through to super.onActivityCreated()"));
        }
        if (m71.H(3)) {
            Log.d("FragmentManager", "moveto RESTORE_VIEW_STATE: " + w61Var);
        }
        View view = w61Var.E;
        if (view != null) {
            Bundle bundle2 = w61Var.b;
            SparseArray<Parcelable> sparseArray = w61Var.c;
            if (sparseArray != null) {
                view.restoreHierarchyState(sparseArray);
                w61Var.c = null;
            }
            if (w61Var.E != null) {
                w61Var.O.d.t(w61Var.d);
                w61Var.d = null;
            }
            w61Var.C = false;
            w61Var.T(bundle2);
            if (!w61Var.C) {
                throw new hu3(nm4.i("Fragment ", w61Var, " did not call through to super.onViewStateRestored()"));
            }
            if (w61Var.E != null) {
                w61Var.O.a(rv1.ON_CREATE);
            }
        }
        w61Var.b = null;
        n71 n71Var = w61Var.t;
        n71Var.E = false;
        n71Var.F = false;
        n71Var.L.g = false;
        n71Var.t(4);
        this.a.n(false);
    }

    public final void b() {
        View view;
        View view2;
        ArrayList arrayList = (ArrayList) this.b.b;
        w61 w61Var = this.c;
        ViewGroup viewGroup = w61Var.D;
        int iIndexOfChild = -1;
        if (viewGroup != null) {
            int iIndexOf = arrayList.indexOf(w61Var);
            int i = iIndexOf - 1;
            while (true) {
                if (i < 0) {
                    while (true) {
                        iIndexOf++;
                        if (iIndexOf >= arrayList.size()) {
                            break;
                        }
                        w61 w61Var2 = (w61) arrayList.get(iIndexOf);
                        if (w61Var2.D == viewGroup && (view = w61Var2.E) != null) {
                            iIndexOfChild = viewGroup.indexOfChild(view);
                            break;
                        }
                    }
                } else {
                    w61 w61Var3 = (w61) arrayList.get(i);
                    if (w61Var3.D == viewGroup && (view2 = w61Var3.E) != null) {
                        iIndexOfChild = viewGroup.indexOfChild(view2) + 1;
                        break;
                    }
                    i--;
                }
            }
        }
        w61Var.D.addView(w61Var.E, iIndexOfChild);
    }

    public final void c() {
        boolean zH = m71.H(3);
        w61 w61Var = this.c;
        if (zH) {
            Log.d("FragmentManager", "moveto ATTACHED: " + w61Var);
        }
        w61 w61Var2 = w61Var.g;
        w71 w71Var = null;
        o14 o14Var = this.b;
        if (w61Var2 != null) {
            w71 w71Var2 = (w71) ((HashMap) o14Var.c).get(w61Var2.e);
            if (w71Var2 == null) {
                StringBuilder sb = new StringBuilder("Fragment ");
                sb.append(w61Var);
                w61 w61Var3 = w61Var.g;
                sb.append(" declared target fragment ");
                sb.append(w61Var3);
                sb.append(" that does not belong to this FragmentManager!");
                throw new IllegalStateException(sb.toString());
            }
            w61Var.h = w61Var.g.e;
            w61Var.g = null;
            w71Var = w71Var2;
        } else {
            String str = w61Var.h;
            if (str != null && (w71Var = (w71) ((HashMap) o14Var.c).get(str)) == null) {
                StringBuilder sb2 = new StringBuilder("Fragment ");
                sb2.append(w61Var);
                sb2.append(" declared target fragment ");
                xw.p(pk4.p(sb2, w61Var.h, " that does not belong to this FragmentManager!"));
                return;
            }
        }
        if (w71Var != null) {
            w71Var.k();
        }
        m71 m71Var = w61Var.r;
        w61Var.s = m71Var.t;
        w61Var.u = m71Var.v;
        xg0 xg0Var = this.a;
        xg0Var.u(false);
        ArrayList arrayList = w61Var.S;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((s61) obj).a();
        }
        arrayList.clear();
        w61Var.t.b(w61Var.s, w61Var.l(), w61Var);
        w61Var.a = 0;
        w61Var.C = false;
        w61Var.E(w61Var.s.g);
        if (!w61Var.C) {
            throw new hu3(nm4.i("Fragment ", w61Var, " did not call through to super.onAttach()"));
        }
        Iterator it = w61Var.r.m.iterator();
        while (it.hasNext()) {
            ((r71) it.next()).a();
        }
        n71 n71Var = w61Var.t;
        n71Var.E = false;
        n71Var.F = false;
        n71Var.L.g = false;
        n71Var.t(0);
        xg0Var.o(false);
    }

    public final int d() {
        kp3 kp3Var;
        w61 w61Var = this.c;
        if (w61Var.r == null) {
            return w61Var.a;
        }
        int iMin = this.e;
        int iOrdinal = w61Var.M.ordinal();
        int i = 0;
        if (iOrdinal == 1) {
            iMin = Math.min(iMin, 0);
        } else if (iOrdinal == 2) {
            iMin = Math.min(iMin, 1);
        } else if (iOrdinal == 3) {
            iMin = Math.min(iMin, 5);
        } else if (iOrdinal != 4) {
            iMin = Math.min(iMin, -1);
        }
        if (w61Var.m) {
            boolean z = w61Var.n;
            int i2 = this.e;
            if (z) {
                iMin = Math.max(i2, 2);
                View view = w61Var.E;
                if (view != null && view.getParent() == null) {
                    iMin = Math.min(iMin, 2);
                }
            } else {
                iMin = i2 < 4 ? Math.min(iMin, w61Var.a) : Math.min(iMin, 1);
            }
        }
        if (!w61Var.k) {
            iMin = Math.min(iMin, 1);
        }
        ViewGroup viewGroup = w61Var.D;
        if (viewGroup != null) {
            tm0 tm0VarF = tm0.f(viewGroup, w61Var.t().F());
            kp3 kp3VarD = tm0VarF.d(w61Var);
            int i3 = kp3VarD != null ? kp3VarD.b : 0;
            ArrayList arrayList = tm0VarF.c;
            int size = arrayList.size();
            while (true) {
                if (i >= size) {
                    kp3Var = null;
                    break;
                }
                Object obj = arrayList.get(i);
                i++;
                kp3Var = (kp3) obj;
                w61 w61Var2 = kp3Var.c;
                w61Var2.getClass();
                if (w61Var2 == w61Var && !kp3Var.f) {
                    break;
                }
            }
            i = (kp3Var == null || !(i3 == 0 || i3 == 1)) ? i3 : kp3Var.b;
        }
        if (i == 2) {
            iMin = Math.min(iMin, 6);
        } else if (i == 3) {
            iMin = Math.max(iMin, 3);
        } else if (w61Var.l) {
            iMin = w61Var.B() ? Math.min(iMin, 1) : Math.min(iMin, -1);
        }
        if (w61Var.F && w61Var.a < 5) {
            iMin = Math.min(iMin, 4);
        }
        if (m71.H(2)) {
            Log.v("FragmentManager", "computeExpectedState() of " + iMin + " for " + w61Var);
        }
        return iMin;
    }

    public final void e() {
        Parcelable parcelable;
        int i = 3;
        boolean zH = m71.H(3);
        w61 w61Var = this.c;
        if (zH) {
            Log.d("FragmentManager", "moveto CREATED: " + w61Var);
        }
        boolean z = w61Var.K;
        Bundle bundle = w61Var.b;
        if (z) {
            if (bundle != null && (parcelable = bundle.getParcelable("android:support:fragments")) != null) {
                w61Var.t.U(parcelable);
                n71 n71Var = w61Var.t;
                n71Var.E = false;
                n71Var.F = false;
                n71Var.L.g = false;
                n71Var.t(1);
            }
            w61Var.a = 1;
            return;
        }
        xg0 xg0Var = this.a;
        xg0Var.v(false);
        Bundle bundle2 = w61Var.b;
        w61Var.t.O();
        w61Var.a = 1;
        w61Var.C = false;
        w61Var.N.a(new e23(i, w61Var));
        w61Var.R.t(bundle2);
        w61Var.F(bundle2);
        w61Var.K = true;
        if (!w61Var.C) {
            throw new hu3(nm4.i("Fragment ", w61Var, " did not call through to super.onCreate()"));
        }
        w61Var.N.e(rv1.ON_CREATE);
        xg0Var.q(false);
    }

    public final void f() {
        String resourceName;
        w61 w61Var = this.c;
        if (w61Var.m) {
            return;
        }
        int i = 3;
        if (m71.H(3)) {
            Log.d("FragmentManager", "moveto CREATE_VIEW: " + w61Var);
        }
        LayoutInflater layoutInflaterK = w61Var.K(w61Var.b);
        w61Var.J = layoutInflaterK;
        ViewGroup viewGroup = w61Var.D;
        if (viewGroup == null) {
            int i2 = w61Var.w;
            if (i2 == 0) {
                viewGroup = null;
            } else {
                if (i2 == -1) {
                    xw.l(nm4.i("Cannot create fragment ", w61Var, " for a container view with no id"));
                    return;
                }
                viewGroup = (ViewGroup) w61Var.r.u.G(i2);
                if (viewGroup == null) {
                    if (!w61Var.o) {
                        try {
                            resourceName = w61Var.u().getResourceName(w61Var.w);
                        } catch (Resources.NotFoundException unused) {
                            resourceName = "unknown";
                        }
                        throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(w61Var.w) + " (" + resourceName + ") for fragment " + w61Var);
                    }
                } else if (!(viewGroup instanceof FragmentContainerView)) {
                    x71 x71Var = y71.a;
                    y71.b(new s71(w61Var, "Attempting to add fragment " + w61Var + " to container " + viewGroup + " which is not a FragmentContainerView"));
                    y71.a(w61Var).getClass();
                }
            }
        }
        w61Var.D = viewGroup;
        w61Var.U(layoutInflaterK, viewGroup, w61Var.b);
        View view = w61Var.E;
        if (view != null) {
            view.setSaveFromParentEnabled(false);
            w61Var.E.setTag(R.id.fragment_container_view_tag, w61Var);
            if (viewGroup != null) {
                b();
            }
            if (w61Var.y) {
                w61Var.E.setVisibility(8);
            }
            View view2 = w61Var.E;
            WeakHashMap weakHashMap = s94.a;
            boolean zIsAttachedToWindow = view2.isAttachedToWindow();
            View view3 = w61Var.E;
            if (zIsAttachedToWindow) {
                h94.c(view3);
            } else {
                view3.addOnAttachStateChangeListener(new ne(i, view3));
            }
            w61Var.S(w61Var.E, w61Var.b);
            w61Var.t.t(2);
            this.a.A(w61Var, w61Var.E, false);
            int visibility = w61Var.E.getVisibility();
            w61Var.n().j = w61Var.E.getAlpha();
            if (w61Var.D != null && visibility == 0) {
                View viewFindFocus = w61Var.E.findFocus();
                if (viewFindFocus != null) {
                    w61Var.n().k = viewFindFocus;
                    if (m71.H(2)) {
                        Log.v("FragmentManager", "requestFocus: Saved focused view " + viewFindFocus + " for Fragment " + w61Var);
                    }
                }
                w61Var.E.setAlpha(0.0f);
            }
        }
        w61Var.a = 2;
    }

    public final void g() {
        w61 w61VarS;
        boolean zH = m71.H(3);
        w61 w61Var = this.c;
        if (zH) {
            Log.d("FragmentManager", "movefrom CREATED: " + w61Var);
        }
        boolean zIsChangingConfigurations = true;
        int i = 0;
        boolean z = w61Var.l && !w61Var.B();
        o14 o14Var = this.b;
        if (z) {
        }
        if (!z) {
            q71 q71Var = (q71) o14Var.e;
            if (!((q71Var.b.containsKey(w61Var.e) && q71Var.e) ? q71Var.f : true)) {
                String str = w61Var.h;
                if (str != null && (w61VarS = o14Var.s(str)) != null && w61VarS.A) {
                    w61Var.g = w61VarS;
                }
                w61Var.a = 0;
                return;
            }
        }
        y61 y61Var = w61Var.s;
        if (y61Var != null) {
            zIsChangingConfigurations = ((q71) o14Var.e).f;
        } else {
            z61 z61Var = y61Var.g;
            if (z61Var != null) {
                zIsChangingConfigurations = true ^ z61Var.isChangingConfigurations();
            }
        }
        if (z || zIsChangingConfigurations) {
            ((q71) o14Var.e).c(w61Var);
        }
        w61Var.t.k();
        w61Var.N.e(rv1.ON_DESTROY);
        w61Var.a = 0;
        w61Var.C = false;
        w61Var.K = false;
        w61Var.H();
        if (!w61Var.C) {
            throw new hu3(nm4.i("Fragment ", w61Var, " did not call through to super.onDestroy()"));
        }
        this.a.r(false);
        ArrayList arrayListX = o14Var.x();
        int size = arrayListX.size();
        while (i < size) {
            Object obj = arrayListX.get(i);
            i++;
            w71 w71Var = (w71) obj;
            if (w71Var != null) {
                w61 w61Var2 = w71Var.c;
                if (w61Var.e.equals(w61Var2.h)) {
                    w61Var2.g = w61Var;
                    w61Var2.h = null;
                }
            }
        }
        String str2 = w61Var.h;
        if (str2 != null) {
            w61Var.g = o14Var.s(str2);
        }
        o14Var.E(this);
    }

    public final void h() {
        View view;
        boolean zH = m71.H(3);
        w61 w61Var = this.c;
        if (zH) {
            Log.d("FragmentManager", "movefrom CREATE_VIEW: " + w61Var);
        }
        ViewGroup viewGroup = w61Var.D;
        if (viewGroup != null && (view = w61Var.E) != null) {
            viewGroup.removeView(view);
        }
        w61Var.t.t(1);
        if (w61Var.E != null) {
            b81 b81Var = w61Var.O;
            b81Var.b();
            if (b81Var.c.d.compareTo(sv1.c) >= 0) {
                w61Var.O.a(rv1.ON_DESTROY);
            }
        }
        w61Var.a = 1;
        w61Var.C = false;
        w61Var.I();
        if (!w61Var.C) {
            throw new hu3(nm4.i("Fragment ", w61Var, " did not call through to super.onDestroyView()"));
        }
        ya4 viewModelStore = w61Var.getViewModelStore();
        viewModelStore.getClass();
        cg0 cg0Var = cg0.b;
        cg0Var.getClass();
        k24 k24Var = new k24(viewModelStore, cz1.d, cg0Var);
        u30 u30VarA = x33.a(cz1.class);
        String strB = u30VarA.b();
        if (strB == null) {
            xw.l("Local and anonymous classes can not be ViewModels");
            return;
        }
        jp3 jp3Var = ((cz1) k24Var.b(u30VarA, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strB))).b;
        int i = jp3Var.c;
        for (int i2 = 0; i2 < i; i2++) {
            ((az1) jp3Var.f(i2)).k();
        }
        w61Var.p = false;
        this.a.B(false);
        w61Var.D = null;
        w61Var.E = null;
        w61Var.O = null;
        w61Var.P.j(null);
        w61Var.n = false;
    }

    public final void i() {
        boolean zH = m71.H(3);
        w61 w61Var = this.c;
        if (zH) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + w61Var);
        }
        w61Var.a = -1;
        w61Var.C = false;
        w61Var.J();
        w61Var.J = null;
        if (!w61Var.C) {
            throw new hu3(nm4.i("Fragment ", w61Var, " did not call through to super.onDetach()"));
        }
        n71 n71Var = w61Var.t;
        if (!n71Var.G) {
            n71Var.k();
            w61Var.t = new n71();
        }
        this.a.s(false);
        w61Var.a = -1;
        w61Var.s = null;
        w61Var.u = null;
        w61Var.r = null;
        if (!w61Var.l || w61Var.B()) {
            q71 q71Var = (q71) this.b.e;
            if (!((q71Var.b.containsKey(w61Var.e) && q71Var.e) ? q71Var.f : true)) {
                return;
            }
        }
        if (m71.H(3)) {
            Log.d("FragmentManager", "initState called for fragment: " + w61Var);
        }
        w61Var.y();
    }

    public final void j() {
        w61 w61Var = this.c;
        if (w61Var.m && w61Var.n && !w61Var.p) {
            if (m71.H(3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + w61Var);
            }
            LayoutInflater layoutInflaterK = w61Var.K(w61Var.b);
            w61Var.J = layoutInflaterK;
            w61Var.U(layoutInflaterK, null, w61Var.b);
            View view = w61Var.E;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                w61Var.E.setTag(R.id.fragment_container_view_tag, w61Var);
                if (w61Var.y) {
                    w61Var.E.setVisibility(8);
                }
                w61Var.S(w61Var.E, w61Var.b);
                w61Var.t.t(2);
                this.a.A(w61Var, w61Var.E, false);
                w61Var.a = 2;
            }
        }
    }

    public final void k() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        o14 o14Var = this.b;
        boolean z = this.d;
        w61 w61Var = this.c;
        if (z) {
            if (m71.H(2)) {
                Log.v("FragmentManager", "Ignoring re-entrant call to moveToExpectedState() for " + w61Var);
                return;
            }
            return;
        }
        try {
            this.d = true;
            boolean z2 = false;
            while (true) {
                int iD = d();
                int i = w61Var.a;
                if (iD == i) {
                    if (!z2 && i == -1 && w61Var.l && !w61Var.B()) {
                        if (m71.H(3)) {
                            Log.d("FragmentManager", "Cleaning up state of never attached fragment: " + w61Var);
                        }
                        ((q71) o14Var.e).c(w61Var);
                        o14Var.E(this);
                        if (m71.H(3)) {
                            Log.d("FragmentManager", "initState called for fragment: " + w61Var);
                        }
                        w61Var.y();
                    }
                    if (w61Var.I) {
                        if (w61Var.E != null && (viewGroup = w61Var.D) != null) {
                            tm0 tm0VarF = tm0.f(viewGroup, w61Var.t().F());
                            if (w61Var.y) {
                                if (m71.H(2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Enqueuing hide operation for fragment " + w61Var);
                                }
                                tm0VarF.a(3, 1, this);
                            } else {
                                if (m71.H(2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Enqueuing show operation for fragment " + w61Var);
                                }
                                tm0VarF.a(2, 1, this);
                            }
                        }
                        m71 m71Var = w61Var.r;
                        if (m71Var != null && w61Var.k && m71.I(w61Var)) {
                            m71Var.D = true;
                        }
                        w61Var.I = false;
                        w61Var.L(w61Var.y);
                        w61Var.t.n();
                    }
                    this.d = false;
                    return;
                }
                if (iD <= i) {
                    switch (i - 1) {
                        case -1:
                            i();
                            break;
                        case 0:
                            g();
                            break;
                        case 1:
                            h();
                            w61Var.a = 1;
                            break;
                        case 2:
                            w61Var.n = false;
                            w61Var.a = 2;
                            break;
                        case 3:
                            if (m71.H(3)) {
                                Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + w61Var);
                            }
                            if (w61Var.E != null && w61Var.c == null) {
                                p();
                            }
                            if (w61Var.E != null && (viewGroup2 = w61Var.D) != null) {
                                tm0 tm0VarF2 = tm0.f(viewGroup2, w61Var.t().F());
                                if (m71.H(2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Enqueuing remove operation for fragment " + w61Var);
                                }
                                tm0VarF2.a(1, 3, this);
                            }
                            w61Var.a = 3;
                            break;
                        case 4:
                            r();
                            break;
                        case 5:
                            w61Var.a = 5;
                            break;
                        case 6:
                            l();
                            break;
                    }
                } else {
                    switch (i + 1) {
                        case 0:
                            c();
                            break;
                        case 1:
                            e();
                            break;
                        case 2:
                            j();
                            f();
                            break;
                        case 3:
                            a();
                            break;
                        case 4:
                            if (w61Var.E != null && (viewGroup3 = w61Var.D) != null) {
                                tm0 tm0VarF3 = tm0.f(viewGroup3, w61Var.t().F());
                                int iC = s82.c(w61Var.E.getVisibility());
                                if (m71.H(2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Enqueuing add operation for fragment " + w61Var);
                                }
                                tm0VarF3.a(iC, 2, this);
                            }
                            w61Var.a = 4;
                            break;
                        case 5:
                            q();
                            break;
                        case 6:
                            w61Var.a = 6;
                            break;
                        case 7:
                            n();
                            break;
                    }
                }
                z2 = true;
            }
        } catch (Throwable th) {
            this.d = false;
            throw th;
        }
    }

    public final void l() {
        boolean zH = m71.H(3);
        w61 w61Var = this.c;
        if (zH) {
            Log.d("FragmentManager", "movefrom RESUMED: " + w61Var);
        }
        w61Var.t.t(5);
        if (w61Var.E != null) {
            w61Var.O.a(rv1.ON_PAUSE);
        }
        w61Var.N.e(rv1.ON_PAUSE);
        w61Var.a = 6;
        w61Var.C = false;
        w61Var.M();
        if (!w61Var.C) {
            throw new hu3(nm4.i("Fragment ", w61Var, " did not call through to super.onPause()"));
        }
        this.a.t(false);
    }

    public final void m(ClassLoader classLoader) {
        w61 w61Var = this.c;
        Bundle bundle = w61Var.b;
        if (bundle == null) {
            return;
        }
        bundle.setClassLoader(classLoader);
        w61Var.c = w61Var.b.getSparseParcelableArray("android:view_state");
        w61Var.d = w61Var.b.getBundle("android:view_registry_state");
        String string = w61Var.b.getString("android:target_state");
        w61Var.h = string;
        if (string != null) {
            w61Var.i = w61Var.b.getInt("android:target_req_state", 0);
        }
        boolean z = w61Var.b.getBoolean("android:user_visible_hint", true);
        w61Var.G = z;
        if (z) {
            return;
        }
        w61Var.F = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void n() {
        /*
            Method dump skipped, instruction units count: 212
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w71.n():void");
    }

    public final Bundle o() {
        Bundle bundle = new Bundle();
        w61 w61Var = this.c;
        w61Var.P(bundle);
        w61Var.R.u(bundle);
        bundle.putParcelable("android:support:fragments", w61Var.t.V());
        this.a.x(false);
        if (bundle.isEmpty()) {
            bundle = null;
        }
        if (w61Var.E != null) {
            p();
        }
        if (w61Var.c != null) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putSparseParcelableArray("android:view_state", w61Var.c);
        }
        if (w61Var.d != null) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putBundle("android:view_registry_state", w61Var.d);
        }
        if (!w61Var.G) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putBoolean("android:user_visible_hint", w61Var.G);
        }
        return bundle;
    }

    public final void p() {
        w61 w61Var = this.c;
        if (w61Var.E == null) {
            return;
        }
        if (m71.H(2)) {
            Log.v("FragmentManager", "Saving view state for fragment " + w61Var + " with view " + w61Var.E);
        }
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        w61Var.E.saveHierarchyState(sparseArray);
        if (sparseArray.size() > 0) {
            w61Var.c = sparseArray;
        }
        Bundle bundle = new Bundle();
        w61Var.O.d.u(bundle);
        if (bundle.isEmpty()) {
            return;
        }
        w61Var.d = bundle;
    }

    public final void q() {
        boolean zH = m71.H(3);
        w61 w61Var = this.c;
        if (zH) {
            Log.d("FragmentManager", "moveto STARTED: " + w61Var);
        }
        w61Var.t.O();
        w61Var.t.y(true);
        w61Var.a = 5;
        w61Var.C = false;
        w61Var.Q();
        if (!w61Var.C) {
            throw new hu3(nm4.i("Fragment ", w61Var, " did not call through to super.onStart()"));
        }
        dw1 dw1Var = w61Var.N;
        rv1 rv1Var = rv1.ON_START;
        dw1Var.e(rv1Var);
        if (w61Var.E != null) {
            w61Var.O.c.e(rv1Var);
        }
        n71 n71Var = w61Var.t;
        n71Var.E = false;
        n71Var.F = false;
        n71Var.L.g = false;
        n71Var.t(5);
        this.a.y(false);
    }

    public final void r() {
        boolean zH = m71.H(3);
        w61 w61Var = this.c;
        if (zH) {
            Log.d("FragmentManager", "movefrom STARTED: " + w61Var);
        }
        n71 n71Var = w61Var.t;
        n71Var.F = true;
        n71Var.L.g = true;
        n71Var.t(4);
        if (w61Var.E != null) {
            w61Var.O.a(rv1.ON_STOP);
        }
        w61Var.N.e(rv1.ON_STOP);
        w61Var.a = 4;
        w61Var.C = false;
        w61Var.R();
        if (!w61Var.C) {
            throw new hu3(nm4.i("Fragment ", w61Var, " did not call through to super.onStop()"));
        }
        this.a.z(false);
    }

    public w71(xg0 xg0Var, o14 o14Var, w61 w61Var) {
        this.a = xg0Var;
        this.b = o14Var;
        this.c = w61Var;
    }

    public w71(xg0 xg0Var, o14 o14Var, w61 w61Var, t71 t71Var) {
        this.a = xg0Var;
        this.b = o14Var;
        this.c = w61Var;
        w61Var.c = null;
        w61Var.d = null;
        w61Var.q = 0;
        w61Var.n = false;
        w61Var.k = false;
        w61 w61Var2 = w61Var.g;
        w61Var.h = w61Var2 != null ? w61Var2.e : null;
        w61Var.g = null;
        Bundle bundle = t71Var.m;
        if (bundle != null) {
            w61Var.b = bundle;
        } else {
            w61Var.b = new Bundle();
        }
    }
}
