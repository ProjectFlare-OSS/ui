package com.google.android.material.sidesheet;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Property;
import android.util.TypedValue;
import android.view.AbsSavedState;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.tombayley.volumepanel.R;
import defpackage.bz0;
import defpackage.f4;
import defpackage.h42;
import defpackage.hv;
import defpackage.j4;
import defpackage.j5;
import defpackage.j52;
import defpackage.j94;
import defpackage.jl3;
import defpackage.k52;
import defpackage.ki4;
import defpackage.kv;
import defpackage.l52;
import defpackage.me0;
import defpackage.mk5;
import defpackage.oi3;
import defpackage.p3;
import defpackage.pe0;
import defpackage.pk4;
import defpackage.q74;
import defpackage.qp;
import defpackage.s94;
import defpackage.so1;
import defpackage.vu1;
import defpackage.x;
import defpackage.xw;
import defpackage.y94;
import defpackage.yg;
import defpackage.zz0;
import defpackage.zz2;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class SideSheetBehavior<V extends View> extends me0 implements h42 {
    public q74 a;
    public final j52 b;
    public final ColorStateList c;
    public final oi3 d;
    public final kv e;
    public final float f;
    public final boolean g;
    public int h;
    public y94 i;
    public boolean j;
    public final float k;
    public int l;
    public int m;
    public int n;
    public int o;
    public WeakReference p;
    public WeakReference q;
    public final int r;
    public VelocityTracker s;
    public l52 t;
    public int u;
    public final LinkedHashSet v;
    public final hv w;

    public SideSheetBehavior(Context context, AttributeSet attributeSet) {
        this.e = new kv(this);
        this.g = true;
        this.h = 5;
        this.k = 0.1f;
        this.r = -1;
        this.v = new LinkedHashSet();
        this.w = new hv(this, 1);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, zz2.C);
        if (typedArrayObtainStyledAttributes.hasValue(3)) {
            this.c = mk5.H(context, typedArrayObtainStyledAttributes, 3);
        }
        if (typedArrayObtainStyledAttributes.hasValue(6)) {
            this.d = oi3.g(context, attributeSet, 0, R.style.Widget_Material3_SideSheet).a();
        }
        if (typedArrayObtainStyledAttributes.hasValue(5)) {
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(5, -1);
            this.r = resourceId;
            WeakReference weakReference = this.q;
            if (weakReference != null) {
                weakReference.clear();
            }
            this.q = null;
            WeakReference weakReference2 = this.p;
            if (weakReference2 != null) {
                View view = (View) weakReference2.get();
                if (resourceId != -1 && view.isLaidOut()) {
                    view.requestLayout();
                }
            }
        }
        oi3 oi3Var = this.d;
        if (oi3Var != null) {
            j52 j52Var = new j52(oi3Var);
            this.b = j52Var;
            j52Var.o(context);
            ColorStateList colorStateList = this.c;
            if (colorStateList != null) {
                this.b.s(colorStateList);
            } else {
                TypedValue typedValue = new TypedValue();
                context.getTheme().resolveAttribute(android.R.attr.colorBackground, typedValue, true);
                this.b.setTint(typedValue.data);
            }
        }
        this.f = typedArrayObtainStyledAttributes.getDimension(2, -1.0f);
        this.g = typedArrayObtainStyledAttributes.getBoolean(4, true);
        typedArrayObtainStyledAttributes.recycle();
        ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }

    public final void A() {
        View view;
        WeakReference weakReference = this.p;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        s94.k(view, 262144);
        s94.i(view, 0);
        s94.k(view, 1048576);
        s94.i(view, 0);
        final int i = 5;
        if (this.h != 5) {
            s94.l(view, p3.k, new f4() { // from class: hl3
                @Override // defpackage.f4
                public final boolean f(View view2) {
                    this.a.w(i);
                    return true;
                }
            });
        }
        final int i2 = 3;
        if (this.h != 3) {
            s94.l(view, p3.j, new f4() { // from class: hl3
                @Override // defpackage.f4
                public final boolean f(View view2) {
                    this.a.w(i2);
                    return true;
                }
            });
        }
    }

    @Override // defpackage.h42
    public final void a() {
        int i;
        final ViewGroup.MarginLayoutParams marginLayoutParams;
        l52 l52Var = this.t;
        if (l52Var == null) {
            return;
        }
        qp qpVar = l52Var.f;
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = null;
        l52Var.f = null;
        int i2 = 5;
        if (qpVar == null || Build.VERSION.SDK_INT < 34) {
            w(5);
            return;
        }
        q74 q74Var = this.a;
        if (q74Var != null && q74Var.y() != 0) {
            i2 = 3;
        }
        j4 j4Var = new j4(11, this);
        WeakReference weakReference = this.q;
        final View view = weakReference != null ? (View) weakReference.get() : null;
        if (view != null && (marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams()) != null) {
            final int iO = this.a.o(marginLayoutParams);
            animatorUpdateListener = new ValueAnimator.AnimatorUpdateListener() { // from class: il3
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    this.a.a.a0(marginLayoutParams, yg.c(iO, valueAnimator.getAnimatedFraction(), 0));
                    view.requestLayout();
                }
            };
        }
        View view2 = l52Var.b;
        boolean z = qpVar.d == 0;
        boolean z2 = (Gravity.getAbsoluteGravity(i2, view2.getLayoutDirection()) & 3) == 3;
        float scaleX = view2.getScaleX() * view2.getWidth();
        ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams;
            i = z2 ? marginLayoutParams2.leftMargin : marginLayoutParams2.rightMargin;
        } else {
            i = 0;
        }
        float f = scaleX + i;
        Property property = View.TRANSLATION_X;
        if (z2) {
            f = -f;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) property, f);
        if (animatorUpdateListener != null) {
            objectAnimatorOfFloat.addUpdateListener(animatorUpdateListener);
        }
        objectAnimatorOfFloat.setInterpolator(new bz0(1));
        objectAnimatorOfFloat.setDuration(yg.c(l52Var.c, qpVar.c, l52Var.d));
        objectAnimatorOfFloat.addListener(new k52(l52Var, z, i2));
        objectAnimatorOfFloat.addListener(j4Var);
        objectAnimatorOfFloat.start();
    }

    @Override // defpackage.h42
    public final void b(qp qpVar) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        l52 l52Var = this.t;
        if (l52Var == null) {
            return;
        }
        q74 q74Var = this.a;
        int i = (q74Var == null || q74Var.y() == 0) ? 5 : 3;
        if (l52Var.f == null) {
            Log.w("MaterialBackHelper", "Must call startBackProgress() before updateBackProgress()");
        }
        qp qpVar2 = l52Var.f;
        l52Var.f = qpVar;
        if (qpVar2 != null) {
            l52Var.a(qpVar.c, qpVar.d == 0, i);
        }
        WeakReference weakReference = this.p;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        View view = (View) this.p.get();
        WeakReference weakReference2 = this.q;
        View view2 = weakReference2 != null ? (View) weakReference2.get() : null;
        if (view2 == null || (marginLayoutParams = (ViewGroup.MarginLayoutParams) view2.getLayoutParams()) == null) {
            return;
        }
        this.a.a0(marginLayoutParams, (int) ((view.getScaleX() * this.l) + this.o));
        view2.requestLayout();
    }

    @Override // defpackage.h42
    public final void c(qp qpVar) {
        l52 l52Var = this.t;
        if (l52Var == null) {
            return;
        }
        l52Var.f = qpVar;
    }

    @Override // defpackage.h42
    public final void d() {
        l52 l52Var = this.t;
        if (l52Var == null) {
            return;
        }
        View view = l52Var.b;
        if (l52Var.f == null) {
            Log.w("MaterialBackHelper", "Must call startBackProgress() and updateBackProgress() before cancelBackProgress()");
        }
        qp qpVar = l52Var.f;
        l52Var.f = null;
        if (qpVar == null) {
            return;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_Y, 1.0f));
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                animatorSet.playTogether(ObjectAnimator.ofFloat(viewGroup.getChildAt(i), (Property<View, Float>) View.SCALE_Y, 1.0f));
            }
        }
        animatorSet.setDuration(l52Var.e);
        animatorSet.start();
    }

    @Override // defpackage.me0
    public final void g(pe0 pe0Var) {
        this.p = null;
        this.i = null;
        this.t = null;
    }

    @Override // defpackage.me0
    public final void j() {
        this.p = null;
        this.i = null;
        this.t = null;
    }

    @Override // defpackage.me0
    public final boolean k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        y94 y94Var;
        VelocityTracker velocityTracker;
        if ((!view.isShown() && s94.f(view) == null) || !this.g) {
            this.j = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0 && (velocityTracker = this.s) != null) {
            velocityTracker.recycle();
            this.s = null;
        }
        if (this.s == null) {
            this.s = VelocityTracker.obtain();
        }
        this.s.addMovement(motionEvent);
        if (actionMasked == 0) {
            this.u = (int) motionEvent.getX();
        } else if ((actionMasked == 1 || actionMasked == 3) && this.j) {
            this.j = false;
            return false;
        }
        return (this.j || (y94Var = this.i) == null || !y94Var.o(motionEvent)) ? false : true;
    }

    @Override // defpackage.me0
    public final boolean l(CoordinatorLayout coordinatorLayout, View view, int i) {
        View view2;
        View view3;
        int iT;
        int i2;
        View viewFindViewById;
        int i3 = 1;
        if (coordinatorLayout.getFitsSystemWindows() && !view.getFitsSystemWindows()) {
            view.setFitsSystemWindows(true);
        }
        WeakReference weakReference = this.p;
        j52 j52Var = this.b;
        int i4 = 0;
        if (weakReference == null) {
            this.p = new WeakReference(view);
            this.t = new l52(view);
            if (j52Var != null) {
                view.setBackground(j52Var);
                float elevation = this.f;
                if (elevation == -1.0f) {
                    elevation = view.getElevation();
                }
                j52Var.r(elevation);
            } else {
                ColorStateList colorStateList = this.c;
                if (colorStateList != null) {
                    WeakHashMap weakHashMap = s94.a;
                    j94.i(view, colorStateList);
                }
            }
            int i5 = this.h == 5 ? 4 : 0;
            if (view.getVisibility() != i5) {
                view.setVisibility(i5);
            }
            A();
            if (view.getImportantForAccessibility() == 0) {
                view.setImportantForAccessibility(1);
            }
            if (s94.f(view) == null) {
                s94.o(view, view.getResources().getString(R.string.side_sheet_accessibility_pane_title));
            }
        }
        int i6 = Gravity.getAbsoluteGravity(((pe0) view.getLayoutParams()).c, i) == 3 ? 1 : 0;
        q74 q74Var = this.a;
        if (q74Var == null || q74Var.y() != i6) {
            pe0 pe0Var = null;
            oi3 oi3Var = this.d;
            if (i6 == 0) {
                this.a = new vu1(this, i3);
                if (oi3Var != null) {
                    WeakReference weakReference2 = this.p;
                    if (weakReference2 != null && (view3 = (View) weakReference2.get()) != null && (view3.getLayoutParams() instanceof pe0)) {
                        pe0Var = (pe0) view3.getLayoutParams();
                    }
                    if (pe0Var == null || ((ViewGroup.MarginLayoutParams) pe0Var).rightMargin <= 0) {
                        j5 j5VarJ = oi3Var.j();
                        j5VarJ.f = new x(0.0f);
                        j5VarJ.g = new x(0.0f);
                        oi3 oi3VarA = j5VarJ.a();
                        if (j52Var != null) {
                            j52Var.setShapeAppearanceModel(oi3VarA);
                        }
                    }
                }
            } else {
                if (i6 != 1) {
                    xw.l(pk4.l(i6, "Invalid sheet edge position value: ", ". Must be 0 or 1."));
                    return false;
                }
                this.a = new vu1(this, i4);
                if (oi3Var != null) {
                    WeakReference weakReference3 = this.p;
                    if (weakReference3 != null && (view2 = (View) weakReference3.get()) != null && (view2.getLayoutParams() instanceof pe0)) {
                        pe0Var = (pe0) view2.getLayoutParams();
                    }
                    if (pe0Var == null || ((ViewGroup.MarginLayoutParams) pe0Var).leftMargin <= 0) {
                        j5 j5VarJ2 = oi3Var.j();
                        j5VarJ2.e = new x(0.0f);
                        j5VarJ2.h = new x(0.0f);
                        oi3 oi3VarA2 = j5VarJ2.a();
                        if (j52Var != null) {
                            j52Var.setShapeAppearanceModel(oi3VarA2);
                        }
                    }
                }
            }
        }
        if (this.i == null) {
            this.i = new y94(coordinatorLayout.getContext(), coordinatorLayout, this.w);
        }
        int iT2 = this.a.t(view);
        coordinatorLayout.r(view, i);
        this.m = coordinatorLayout.getWidth();
        this.n = this.a.u(coordinatorLayout);
        this.l = view.getWidth();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        this.o = marginLayoutParams != null ? this.a.d(marginLayoutParams) : 0;
        int i7 = this.h;
        if (i7 == 1 || i7 == 2) {
            iT = iT2 - this.a.t(view);
        } else if (i7 == 3) {
            iT = 0;
        } else {
            if (i7 != 5) {
                zz0.e(this.h, "Unexpected value: ");
                return false;
            }
            iT = this.a.q();
        }
        WeakHashMap weakHashMap2 = s94.a;
        view.offsetLeftAndRight(iT);
        if (this.q == null && (i2 = this.r) != -1 && (viewFindViewById = coordinatorLayout.findViewById(i2)) != null) {
            this.q = new WeakReference(viewFindViewById);
        }
        Iterator it = this.v.iterator();
        while (it.hasNext()) {
            if (it.next() != null) {
                ki4.p();
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.me0
    public final boolean m(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i, coordinatorLayout.getPaddingRight() + coordinatorLayout.getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i3, coordinatorLayout.getPaddingBottom() + coordinatorLayout.getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, marginLayoutParams.height));
        return true;
    }

    @Override // defpackage.me0
    public final void r(View view, Parcelable parcelable) {
        int i = ((jl3) parcelable).c;
        if (i == 1 || i == 2) {
            i = 5;
        }
        this.h = i;
    }

    @Override // defpackage.me0
    public final Parcelable s(View view) {
        AbsSavedState absSavedState = View.BaseSavedState.EMPTY_STATE;
        return new jl3(this);
    }

    @Override // defpackage.me0
    public final boolean v(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        if (!view.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.h == 1 && actionMasked == 0) {
            return true;
        }
        if (y()) {
            this.i.i(motionEvent);
        }
        if (actionMasked == 0 && (velocityTracker = this.s) != null) {
            velocityTracker.recycle();
            this.s = null;
        }
        if (this.s == null) {
            this.s = VelocityTracker.obtain();
        }
        this.s.addMovement(motionEvent);
        if (y() && actionMasked == 2 && !this.j && y()) {
            float fAbs = Math.abs(this.u - motionEvent.getX());
            y94 y94Var = this.i;
            if (fAbs > y94Var.b) {
                y94Var.b(view, motionEvent.getPointerId(motionEvent.getActionIndex()));
            }
        }
        return !this.j;
    }

    public final void w(int i) {
        if (i == 1 || i == 2) {
            throw new IllegalArgumentException(pk4.p(new StringBuilder("STATE_"), i == 1 ? "DRAGGING" : "SETTLING", " should not be set externally."));
        }
        WeakReference weakReference = this.p;
        if (weakReference == null || weakReference.get() == null) {
            x(i);
            return;
        }
        View view = (View) this.p.get();
        so1 so1Var = new so1(i, 7, this);
        ViewParent parent = view.getParent();
        if (parent != null && parent.isLayoutRequested() && view.isAttachedToWindow()) {
            view.post(so1Var);
        } else {
            so1Var.run();
        }
    }

    public final void x(int i) {
        View view;
        if (this.h == i) {
            return;
        }
        this.h = i;
        WeakReference weakReference = this.p;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        int i2 = this.h == 5 ? 4 : 0;
        if (view.getVisibility() != i2) {
            view.setVisibility(i2);
        }
        Iterator it = this.v.iterator();
        if (it.hasNext()) {
            throw pk4.i(it);
        }
        A();
    }

    public final boolean y() {
        if (this.i != null) {
            return this.g || this.h == 1;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x002b, code lost:
    
        if (r1.n(r0, r3.getTop()) != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0049, code lost:
    
        if (r3 != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x004b, code lost:
    
        x(2);
        r2.e.a(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0054, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void z(android.view.View r3, int r4, boolean r5) {
        /*
            r2 = this;
            r0 = 3
            if (r4 == r0) goto L17
            r0 = 5
            if (r4 != r0) goto Ld
            q74 r0 = r2.a
            int r0 = r0.q()
            goto L1d
        Ld:
            java.lang.String r2 = "Invalid state to get outer edge offset: "
            java.lang.String r2 = defpackage.pk4.k(r4, r2)
            defpackage.xw.l(r2)
            return
        L17:
            q74 r0 = r2.a
            int r0 = r0.p()
        L1d:
            y94 r1 = r2.i
            if (r1 == 0) goto L55
            if (r5 == 0) goto L2e
            int r3 = r3.getTop()
            boolean r3 = r1.n(r0, r3)
            if (r3 == 0) goto L55
            goto L4b
        L2e:
            int r5 = r3.getTop()
            r1.r = r3
            r3 = -1
            r1.c = r3
            r3 = 0
            boolean r3 = r1.h(r0, r5, r3, r3)
            if (r3 != 0) goto L49
            int r5 = r1.a
            if (r5 != 0) goto L49
            android.view.View r5 = r1.r
            if (r5 == 0) goto L49
            r5 = 0
            r1.r = r5
        L49:
            if (r3 == 0) goto L55
        L4b:
            r3 = 2
            r2.x(r3)
            kv r2 = r2.e
            r2.a(r4)
            return
        L55:
            r2.x(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.sidesheet.SideSheetBehavior.z(android.view.View, int, boolean):void");
    }

    public SideSheetBehavior() {
        this.e = new kv(this);
        this.g = true;
        this.h = 5;
        this.k = 0.1f;
        this.r = -1;
        this.v = new LinkedHashSet();
        this.w = new hv(this, 1);
    }
}
