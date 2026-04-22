package defpackage;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.LinearInterpolator;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.google.android.material.snackbar.SnackbarContentLayout;
import com.tombayley.volumepanel.R;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ks {
    public final int a;
    public final int b;
    public final int c;
    public final TimeInterpolator d;
    public final TimeInterpolator e;
    public final TimeInterpolator f;
    public final ViewGroup g;
    public final Context h;
    public final js i;
    public final SnackbarContentLayout j;
    public int k;
    public final fs l;
    public int m;
    public int n;
    public int o;
    public int p;
    public int q;
    public boolean r;
    public final AccessibilityManager s;
    public final hs t = new hs(this);
    public static final bz0 u = yg.b;
    public static final LinearInterpolator v = yg.a;
    public static final bz0 w = yg.d;
    public static final int[] y = {R.attr.snackbarStyle};
    public static final String z = ks.class.getSimpleName();
    public static final Handler x = new Handler(Looper.getMainLooper(), new es());

    public ks(Context context, ViewGroup viewGroup, View view, SnackbarContentLayout snackbarContentLayout) {
        int i = 0;
        this.l = new fs(this, i);
        if (view == null) {
            xw.l("Transient bottom bar must have non-null content");
            throw null;
        }
        if (snackbarContentLayout == null) {
            xw.l("Transient bottom bar must have non-null callback");
            throw null;
        }
        this.g = viewGroup;
        this.j = snackbarContentLayout;
        this.h = context;
        jw.j(context, jw.i, "Theme.AppCompat");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(y);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        js jsVar = (js) layoutInflaterFrom.inflate(resourceId != -1 ? R.layout.mtrl_layout_snackbar : R.layout.design_layout_snackbar, viewGroup, false);
        this.i = jsVar;
        jsVar.setBaseTransientBottomBar(this);
        if (view instanceof SnackbarContentLayout) {
            SnackbarContentLayout snackbarContentLayout2 = (SnackbarContentLayout) view;
            float actionTextColorAlpha = jsVar.getActionTextColorAlpha();
            if (actionTextColorAlpha != 1.0f) {
                snackbarContentLayout2.b.setTextColor(n95.z(n95.A(snackbarContentLayout2.getContext(), k85.C(snackbarContentLayout2, R.attr.colorSurface)), actionTextColorAlpha, snackbarContentLayout2.b.getCurrentTextColor()));
            }
            snackbarContentLayout2.setMaxInlineActionWidth(jsVar.getMaxInlineActionWidth());
        }
        jsVar.addView(view);
        jsVar.setAccessibilityLiveRegion(1);
        jsVar.setImportantForAccessibility(1);
        jsVar.setFitsSystemWindows(true);
        ye2 ye2Var = new ye2(7, this);
        WeakHashMap weakHashMap = s94.a;
        j94.l(jsVar, ye2Var);
        s94.n(jsVar, new gs(i, this));
        this.s = (AccessibilityManager) context.getSystemService("accessibility");
        this.c = nl1.J(context, R.attr.motionDurationLong2, 250);
        this.a = nl1.J(context, R.attr.motionDurationLong2, 150);
        this.b = nl1.J(context, R.attr.motionDurationMedium1, 75);
        this.d = nl1.K(context, R.attr.motionEasingEmphasizedInterpolator, v);
        this.f = nl1.K(context, R.attr.motionEasingEmphasizedInterpolator, w);
        this.e = nl1.K(context, R.attr.motionEasingEmphasizedInterpolator, u);
    }

    public final void a(int i) {
        o14 o14VarA = o14.A();
        hs hsVar = this.t;
        synchronized (o14VarA.b) {
            try {
                if (o14VarA.C(hsVar)) {
                    o14VarA.o((xn3) o14VarA.d, i);
                } else {
                    xn3 xn3Var = (xn3) o14VarA.e;
                    if (xn3Var != null && xn3Var.a.get() == hsVar) {
                        o14VarA.o((xn3) o14VarA.e, i);
                    }
                }
            } finally {
            }
        }
    }

    public final void b() {
        o14 o14VarA = o14.A();
        hs hsVar = this.t;
        synchronized (o14VarA.b) {
            try {
                if (o14VarA.C(hsVar)) {
                    o14VarA.d = null;
                    if (((xn3) o14VarA.e) != null) {
                        o14VarA.R();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        ViewParent parent = this.i.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.i);
        }
    }

    public final void c() {
        o14 o14VarA = o14.A();
        hs hsVar = this.t;
        synchronized (o14VarA.b) {
            try {
                if (o14VarA.C(hsVar)) {
                    o14VarA.L((xn3) o14VarA.d);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d() {
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList;
        boolean z2 = true;
        AccessibilityManager accessibilityManager = this.s;
        if (accessibilityManager != null && ((enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(1)) == null || !enabledAccessibilityServiceList.isEmpty())) {
            z2 = false;
        }
        js jsVar = this.i;
        if (z2) {
            jsVar.post(new fs(this, 2));
            return;
        }
        if (jsVar.getParent() != null) {
            jsVar.setVisibility(0);
        }
        c();
    }

    public final void e() {
        js jsVar = this.i;
        ViewGroup.LayoutParams layoutParams = jsVar.getLayoutParams();
        boolean z2 = layoutParams instanceof ViewGroup.MarginLayoutParams;
        String str = z;
        if (!z2) {
            Log.w(str, "Unable to update margins because layout params are not MarginLayoutParams");
            return;
        }
        if (jsVar.j == null) {
            Log.w(str, "Unable to update margins because original view margins are not set");
            return;
        }
        if (jsVar.getParent() == null) {
            return;
        }
        int i = this.m;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        Rect rect = jsVar.j;
        int i2 = rect.bottom + i;
        int i3 = rect.left + this.n;
        int i4 = rect.right + this.o;
        int i5 = rect.top;
        boolean z3 = (marginLayoutParams.bottomMargin == i2 && marginLayoutParams.leftMargin == i3 && marginLayoutParams.rightMargin == i4 && marginLayoutParams.topMargin == i5) ? false : true;
        if (z3) {
            marginLayoutParams.bottomMargin = i2;
            marginLayoutParams.leftMargin = i3;
            marginLayoutParams.rightMargin = i4;
            marginLayoutParams.topMargin = i5;
            jsVar.requestLayout();
        }
        if ((z3 || this.q != this.p) && Build.VERSION.SDK_INT >= 29 && this.p > 0) {
            ViewGroup.LayoutParams layoutParams2 = jsVar.getLayoutParams();
            if ((layoutParams2 instanceof pe0) && (((pe0) layoutParams2).a instanceof SwipeDismissBehavior)) {
                fs fsVar = this.l;
                jsVar.removeCallbacks(fsVar);
                jsVar.post(fsVar);
            }
        }
    }
}
