package com.google.android.material.behavior;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.accessibility.AccessibilityManager;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.tombayley.volumepanel.R;
import defpackage.bf1;
import defpackage.cf1;
import defpackage.j4;
import defpackage.me0;
import defpackage.ne;
import defpackage.nl1;
import defpackage.pe0;
import defpackage.pk4;
import defpackage.xw;
import defpackage.yg;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class HideViewOnScrollBehavior<V extends View> extends me0 {
    public cf1 a;
    public AccessibilityManager b;
    public bf1 c;
    public int e;
    public int f;
    public TimeInterpolator g;
    public TimeInterpolator h;
    public ViewPropertyAnimator k;
    public final LinkedHashSet d = new LinkedHashSet();
    public int i = 0;
    public int j = 2;

    public HideViewOnScrollBehavior() {
    }

    @Override // defpackage.me0
    public final boolean l(CoordinatorLayout coordinatorLayout, View view, int i) {
        int measuredHeight;
        int i2;
        if (this.b == null) {
            this.b = (AccessibilityManager) view.getContext().getSystemService(AccessibilityManager.class);
        }
        AccessibilityManager accessibilityManager = this.b;
        if (accessibilityManager != null && this.c == null) {
            bf1 bf1Var = new bf1(this, view, 1);
            this.c = bf1Var;
            accessibilityManager.addTouchExplorationStateChangeListener(bf1Var);
            view.addOnAttachStateChangeListener(new ne(5, this));
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i3 = ((pe0) view.getLayoutParams()).c;
        if (i3 == 80 || i3 == 81) {
            w(1);
        } else {
            int absoluteGravity = Gravity.getAbsoluteGravity(i3, i);
            w((absoluteGravity == 3 || absoluteGravity == 19) ? 2 : 0);
        }
        switch (this.a.a) {
            case 0:
                measuredHeight = view.getMeasuredHeight();
                i2 = marginLayoutParams.bottomMargin;
                break;
            case 1:
                measuredHeight = view.getMeasuredWidth();
                i2 = marginLayoutParams.leftMargin;
                break;
            default:
                measuredHeight = view.getMeasuredWidth();
                i2 = marginLayoutParams.rightMargin;
                break;
        }
        this.i = measuredHeight + i2;
        this.e = nl1.J(view.getContext(), R.attr.motionDurationLong2, 225);
        this.f = nl1.J(view.getContext(), R.attr.motionDurationMedium4, 175);
        this.g = nl1.K(view.getContext(), R.attr.motionEasingEmphasizedInterpolator, yg.d);
        this.h = nl1.K(view.getContext(), R.attr.motionEasingEmphasizedInterpolator, yg.c);
        return false;
    }

    @Override // defpackage.me0
    public final void p(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3, int[] iArr) {
        if (i <= 0) {
            if (i < 0) {
                x(view);
                return;
            }
            return;
        }
        if (this.j == 1) {
            return;
        }
        AccessibilityManager accessibilityManager = this.b;
        if (accessibilityManager == null || !accessibilityManager.isTouchExplorationEnabled()) {
            ViewPropertyAnimator viewPropertyAnimator = this.k;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.cancel();
                view.clearAnimation();
            }
            this.j = 1;
            Iterator it = this.d.iterator();
            if (it.hasNext()) {
                throw pk4.i(it);
            }
            this.k = this.a.z(view, this.i).setInterpolator(this.h).setDuration(this.f).setListener(new j4(8, this));
        }
    }

    @Override // defpackage.me0
    public final boolean t(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2) {
        return i == 2;
    }

    public final void w(int i) {
        int i2;
        cf1 cf1Var = this.a;
        if (cf1Var != null) {
            switch (cf1Var.a) {
                case 0:
                    i2 = 1;
                    break;
                case 1:
                    i2 = 2;
                    break;
                default:
                    i2 = 0;
                    break;
            }
            if (i2 == i) {
                return;
            }
        }
        if (i == 0) {
            this.a = new cf1(2);
            return;
        }
        if (i == 1) {
            this.a = new cf1(0);
        } else if (i == 2) {
            this.a = new cf1(1);
        } else {
            xw.l(pk4.l(i, "Invalid view edge position value: ", ". Must be 0, 1 or 2."));
        }
    }

    public final void x(View view) {
        if (this.j == 2) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator = this.k;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            view.clearAnimation();
        }
        this.j = 2;
        Iterator it = this.d.iterator();
        if (it.hasNext()) {
            throw pk4.i(it);
        }
        this.a.getClass();
        this.k = this.a.z(view, 0).setInterpolator(this.g).setDuration(this.e).setListener(new j4(8, this));
    }

    public HideViewOnScrollBehavior(Context context, AttributeSet attributeSet) {
    }
}
