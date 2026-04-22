package defpackage;

import android.app.Application;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Trace;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.tombayley.volumepanel.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class n80 extends m80 implements za4, xd1, qc3 {
    public final yb1 b = new yb1();
    public final bk1 c = new bk1(new d80(this, 1));
    public final l92 d;
    public ya4 e;
    public final k80 f;
    public final aw3 g;
    public final AtomicInteger h;
    public final l80 i;
    public final CopyOnWriteArrayList j;
    public final CopyOnWriteArrayList k;
    public final CopyOnWriteArrayList l;
    public final CopyOnWriteArrayList m;
    public final CopyOnWriteArrayList n;
    public final CopyOnWriteArrayList o;
    public boolean p;
    public boolean q;
    public final aw3 r;
    public final aw3 s;
    public final aw3 t;

    public n80() {
        final int i = 1;
        pc3 pc3Var = new pc3(this, new b7(11, this));
        l92 l92Var = new l92(pc3Var);
        this.d = l92Var;
        this.f = new k80(this);
        this.g = new aw3(new e80(this, i));
        this.h = new AtomicInteger();
        this.i = new l80(this);
        this.j = new CopyOnWriteArrayList();
        this.k = new CopyOnWriteArrayList();
        this.l = new CopyOnWriteArrayList();
        this.m = new CopyOnWriteArrayList();
        this.n = new CopyOnWriteArrayList();
        this.o = new CopyOnWriteArrayList();
        this.r = new aw3(new e80(this, 2));
        dw1 dw1Var = this.a;
        if (dw1Var == null) {
            xw.p("getLifecycle() returned null in ComponentActivity's constructor. Please make sure you are lazily constructing your Lifecycle in the first call to getLifecycle() rather than relying on field initialization.");
            throw null;
        }
        final int i2 = 0;
        dw1Var.a(new yv1(this) { // from class: g80
            public final /* synthetic */ n80 b;

            {
                this.b = this;
            }

            @Override // defpackage.yv1
            public final void d(bw1 bw1Var, rv1 rv1Var) {
                Window window;
                View viewPeekDecorView;
                int i3 = i2;
                n80 n80Var = this.b;
                switch (i3) {
                    case 0:
                        if (rv1Var == rv1.ON_STOP && (window = n80Var.getWindow()) != null && (viewPeekDecorView = window.peekDecorView()) != null) {
                            viewPeekDecorView.cancelPendingInputEvents();
                            break;
                        }
                        break;
                    default:
                        if (rv1Var == rv1.ON_DESTROY) {
                            n80Var.b.b = null;
                            if (!n80Var.isChangingConfigurations()) {
                                n80Var.getViewModelStore().a();
                            }
                            k80 k80Var = n80Var.f;
                            n80 n80Var2 = k80Var.d;
                            n80Var2.getWindow().getDecorView().removeCallbacks(k80Var);
                            n80Var2.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(k80Var);
                        }
                        break;
                }
            }
        });
        this.a.a(new yv1(this) { // from class: g80
            public final /* synthetic */ n80 b;

            {
                this.b = this;
            }

            @Override // defpackage.yv1
            public final void d(bw1 bw1Var, rv1 rv1Var) {
                Window window;
                View viewPeekDecorView;
                int i3 = i;
                n80 n80Var = this.b;
                switch (i3) {
                    case 0:
                        if (rv1Var == rv1.ON_STOP && (window = n80Var.getWindow()) != null && (viewPeekDecorView = window.peekDecorView()) != null) {
                            viewPeekDecorView.cancelPendingInputEvents();
                            break;
                        }
                        break;
                    default:
                        if (rv1Var == rv1.ON_DESTROY) {
                            n80Var.b.b = null;
                            if (!n80Var.isChangingConfigurations()) {
                                n80Var.getViewModelStore().a();
                            }
                            k80 k80Var = n80Var.f;
                            n80 n80Var2 = k80Var.d;
                            n80Var2.getWindow().getDecorView().removeCallbacks(k80Var);
                            n80Var2.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(k80Var);
                        }
                        break;
                }
            }
        });
        this.a.a(new e23(i, this));
        pc3Var.a();
        k85.g(this);
        ((oc3) l92Var.c).c("android:support:activity-result", new h80(i2, this));
        f(new i80(this, i2));
        this.s = new aw3(new e80(this, 3));
        this.t = new aw3(new e80(this, 4));
    }

    public static void e(n80 n80Var) {
        try {
            super.onBackPressed();
        } catch (IllegalStateException e) {
            if (!um1.d(e.getMessage(), "Can not perform this action after onSaveInstanceState")) {
                throw e;
            }
        } catch (NullPointerException e2) {
            if (!um1.d(e2.getMessage(), "Attempt to invoke virtual method 'android.os.Handler android.app.FragmentHostCallback.getHandler()' on a null object reference")) {
                throw e2;
            }
        }
    }

    @Override // android.app.Activity
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        k();
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        this.f.a(decorView);
        super.addContentView(view, layoutParams);
    }

    @Override // defpackage.xd1
    public final pb2 c() {
        pb2 pb2Var = new pb2(0);
        Application application = getApplication();
        LinkedHashMap linkedHashMap = pb2Var.a;
        if (application != null) {
            linkedHashMap.put(va4.d, getApplication());
        }
        linkedHashMap.put(k85.d, this);
        linkedHashMap.put(k85.e, this);
        Intent intent = getIntent();
        Bundle extras = intent != null ? intent.getExtras() : null;
        if (extras != null) {
            linkedHashMap.put(k85.f, extras);
        }
        return pb2Var;
    }

    public final void f(li2 li2Var) {
        yb1 yb1Var = this.b;
        yb1Var.getClass();
        n80 n80Var = (n80) yb1Var.b;
        if (n80Var != null) {
            li2Var.a(n80Var);
        }
        ((CopyOnWriteArraySet) yb1Var.a).add(li2Var);
    }

    @Override // defpackage.bw1
    public final tv1 getLifecycle() {
        return this.a;
    }

    @Override // defpackage.qc3
    public final oc3 getSavedStateRegistry() {
        return (oc3) this.d.c;
    }

    @Override // defpackage.za4
    public final ya4 getViewModelStore() {
        if (getApplication() == null) {
            xw.p("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
            return null;
        }
        if (this.e == null) {
            j80 j80Var = (j80) getLastNonConfigurationInstance();
            if (j80Var != null) {
                this.e = j80Var.a;
            }
            if (this.e == null) {
                this.e = new ya4();
            }
        }
        ya4 ya4Var = this.e;
        ya4Var.getClass();
        return ya4Var;
    }

    public final wa4 i() {
        return (wa4) this.s.getValue();
    }

    public final ii2 j() {
        return (ii2) this.t.getValue();
    }

    public final void k() {
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        decorView.setTag(R.id.view_tree_lifecycle_owner, this);
        View decorView2 = getWindow().getDecorView();
        decorView2.getClass();
        decorView2.setTag(R.id.view_tree_view_model_store_owner, this);
        View decorView3 = getWindow().getDecorView();
        decorView3.getClass();
        decorView3.setTag(R.id.view_tree_saved_state_registry_owner, this);
        View decorView4 = getWindow().getDecorView();
        decorView4.getClass();
        decorView4.setTag(R.id.view_tree_on_back_pressed_dispatcher_owner, this);
        View decorView5 = getWindow().getDecorView();
        decorView5.getClass();
        decorView5.setTag(R.id.report_drawn, this);
        View decorView6 = getWindow().getDecorView();
        decorView6.getClass();
        decorView6.setTag(R.id.view_tree_navigation_event_dispatcher_owner, this);
    }

    public final u5 l(final o5 o5Var, final yi1 yi1Var) {
        final l80 l80Var = this.i;
        l80Var.getClass();
        final String str = "activity_rq#" + this.h.getAndIncrement();
        LinkedHashMap linkedHashMap = l80Var.c;
        dw1 dw1Var = this.a;
        if (dw1Var.d.compareTo(sv1.d) >= 0) {
            StringBuilder sb = new StringBuilder("LifecycleOwner ");
            sb.append(this);
            sv1 sv1Var = dw1Var.d;
            sb.append(" is attempting to register while current state is ");
            sb.append(sv1Var);
            sb.append(". LifecycleOwners must call register before they are STARTED.");
            throw new IllegalStateException(sb.toString().toString());
        }
        l80Var.d(str);
        t5 t5Var = (t5) linkedHashMap.get(str);
        if (t5Var == null) {
            t5Var = new t5(dw1Var);
        }
        yv1 yv1Var = new yv1() { // from class: q5
            @Override // defpackage.yv1
            public final void d(bw1 bw1Var, rv1 rv1Var) {
                rv1 rv1Var2 = rv1.ON_START;
                l80 l80Var2 = l80Var;
                String str2 = str;
                if (rv1Var2 != rv1Var) {
                    if (rv1.ON_STOP == rv1Var) {
                        l80Var2.e.remove(str2);
                        return;
                    } else {
                        if (rv1.ON_DESTROY == rv1Var) {
                            l80Var2.e(str2);
                            return;
                        }
                        return;
                    }
                }
                LinkedHashMap linkedHashMap2 = l80Var2.e;
                Bundle bundle = l80Var2.g;
                LinkedHashMap linkedHashMap3 = l80Var2.f;
                o5 o5Var2 = o5Var;
                yi1 yi1Var2 = yi1Var;
                linkedHashMap2.put(str2, new s5(o5Var2, yi1Var2));
                if (linkedHashMap3.containsKey(str2)) {
                    Object obj = linkedHashMap3.get(str2);
                    linkedHashMap3.remove(str2);
                    o5Var2.e(obj);
                }
                n5 n5Var = (n5) vl5.t(str2, bundle);
                if (n5Var != null) {
                    bundle.remove(str2);
                    o5Var2.e(yi1Var2.r(n5Var.b, n5Var.a));
                }
            }
        };
        t5Var.a.a(yv1Var);
        t5Var.b.add(yv1Var);
        linkedHashMap.put(str, t5Var);
        return new u5(l80Var, str, yi1Var, 0);
    }

    @Override // android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        if (this.i.a(i, i2, intent)) {
            return;
        }
        super.onActivityResult(i, i2, intent);
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        ((hp0) this.r.getValue()).a();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
        super.onConfigurationChanged(configuration);
        Iterator it = this.j.iterator();
        it.getClass();
        while (it.hasNext()) {
            ((ld0) it.next()).accept(configuration);
        }
    }

    @Override // defpackage.m80, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.d.t(bundle);
        yb1 yb1Var = this.b;
        yb1Var.getClass();
        yb1Var.b = this;
        Iterator it = ((CopyOnWriteArraySet) yb1Var.a).iterator();
        while (it.hasNext()) {
            ((li2) it.next()).a(this);
        }
        super.onCreate(bundle);
        int i = q53.b;
        o53.b(this);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i, Menu menu) {
        menu.getClass();
        if (i != 0) {
            return true;
        }
        super.onCreatePanelMenu(i, menu);
        getMenuInflater();
        Iterator it = ((CopyOnWriteArrayList) this.c.c).iterator();
        while (it.hasNext()) {
            ((g71) it.next()).a.j();
        }
        return true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i, MenuItem menuItem) {
        menuItem.getClass();
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 0) {
            Iterator it = ((CopyOnWriteArrayList) this.c.c).iterator();
            while (it.hasNext()) {
                if (((g71) it.next()).a.o()) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z, Configuration configuration) {
        configuration.getClass();
        this.p = true;
        try {
            super.onMultiWindowModeChanged(z, configuration);
            this.p = false;
            Iterator it = this.m.iterator();
            it.getClass();
            while (it.hasNext()) {
                ((ld0) it.next()).accept(new kb2(z));
            }
        } catch (Throwable th) {
            this.p = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        intent.getClass();
        super.onNewIntent(intent);
        Iterator it = this.l.iterator();
        it.getClass();
        while (it.hasNext()) {
            ((ld0) it.next()).accept(intent);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i, Menu menu) {
        menu.getClass();
        Iterator it = ((CopyOnWriteArrayList) this.c.c).iterator();
        while (it.hasNext()) {
            ((g71) it.next()).a.p();
        }
        super.onPanelClosed(i, menu);
    }

    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z, Configuration configuration) {
        configuration.getClass();
        this.q = true;
        try {
            super.onPictureInPictureModeChanged(z, configuration);
            this.q = false;
            Iterator it = this.n.iterator();
            it.getClass();
            while (it.hasNext()) {
                ((ld0) it.next()).accept(new ps2(z));
            }
        } catch (Throwable th) {
            this.q = false;
            throw th;
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onPreparePanel(int i, View view, Menu menu) {
        menu.getClass();
        if (i != 0) {
            return true;
        }
        super.onPreparePanel(i, view, menu);
        Iterator it = ((CopyOnWriteArrayList) this.c.c).iterator();
        while (it.hasNext()) {
            ((g71) it.next()).a.s();
        }
        return true;
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        strArr.getClass();
        iArr.getClass();
        if (this.i.a(i, -1, new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", iArr))) {
            return;
        }
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        j80 j80Var;
        ya4 ya4Var = this.e;
        if (ya4Var == null && (j80Var = (j80) getLastNonConfigurationInstance()) != null) {
            ya4Var = j80Var.a;
        }
        if (ya4Var == null) {
            return null;
        }
        j80 j80Var2 = new j80();
        j80Var2.a = ya4Var;
        return j80Var2;
    }

    @Override // defpackage.m80, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        bundle.getClass();
        dw1 dw1Var = this.a;
        if (dw1Var != null) {
            dw1Var.d("setCurrentState");
            dw1Var.f(sv1.c);
        }
        super.onSaveInstanceState(bundle);
        this.d.u(bundle);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        super.onTrimMemory(i);
        Iterator it = this.k.iterator();
        it.getClass();
        while (it.hasNext()) {
            ((ld0) it.next()).accept(Integer.valueOf(i));
        }
    }

    @Override // android.app.Activity
    public void onUserLeaveHint() {
        super.onUserLeaveHint();
        Iterator it = this.o.iterator();
        it.getClass();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
    }

    @Override // android.app.Activity
    public final void reportFullyDrawn() {
        try {
            if (dk0.D()) {
                dk0.i("reportFullyDrawn() for ComponentActivity");
            }
            super.reportFullyDrawn();
            n81 n81Var = (n81) this.g.getValue();
            synchronized (n81Var.a) {
                try {
                    n81Var.b = true;
                    ArrayList arrayList = n81Var.c;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((o81) obj).invoke();
                    }
                    n81Var.c.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
        } finally {
            Trace.endSection();
        }
    }

    @Override // android.app.Activity
    public void setContentView(int i) {
        k();
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        this.f.a(decorView);
        super.setContentView(i);
    }

    @Override // android.app.Activity
    public final void startActivityForResult(Intent intent, int i) {
        intent.getClass();
        super.startActivityForResult(intent, i);
    }

    @Override // android.app.Activity
    public final void startIntentSenderForResult(IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4) throws IntentSender.SendIntentException {
        intentSender.getClass();
        super.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4);
    }

    @Override // android.app.Activity
    public final void startActivityForResult(Intent intent, int i, Bundle bundle) {
        intent.getClass();
        super.startActivityForResult(intent, i, bundle);
    }

    @Override // android.app.Activity
    public final void startIntentSenderForResult(IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle) throws IntentSender.SendIntentException {
        intentSender.getClass();
        super.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4, bundle);
    }

    @Override // android.app.Activity
    public void setContentView(View view) {
        k();
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        this.f.a(decorView);
        super.setContentView(view);
    }

    @Override // android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        k();
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        this.f.a(decorView);
        super.setContentView(view, layoutParams);
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z) {
        if (this.p) {
            return;
        }
        Iterator it = this.m.iterator();
        it.getClass();
        while (it.hasNext()) {
            ((ld0) it.next()).accept(new kb2(z));
        }
    }

    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z) {
        if (this.q) {
            return;
        }
        Iterator it = this.n.iterator();
        it.getClass();
        while (it.hasNext()) {
            ((ld0) it.next()).accept(new ps2(z));
        }
    }
}
