package defpackage;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import com.tombayley.volumepanel.R;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class w61 implements ComponentCallbacks, View.OnCreateContextMenuListener, bw1, za4, xd1, qc3 {
    public static final Object U = new Object();
    public boolean A;
    public boolean C;
    public ViewGroup D;
    public View E;
    public boolean F;
    public u61 H;
    public boolean I;
    public LayoutInflater J;
    public boolean K;
    public String L;
    public sv1 M;
    public dw1 N;
    public b81 O;
    public final wb2 P;
    public rc3 Q;
    public l92 R;
    public final ArrayList S;
    public final s61 T;
    public Bundle b;
    public SparseArray c;
    public Bundle d;
    public Bundle f;
    public w61 g;
    public int i;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean n;
    public boolean o;
    public boolean p;
    public int q;
    public m71 r;
    public y61 s;
    public w61 u;
    public int v;
    public int w;
    public String x;
    public boolean y;
    public boolean z;
    public int a = -1;
    public String e = UUID.randomUUID().toString();
    public String h = null;
    public Boolean j = null;
    public n71 t = new n71();
    public boolean B = true;
    public boolean G = true;

    public w61() {
        new cd(11, this);
        this.M = sv1.e;
        this.P = new wb2();
        new AtomicInteger();
        this.S = new ArrayList();
        this.T = new s61(this);
        x();
    }

    public final boolean A() {
        if (this.y) {
            return true;
        }
        m71 m71Var = this.r;
        if (m71Var != null) {
            w61 w61Var = this.u;
            m71Var.getClass();
            if (w61Var == null ? false : w61Var.A()) {
                return true;
            }
        }
        return false;
    }

    public final boolean B() {
        return this.q > 0;
    }

    public void C() {
        this.C = true;
    }

    public void D(int i, int i2, Intent intent) {
        if (m71.H(2)) {
            Log.v("FragmentManager", "Fragment " + this + " received the following in onActivityResult(): requestCode: " + i + " resultCode: " + i2 + " data: " + intent);
        }
    }

    public void E(Context context) {
        this.C = true;
        y61 y61Var = this.s;
        if ((y61Var == null ? null : y61Var.f) != null) {
            this.C = true;
        }
    }

    public void F(Bundle bundle) {
        Parcelable parcelable;
        this.C = true;
        if (bundle != null && (parcelable = bundle.getParcelable("android:support:fragments")) != null) {
            this.t.U(parcelable);
            n71 n71Var = this.t;
            n71Var.E = false;
            n71Var.F = false;
            n71Var.L.g = false;
            n71Var.t(1);
        }
        n71 n71Var2 = this.t;
        if (n71Var2.s >= 1) {
            return;
        }
        n71Var2.E = false;
        n71Var2.F = false;
        n71Var2.L.g = false;
        n71Var2.t(1);
    }

    public View G(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return null;
    }

    public void H() {
        this.C = true;
    }

    public void I() {
        this.C = true;
    }

    public void J() {
        this.C = true;
    }

    public LayoutInflater K(Bundle bundle) {
        y61 y61Var = this.s;
        if (y61Var == null) {
            xw.p("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
            return null;
        }
        z61 z61Var = y61Var.j;
        LayoutInflater layoutInflaterCloneInContext = z61Var.getLayoutInflater().cloneInContext(z61Var);
        layoutInflaterCloneInContext.setFactory2(this.t.f);
        return layoutInflaterCloneInContext;
    }

    public void L(boolean z) {
    }

    public void M() {
        this.C = true;
    }

    public void N(int i, String[] strArr, int[] iArr) {
    }

    public void O() {
        this.C = true;
    }

    public void P(Bundle bundle) {
    }

    public void Q() {
        this.C = true;
    }

    public void R() {
        this.C = true;
    }

    public void S(View view, Bundle bundle) {
    }

    public void T(Bundle bundle) {
        this.C = true;
    }

    public void U(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.t.O();
        this.p = true;
        this.O = new b81(this, getViewModelStore());
        View viewG = G(layoutInflater, viewGroup, bundle);
        this.E = viewG;
        b81 b81Var = this.O;
        if (viewG == null) {
            if (b81Var.c == null) {
                this.O = null;
                return;
            } else {
                xw.p("Called getViewLifecycleOwner() but onCreateView() returned null");
                return;
            }
        }
        b81Var.b();
        View view = this.E;
        b81 b81Var2 = this.O;
        view.getClass();
        view.setTag(R.id.view_tree_lifecycle_owner, b81Var2);
        View view2 = this.E;
        b81 b81Var3 = this.O;
        view2.getClass();
        view2.setTag(R.id.view_tree_view_model_store_owner, b81Var3);
        View view3 = this.E;
        b81 b81Var4 = this.O;
        view3.getClass();
        view3.setTag(R.id.view_tree_saved_state_registry_owner, b81Var4);
        this.P.j(this.O);
    }

    public final z61 V() {
        z61 z61VarO = o();
        if (z61VarO != null) {
            return z61VarO;
        }
        xw.p(nm4.i("Fragment ", this, " not attached to an activity."));
        return null;
    }

    public final Context W() {
        Context contextQ = q();
        if (contextQ != null) {
            return contextQ;
        }
        xw.p(nm4.i("Fragment ", this, " not attached to a context."));
        return null;
    }

    public final w61 X() {
        w61 w61Var = this.u;
        if (w61Var != null) {
            return w61Var;
        }
        if (q() == null) {
            xw.p(nm4.i("Fragment ", this, " is not attached to any Fragment or host"));
            return null;
        }
        StringBuilder sb = new StringBuilder("Fragment ");
        sb.append(this);
        Context contextQ = q();
        sb.append(" is not a child Fragment, it is directly attached to ");
        sb.append(contextQ);
        throw new IllegalStateException(sb.toString());
    }

    public final View Y() {
        View view = this.E;
        if (view != null) {
            return view;
        }
        xw.p(nm4.i("Fragment ", this, " did not return a View from onCreateView() or this was called before onCreateView()."));
        return null;
    }

    public final void Z(int i, int i2, int i3, int i4) {
        if (this.H == null && i == 0 && i2 == 0 && i3 == 0 && i4 == 0) {
            return;
        }
        n().b = i;
        n().c = i2;
        n().d = i3;
        n().e = i4;
    }

    public final void a0(Bundle bundle) {
        m71 m71Var = this.r;
        if (m71Var != null) {
            if (m71Var == null ? false : m71Var.M()) {
                xw.p("Fragment already added and state has been saved");
                return;
            }
        }
        this.f = bundle;
    }

    public final void b0(w61 w61Var) {
        if (w61Var != null) {
            x71 x71Var = y71.a;
            y71.b(new sa1(this, "Attempting to set target fragment " + w61Var + " with request code 0 for fragment " + this));
            y71.a(this).getClass();
        }
        m71 m71Var = this.r;
        m71 m71Var2 = w61Var != null ? w61Var.r : null;
        if (m71Var != null && m71Var2 != null && m71Var != m71Var2) {
            xw.l(nm4.i("Fragment ", w61Var, " must share the same FragmentManager to be set as a target fragment"));
            return;
        }
        for (w61 w61VarW = w61Var; w61VarW != null; w61VarW = w61VarW.w(false)) {
            if (w61VarW == this) {
                throw new IllegalArgumentException("Setting " + w61Var + " as the target of " + this + " would create a target cycle");
            }
        }
        if (w61Var == null) {
            this.h = null;
            this.g = null;
        } else if (this.r == null || w61Var.r == null) {
            this.h = null;
            this.g = w61Var;
        } else {
            this.h = w61Var.e;
            this.g = null;
        }
        this.i = 0;
    }

    @Override // defpackage.xd1
    public final pb2 c() {
        Application application;
        Context applicationContext = W().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        if (application == null && m71.H(3)) {
            Log.d("FragmentManager", "Could not find Application instance from Context " + W().getApplicationContext() + ", you will not be able to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        pb2 pb2Var = new pb2(0);
        LinkedHashMap linkedHashMap = pb2Var.a;
        if (application != null) {
            linkedHashMap.put(va4.d, application);
        }
        linkedHashMap.put(k85.d, this);
        linkedHashMap.put(k85.e, this);
        Bundle bundle = this.f;
        if (bundle != null) {
            linkedHashMap.put(k85.f, bundle);
        }
        return pb2Var;
    }

    public final boolean equals(Object obj) {
        return this == obj;
    }

    public Activity f() {
        return o();
    }

    @Override // defpackage.bw1
    public final tv1 getLifecycle() {
        return this.N;
    }

    @Override // defpackage.qc3
    public final oc3 getSavedStateRegistry() {
        return (oc3) this.R.c;
    }

    @Override // defpackage.za4
    public final ya4 getViewModelStore() {
        if (this.r == null) {
            xw.p("Can't access ViewModels from detached fragment");
            return null;
        }
        if (s() == 1) {
            xw.p("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
            return null;
        }
        HashMap map = this.r.L.d;
        ya4 ya4Var = (ya4) map.get(this.e);
        if (ya4Var != null) {
            return ya4Var;
        }
        ya4 ya4Var2 = new ya4();
        map.put(this.e, ya4Var2);
        return ya4Var2;
    }

    public z34 l() {
        return new t61(this);
    }

    public void m(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.print(str);
        printWriter.print("mFragmentId=#");
        printWriter.print(Integer.toHexString(this.v));
        printWriter.print(" mContainerId=#");
        printWriter.print(Integer.toHexString(this.w));
        printWriter.print(" mTag=");
        printWriter.println(this.x);
        printWriter.print(str);
        printWriter.print("mState=");
        printWriter.print(this.a);
        printWriter.print(" mWho=");
        printWriter.print(this.e);
        printWriter.print(" mBackStackNesting=");
        printWriter.println(this.q);
        printWriter.print(str);
        printWriter.print("mAdded=");
        printWriter.print(this.k);
        printWriter.print(" mRemoving=");
        printWriter.print(this.l);
        printWriter.print(" mFromLayout=");
        printWriter.print(this.m);
        printWriter.print(" mInLayout=");
        printWriter.println(this.n);
        printWriter.print(str);
        printWriter.print("mHidden=");
        printWriter.print(this.y);
        printWriter.print(" mDetached=");
        printWriter.print(this.z);
        printWriter.print(" mMenuVisible=");
        printWriter.print(this.B);
        printWriter.print(" mHasMenu=");
        printWriter.println(false);
        printWriter.print(str);
        printWriter.print("mRetainInstance=");
        printWriter.print(this.A);
        printWriter.print(" mUserVisibleHint=");
        printWriter.println(this.G);
        if (this.r != null) {
            printWriter.print(str);
            printWriter.print("mFragmentManager=");
            printWriter.println(this.r);
        }
        if (this.s != null) {
            printWriter.print(str);
            printWriter.print("mHost=");
            printWriter.println(this.s);
        }
        if (this.u != null) {
            printWriter.print(str);
            printWriter.print("mParentFragment=");
            printWriter.println(this.u);
        }
        if (this.f != null) {
            printWriter.print(str);
            printWriter.print("mArguments=");
            printWriter.println(this.f);
        }
        if (this.b != null) {
            printWriter.print(str);
            printWriter.print("mSavedFragmentState=");
            printWriter.println(this.b);
        }
        if (this.c != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewState=");
            printWriter.println(this.c);
        }
        if (this.d != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewRegistryState=");
            printWriter.println(this.d);
        }
        w61 w61VarW = w(false);
        if (w61VarW != null) {
            printWriter.print(str);
            printWriter.print("mTarget=");
            printWriter.print(w61VarW);
            printWriter.print(" mTargetRequestCode=");
            printWriter.println(this.i);
        }
        printWriter.print(str);
        printWriter.print("mPopDirection=");
        u61 u61Var = this.H;
        printWriter.println(u61Var == null ? false : u61Var.a);
        u61 u61Var2 = this.H;
        if ((u61Var2 == null ? 0 : u61Var2.b) != 0) {
            printWriter.print(str);
            printWriter.print("getEnterAnim=");
            u61 u61Var3 = this.H;
            printWriter.println(u61Var3 == null ? 0 : u61Var3.b);
        }
        u61 u61Var4 = this.H;
        if ((u61Var4 == null ? 0 : u61Var4.c) != 0) {
            printWriter.print(str);
            printWriter.print("getExitAnim=");
            u61 u61Var5 = this.H;
            printWriter.println(u61Var5 == null ? 0 : u61Var5.c);
        }
        u61 u61Var6 = this.H;
        if ((u61Var6 == null ? 0 : u61Var6.d) != 0) {
            printWriter.print(str);
            printWriter.print("getPopEnterAnim=");
            u61 u61Var7 = this.H;
            printWriter.println(u61Var7 == null ? 0 : u61Var7.d);
        }
        u61 u61Var8 = this.H;
        if ((u61Var8 == null ? 0 : u61Var8.e) != 0) {
            printWriter.print(str);
            printWriter.print("getPopExitAnim=");
            u61 u61Var9 = this.H;
            printWriter.println(u61Var9 != null ? u61Var9.e : 0);
        }
        if (this.D != null) {
            printWriter.print(str);
            printWriter.print("mContainer=");
            printWriter.println(this.D);
        }
        if (this.E != null) {
            printWriter.print(str);
            printWriter.print("mView=");
            printWriter.println(this.E);
        }
        if (q() != null) {
            new xg0(this, getViewModelStore()).C(str, printWriter);
        }
        printWriter.print(str);
        printWriter.println("Child " + this.t + ":");
        this.t.v(str.concat("  "), fileDescriptor, printWriter, strArr);
    }

    public final u61 n() {
        if (this.H == null) {
            u61 u61Var = new u61();
            Object obj = U;
            u61Var.g = obj;
            u61Var.h = obj;
            u61Var.i = obj;
            u61Var.j = 1.0f;
            u61Var.k = null;
            this.H = u61Var;
        }
        return this.H;
    }

    public final z61 o() {
        y61 y61Var = this.s;
        if (y61Var == null) {
            return null;
        }
        return y61Var.f;
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        this.C = true;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        V().onCreateContextMenu(contextMenu, view, contextMenuInfo);
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        this.C = true;
    }

    public final m71 p() {
        if (this.s != null) {
            return this.t;
        }
        xw.p(nm4.i("Fragment ", this, " has not been attached yet."));
        return null;
    }

    public final Context q() {
        y61 y61Var = this.s;
        if (y61Var == null) {
            return null;
        }
        return y61Var.g;
    }

    public final LayoutInflater r() {
        LayoutInflater layoutInflater = this.J;
        if (layoutInflater != null) {
            return layoutInflater;
        }
        LayoutInflater layoutInflaterK = K(null);
        this.J = layoutInflaterK;
        return layoutInflaterK;
    }

    public final int s() {
        sv1 sv1Var = this.M;
        return (sv1Var == sv1.b || this.u == null) ? sv1Var.ordinal() : Math.min(sv1Var.ordinal(), this.u.s());
    }

    public final void startActivityForResult(Intent intent, int i) {
        if (this.s == null) {
            xw.p(nm4.i("Fragment ", this, " not attached to Activity"));
            return;
        }
        m71 m71VarT = t();
        if (m71VarT.z != null) {
            m71VarT.C.addLast(new j71(this.e, i));
            m71VarT.z.U(intent);
        } else {
            y61 y61Var = m71VarT.t;
            if (i == -1) {
                y61Var.g.startActivity(intent, null);
            } else {
                y61Var.getClass();
                xw.p("Starting activity with a requestCode requires a FragmentActivity host");
            }
        }
    }

    public final m71 t() {
        m71 m71Var = this.r;
        if (m71Var != null) {
            return m71Var;
        }
        xw.p(nm4.i("Fragment ", this, " not associated with a fragment manager."));
        return null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(UserMetadata.MAX_ROLLOUT_ASSIGNMENTS);
        sb.append(getClass().getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} (");
        sb.append(this.e);
        if (this.v != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.v));
        }
        if (this.x != null) {
            sb.append(" tag=");
            sb.append(this.x);
        }
        sb.append(")");
        return sb.toString();
    }

    public final Resources u() {
        return W().getResources();
    }

    public final String v(int i) {
        return u().getString(i);
    }

    public final w61 w(boolean z) {
        String str;
        if (z) {
            x71 x71Var = y71.a;
            y71.b(new sa1(this, "Attempting to get target fragment from fragment " + this));
            y71.a(this).getClass();
        }
        w61 w61Var = this.g;
        if (w61Var != null) {
            return w61Var;
        }
        m71 m71Var = this.r;
        if (m71Var == null || (str = this.h) == null) {
            return null;
        }
        return m71Var.c.s(str);
    }

    public final void x() {
        this.N = new dw1(this);
        this.R = new l92(new pc3(this, new b7(11, this)));
        this.Q = null;
        ArrayList arrayList = this.S;
        s61 s61Var = this.T;
        if (arrayList.contains(s61Var)) {
            return;
        }
        if (this.a >= 0) {
            s61Var.a();
        } else {
            arrayList.add(s61Var);
        }
    }

    public final void y() {
        x();
        this.L = this.e;
        this.e = UUID.randomUUID().toString();
        this.k = false;
        this.l = false;
        this.m = false;
        this.n = false;
        this.o = false;
        this.q = 0;
        this.r = null;
        this.t = new n71();
        this.s = null;
        this.v = 0;
        this.w = 0;
        this.x = null;
        this.y = false;
        this.z = false;
    }

    public final boolean z() {
        return this.s != null && this.k;
    }
}
