package ads_mobile_sdk;

import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.view.WindowMetrics;
import defpackage.as4;
import defpackage.mk5;
import defpackage.mr4;
import defpackage.sm4;
import defpackage.sp3;
import defpackage.y44;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class hm implements View.OnAttachStateChangeListener, ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener {
    public static final long j;
    public final defpackage.kf0 a;
    public final sm4 b;
    public final gf0 c;
    public final mr4 d;
    public View e;
    public boolean f;
    public WeakReference g;
    public long h;
    public Boolean i;

    static {
        int i = defpackage.es0.d;
        j = as4.G(200, defpackage.gs0.MILLISECONDS);
    }

    public hm(defpackage.kf0 kf0Var, sm4 sm4Var, gf0 gf0Var, mr4 mr4Var, cm0 cm0Var, rh2 rh2Var) {
        kf0Var.getClass();
        sm4Var.getClass();
        gf0Var.getClass();
        mr4Var.getClass();
        cm0Var.getClass();
        rh2Var.getClass();
        this.a = kf0Var;
        this.b = sm4Var;
        this.c = gf0Var;
        this.d = mr4Var;
        this.f = cm0Var.N().contains(rh2Var.a());
        this.g = new WeakReference(null);
        int i = defpackage.es0.d;
        this.h = 0L;
    }

    public final f93 a(h93 h93Var) {
        Context context;
        Context context2;
        Context context3;
        Context context4;
        Context context5;
        Rect rect = new Rect();
        int[] iArr = new int[2];
        try {
            View view = this.e;
            if (view != null) {
                view.getLocationOnScreen(iArr);
            }
            int i = iArr[0];
            rect.left = i;
            rect.top = iArr[1];
            View view2 = this.e;
            if (view2 != null) {
                rect.right = i + view2.getWidth();
                rect.bottom = rect.top + view2.getHeight();
            }
        } catch (Exception e) {
            sp3 sp3Var = fp0.a;
            fp0.c("Failed to get view location: " + e.getMessage(), null);
        }
        Rect rect2 = new Rect();
        View view3 = this.e;
        if (view3 != null && (context5 = view3.getContext()) != null) {
            if (Build.VERSION.SDK_INT >= 30) {
                WindowMetrics currentWindowMetrics = ((WindowManager) context5.getSystemService(WindowManager.class)).getCurrentWindowMetrics();
                currentWindowMetrics.getClass();
                rect2.right = currentWindowMetrics.getBounds().width();
                rect2.bottom = currentWindowMetrics.getBounds().height();
            } else {
                DisplayMetrics displayMetrics = new DisplayMetrics();
                ((WindowManager) context5.getSystemService(WindowManager.class)).getDefaultDisplay().getMetrics(displayMetrics);
                rect2.right = displayMetrics.widthPixels;
                rect2.bottom = displayMetrics.heightPixels;
            }
        }
        Rect rect3 = new Rect();
        View view4 = this.e;
        boolean globalVisibleRect = view4 != null ? view4.getGlobalVisibleRect(rect3) : false;
        Rect rect4 = new Rect();
        View view5 = this.e;
        boolean localVisibleRect = view5 != null ? view5.getLocalVisibleRect(rect4) : false;
        Rect rect5 = new Rect();
        View view6 = this.e;
        if (view6 != null) {
            view6.getHitRect(rect5);
        }
        View view7 = this.e;
        boolean zA = view7 != null ? this.c.a(view7, this.f) : false;
        View view8 = this.e;
        int windowVisibility = view8 != null ? view8.getWindowVisibility() : 8;
        View view9 = this.e;
        Rect rect6 = (view9 == null || (context4 = view9.getContext()) == null) ? new Rect() : defpackage.qg0.c(context4, rect);
        View view10 = this.e;
        boolean zIsAttachedToWindow = view10 != null ? view10.isAttachedToWindow() : false;
        View view11 = this.e;
        Rect rect7 = (view11 == null || (context3 = view11.getContext()) == null) ? new Rect() : defpackage.qg0.c(context3, rect2);
        View view12 = this.e;
        Rect rect8 = (view12 == null || (context2 = view12.getContext()) == null) ? new Rect() : defpackage.qg0.c(context2, rect3);
        View view13 = this.e;
        return new f93(h93Var, zA, windowVisibility, rect6, zIsAttachedToWindow, rect7, rect8, globalVisibleRect, (view13 == null || (context = view13.getContext()) == null) ? new Rect() : defpackage.qg0.c(context, rect4), localVisibleRect, rect5);
    }

    public final void b(h93 h93Var) throws Throwable {
        mk5.d0(defpackage.zv0.a, new em(this, h93Var, null));
        h93 h93Var2 = h93.SCROLL;
        defpackage.kf0 kf0Var = this.a;
        if (h93Var == h93Var2) {
            mk5.T(kf0Var, null, new fm(this, null), 3);
        } else {
            mk5.T(kf0Var, null, new gm(this, null), 3);
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() throws Throwable {
        b(h93.LAYOUT);
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() throws Throwable {
        b(h93.SCROLL);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) throws Throwable {
        view.getClass();
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            this.g = new WeakReference(viewTreeObserver);
            try {
                viewTreeObserver.addOnGlobalLayoutListener(this);
                viewTreeObserver.addOnScrollChangedListener(this);
            } catch (IllegalStateException unused) {
            }
        }
        b(h93.STATE);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) throws Throwable {
        view.getClass();
        b(h93.STATE);
        ViewTreeObserver viewTreeObserver = (ViewTreeObserver) this.g.get();
        if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
            try {
                viewTreeObserver.removeOnGlobalLayoutListener(this);
                viewTreeObserver.removeOnScrollChangedListener(this);
            } catch (IllegalStateException unused) {
            }
        }
        this.g = new WeakReference(null);
    }

    public final void b(View view) {
        this.e = view;
    }

    public final void a() {
        View view = this.e;
        if (view != null) {
            view.removeOnAttachStateChangeListener(this);
        }
        ViewTreeObserver viewTreeObserver = (ViewTreeObserver) this.g.get();
        if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
            try {
                viewTreeObserver.removeOnGlobalLayoutListener(this);
                viewTreeObserver.removeOnScrollChangedListener(this);
            } catch (IllegalStateException unused) {
            }
        }
        this.g = new WeakReference(null);
        this.e = null;
    }

    public static final Object a(hm hmVar, h93 h93Var, defpackage.ee0 ee0Var) {
        f93 f93VarA = hmVar.a(h93Var);
        int i = defpackage.es0.d;
        hmVar.d.getClass();
        long jH = as4.H(SystemClock.elapsedRealtime(), defpackage.gs0.MILLISECONDS);
        h93 h93Var2 = h93.SCROLL;
        y44 y44Var = y44.a;
        if (h93Var == h93Var2 && Boolean.valueOf(f93VarA.b).equals(hmVar.i) && defpackage.es0.c(jH, defpackage.es0.h(hmVar.h, j)) < 0) {
            return y44Var;
        }
        hmVar.i = Boolean.valueOf(f93VarA.b);
        hmVar.h = jH;
        Object objC = hmVar.b.c(f93VarA, ee0Var);
        return objC == defpackage.lf0.a ? objC : y44Var;
    }

    public final void a(View view) throws Throwable {
        view.getClass();
        view.addOnAttachStateChangeListener(this);
        if (view.isAttachedToWindow()) {
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                this.g = new WeakReference(viewTreeObserver);
                try {
                    viewTreeObserver.addOnGlobalLayoutListener(this);
                    viewTreeObserver.addOnScrollChangedListener(this);
                    return;
                } catch (IllegalStateException unused) {
                    return;
                }
            }
            return;
        }
        b(h93.STATE);
    }
}
