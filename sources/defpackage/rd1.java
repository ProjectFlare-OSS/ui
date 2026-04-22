package defpackage;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.tombayley.volumepanel.service.MyAccessibilityService;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class rd1 {
    public final Context a;
    public final WindowManager b;
    public boolean c;
    public View d;
    public int e;
    public int f;
    public int g;
    public od1 h;
    public int i;
    public final nd1 j;
    public final pd1 k;

    public rd1(MyAccessibilityService myAccessibilityService, WindowManager windowManager) {
        myAccessibilityService.getClass();
        this.a = myAccessibilityService;
        this.b = windowManager;
        this.f = d55.o(myAccessibilityService, 8);
        this.h = od1.a;
        this.j = new nd1();
        pd1 pd1Var = new pd1(this);
        this.k = pd1Var;
        MyAccessibilityService myAccessibilityService2 = MyAccessibilityService.z;
        if (myAccessibilityService2 != null) {
            myAccessibilityService2.t.add(pd1Var);
            String str = myAccessibilityService2.x;
            pd1Var.a(str, bm.U(str, myAccessibilityService2.k));
        }
    }

    public final void a(boolean z) {
        if (this.c == z) {
            return;
        }
        this.c = z;
        nd1 nd1Var = this.j;
        WindowManager windowManager = this.b;
        if (!z) {
            View view = this.d;
            if (view != null) {
                view.removeOnLayoutChangeListener(nd1Var);
            }
            vk5.A(this.d, windowManager);
            this.d = null;
            return;
        }
        View view2 = new View(this.a);
        Context context = view2.getContext();
        context.getClass();
        view2.setOnTouchListener(new qd1(context));
        view2.setBackgroundColor(this.i);
        this.d = view2;
        try {
            if (!vk5.v(view2)) {
                View view3 = this.d;
                WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(this.f, this.g, 2032, 66088, -3);
                layoutParams.x = 0;
                layoutParams.y = this.e;
                layoutParams.gravity = this.h == od1.a ? 51 : 53;
                vk5.d(view3, layoutParams, windowManager);
            }
        } catch (WindowManager.BadTokenException e) {
            Log.e("VolumeStyles", "", e);
            FirebaseCrashlytics.getInstance().recordException(e);
        }
        View view4 = this.d;
        if (view4 != null && Build.VERSION.SDK_INT >= 29) {
            view4.addOnLayoutChangeListener(nd1Var);
        }
    }

    public final void b(int i) {
        this.g = i;
        if (this.c) {
            View view = this.d;
            view.getClass();
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.getClass();
            WindowManager.LayoutParams layoutParams2 = (WindowManager.LayoutParams) layoutParams;
            layoutParams2.height = this.g;
            vk5.E(this.d, layoutParams2, this.b);
        }
    }

    public final void c(od1 od1Var) {
        this.h = od1Var;
        if (this.c) {
            View view = this.d;
            view.getClass();
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.getClass();
            WindowManager.LayoutParams layoutParams2 = (WindowManager.LayoutParams) layoutParams;
            layoutParams2.gravity = this.h == od1.a ? 51 : 53;
            vk5.E(this.d, layoutParams2, this.b);
        }
    }

    public final void d(int i) {
        this.e = i;
        if (this.c) {
            View view = this.d;
            view.getClass();
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.getClass();
            WindowManager.LayoutParams layoutParams2 = (WindowManager.LayoutParams) layoutParams;
            layoutParams2.y = this.e;
            vk5.E(this.d, layoutParams2, this.b);
        }
    }

    public final void e(int i) {
        MyAccessibilityService.z.getClass();
        b((int) ((i / 100.0f) * r0.w.b));
    }

    public final void f(int i) {
        MyAccessibilityService.z.getClass();
        d((int) ((i / 100.0f) * r0.w.b));
    }

    public final void g(int i) {
        int iO = d55.o(this.a, Integer.valueOf(i));
        this.f = iO;
        if (this.c) {
            View view = this.d;
            view.getClass();
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.getClass();
            WindowManager.LayoutParams layoutParams2 = (WindowManager.LayoutParams) layoutParams;
            layoutParams2.width = iO;
            vk5.E(this.d, layoutParams2, this.b);
        }
    }
}
