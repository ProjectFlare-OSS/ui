package com.google.android.material.bottomsheet;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Property;
import android.util.SparseIntArray;
import android.util.TypedValue;
import android.view.AbsSavedState;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.tombayley.volumepanel.R;
import defpackage.bz0;
import defpackage.c3;
import defpackage.d3;
import defpackage.dy2;
import defpackage.fv;
import defpackage.gl1;
import defpackage.gv;
import defpackage.h42;
import defpackage.hv;
import defpackage.iv;
import defpackage.j4;
import defpackage.j52;
import defpackage.j94;
import defpackage.jv;
import defpackage.kv;
import defpackage.l42;
import defpackage.me0;
import defpackage.mk5;
import defpackage.oi3;
import defpackage.os0;
import defpackage.p3;
import defpackage.pe0;
import defpackage.pk4;
import defpackage.ps3;
import defpackage.qp;
import defpackage.rj;
import defpackage.s94;
import defpackage.xw;
import defpackage.y75;
import defpackage.y94;
import defpackage.yg;
import defpackage.zz2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class BottomSheetBehavior<V extends View> extends me0 implements h42 {
    public boolean A;
    public final kv B;
    public final ValueAnimator C;
    public final int D;
    public int E;
    public int F;
    public final float G;
    public int H;
    public final float I;
    public boolean J;
    public boolean K;
    public final boolean L;
    public final boolean M;
    public boolean N;
    public int O;
    public y94 P;
    public boolean Q;
    public int R;
    public boolean S;
    public final float T;
    public int U;
    public int V;
    public int W;
    public WeakReference X;
    public final ArrayList Y;
    public final ArrayList Z;
    public final int a;
    public VelocityTracker a0;
    public boolean b;
    public l42 b0;
    public final float c;
    public int c0;
    public final int d;
    public int d0;
    public final boolean e;
    public WeakReference e0;
    public int f;
    public boolean f0;
    public boolean g;
    public HashMap g0;
    public int h;
    public final SparseIntArray h0;
    public final int i;
    public final SparseIntArray i0;
    public final j52 j;
    public final SparseIntArray j0;
    public final ColorStateList k;
    public final hv k0;
    public final int l;
    public final int m;
    public int n;
    public final boolean o;
    public final boolean p;
    public final boolean q;
    public final boolean r;
    public final boolean s;
    public final boolean t;
    public final boolean u;
    public final boolean v;
    public int w;
    public int x;
    public final boolean y;
    public final oi3 z;

    public BottomSheetBehavior(Context context, AttributeSet attributeSet) {
        int i;
        int i2 = 0;
        this.a = 0;
        this.b = true;
        this.l = -1;
        this.m = -1;
        this.B = new kv(this);
        this.G = 0.5f;
        this.I = -1.0f;
        this.L = true;
        this.M = true;
        this.O = 4;
        this.T = 0.1f;
        this.Y = new ArrayList();
        this.Z = new ArrayList();
        this.d0 = -1;
        this.h0 = new SparseIntArray();
        this.i0 = new SparseIntArray();
        this.j0 = new SparseIntArray();
        this.k0 = new hv(this, i2);
        this.i = context.getResources().getDimensionPixelSize(R.dimen.mtrl_min_touch_target_size);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, zz2.d);
        if (typedArrayObtainStyledAttributes.hasValue(3)) {
            this.k = mk5.H(context, typedArrayObtainStyledAttributes, 3);
        }
        if (typedArrayObtainStyledAttributes.hasValue(23)) {
            this.z = oi3.g(context, attributeSet, R.attr.bottomSheetStyle, R.style.Widget_Design_BottomSheet_Modal).a();
        }
        oi3 oi3Var = this.z;
        if (oi3Var != null) {
            j52 j52Var = new j52(oi3Var);
            this.j = j52Var;
            j52Var.o(context);
            ColorStateList colorStateList = this.k;
            if (colorStateList != null) {
                this.j.s(colorStateList);
            } else {
                TypedValue typedValue = new TypedValue();
                context.getTheme().resolveAttribute(android.R.attr.colorBackground, typedValue, true);
                this.j.setTint(typedValue.data);
            }
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(y(), 1.0f);
        this.C = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(500L);
        this.C.addUpdateListener(new fv(i2, this));
        this.I = typedArrayObtainStyledAttributes.getDimension(2, -1.0f);
        if (typedArrayObtainStyledAttributes.hasValue(0)) {
            this.l = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -1);
        }
        if (typedArrayObtainStyledAttributes.hasValue(1)) {
            this.m = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, -1);
        }
        TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes.peekValue(11);
        if (typedValuePeekValue == null || (i = typedValuePeekValue.data) != -1) {
            L(typedArrayObtainStyledAttributes.getDimensionPixelSize(11, -1));
        } else {
            L(i);
        }
        K(typedArrayObtainStyledAttributes.getBoolean(9, false));
        this.o = typedArrayObtainStyledAttributes.getBoolean(15, false);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(7, true);
        if (this.b != z) {
            this.b = z;
            if (this.X != null) {
                x();
            }
            N((this.b && this.O == 6) ? 3 : this.O);
            R(this.O, true);
            Q();
        }
        this.K = typedArrayObtainStyledAttributes.getBoolean(14, false);
        this.L = typedArrayObtainStyledAttributes.getBoolean(4, true);
        this.M = typedArrayObtainStyledAttributes.getBoolean(5, true);
        this.a = typedArrayObtainStyledAttributes.getInt(12, 0);
        float f = typedArrayObtainStyledAttributes.getFloat(8, 0.5f);
        if (f <= 0.0f || f >= 1.0f) {
            xw.l("ratio must be a float value between 0 and 1");
            throw null;
        }
        this.G = f;
        if (this.X != null) {
            this.F = (int) ((1.0f - f) * this.W);
        }
        TypedValue typedValuePeekValue2 = typedArrayObtainStyledAttributes.peekValue(6);
        if (typedValuePeekValue2 == null || typedValuePeekValue2.type != 16) {
            int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(6, 0);
            if (dimensionPixelOffset < 0) {
                xw.l("offset must be greater than or equal to 0");
                throw null;
            }
            this.D = dimensionPixelOffset;
            R(this.O, true);
        } else {
            int i3 = typedValuePeekValue2.data;
            if (i3 < 0) {
                xw.l("offset must be greater than or equal to 0");
                throw null;
            }
            this.D = i3;
            R(this.O, true);
        }
        this.d = typedArrayObtainStyledAttributes.getInt(13, 500);
        this.e = typedArrayObtainStyledAttributes.getBoolean(10, false);
        this.p = typedArrayObtainStyledAttributes.getBoolean(19, false);
        this.q = typedArrayObtainStyledAttributes.getBoolean(20, false);
        this.r = typedArrayObtainStyledAttributes.getBoolean(21, false);
        this.s = typedArrayObtainStyledAttributes.getBoolean(22, true);
        this.t = typedArrayObtainStyledAttributes.getBoolean(16, false);
        this.u = typedArrayObtainStyledAttributes.getBoolean(17, false);
        this.v = typedArrayObtainStyledAttributes.getBoolean(18, false);
        this.y = typedArrayObtainStyledAttributes.getBoolean(25, true);
        typedArrayObtainStyledAttributes.recycle();
        this.c = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }

    public static View B(View view) {
        if (view.getVisibility() != 0) {
            return null;
        }
        if (view.isNestedScrollingEnabled()) {
            return view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View viewB = B(viewGroup.getChildAt(i));
            if (viewB != null) {
                return viewB;
            }
        }
        return null;
    }

    public static BottomSheetBehavior C(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof pe0)) {
            xw.l("The view is not a child of CoordinatorLayout");
            return null;
        }
        me0 me0Var = ((pe0) layoutParams).a;
        if (me0Var instanceof BottomSheetBehavior) {
            return (BottomSheetBehavior) me0Var;
        }
        xw.l("The view is not associated with BottomSheetBehavior");
        return null;
    }

    public static int D(int i, int i2, int i3, int i4) {
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, i2, i4);
        if (i3 == -1) {
            return childMeasureSpec;
        }
        int mode = View.MeasureSpec.getMode(childMeasureSpec);
        int size = View.MeasureSpec.getSize(childMeasureSpec);
        if (mode == 1073741824) {
            return View.MeasureSpec.makeMeasureSpec(Math.min(size, i3), 1073741824);
        }
        if (size != 0) {
            i3 = Math.min(size, i3);
        }
        return View.MeasureSpec.makeMeasureSpec(i3, Integer.MIN_VALUE);
    }

    public final void A(int i) {
        View view = (View) this.X.get();
        if (view != null) {
            ArrayList arrayList = this.Z;
            if (arrayList.isEmpty()) {
                return;
            }
            int i2 = this.H;
            if (i <= i2 && i2 != E()) {
                E();
            }
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                ((iv) arrayList.get(i3)).b(view);
            }
        }
    }

    public final int E() {
        if (this.b) {
            return this.E;
        }
        return Math.max(this.D, this.s ? 0 : this.x);
    }

    public final int F(int i) {
        if (i == 3) {
            return E();
        }
        if (i == 4) {
            return this.H;
        }
        if (i == 5) {
            return this.W;
        }
        if (i == 6) {
            return this.F;
        }
        xw.l(pk4.k(i, "Invalid state to get top offset: "));
        return 0;
    }

    public final boolean G() {
        WeakReference weakReference = this.X;
        if (weakReference != null && weakReference.get() != null) {
            int[] iArr = new int[2];
            ((View) this.X.get()).getLocationOnScreen(iArr);
            if (iArr[1] == 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean H(View view) {
        ArrayList arrayList = this.Y;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (((WeakReference) obj).get() == view) {
                return true;
            }
        }
        return false;
    }

    public final void I(View view) {
        if (view.getVisibility() != 0) {
            return;
        }
        if (view.isNestedScrollingEnabled()) {
            this.Y.add(new WeakReference(view));
        } else if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                I(viewGroup.getChildAt(i));
            }
        }
    }

    public final void J() {
        this.c0 = -1;
        this.d0 = -1;
        this.e0 = null;
        VelocityTracker velocityTracker = this.a0;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.a0 = null;
        }
    }

    public final void K(boolean z) {
        if (this.J != z) {
            this.J = z;
            if (!z && this.O == 5) {
                M(4);
            }
            Q();
        }
    }

    public final void L(int i) {
        boolean z = this.g;
        if (i == -1) {
            if (z) {
                return;
            } else {
                this.g = true;
            }
        } else {
            if (!z && this.f == i) {
                return;
            }
            this.g = false;
            this.f = Math.max(0, i);
        }
        T();
    }

    public final void M(int i) {
        if (i == 1 || i == 2) {
            throw new IllegalArgumentException(pk4.p(new StringBuilder("STATE_"), i == 1 ? "DRAGGING" : "SETTLING", " should not be set externally."));
        }
        if (!this.J && i == 5) {
            Log.w("BottomSheetBehavior", "Cannot set state: " + i);
            return;
        }
        int i2 = (i == 6 && this.b && F(i) <= this.E) ? 3 : i;
        WeakReference weakReference = this.X;
        if (weakReference == null || weakReference.get() == null) {
            N(i);
            return;
        }
        View view = (View) this.X.get();
        rj rjVar = new rj(this, view, i2);
        ViewParent parent = view.getParent();
        if (parent != null && parent.isLayoutRequested() && view.isAttachedToWindow()) {
            view.post(rjVar);
        } else {
            rjVar.run();
        }
    }

    public final void N(int i) {
        View view;
        if (this.O == i) {
            return;
        }
        this.O = i;
        if (i != 4 && i != 3 && i != 6) {
            boolean z = this.J;
        }
        WeakReference weakReference = this.X;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        int i2 = 0;
        if (i == 3) {
            S(true);
        } else if (i == 6 || i == 5 || i == 4) {
            S(false);
        }
        R(i, true);
        while (true) {
            ArrayList arrayList = this.Z;
            if (i2 >= arrayList.size()) {
                Q();
                return;
            } else {
                ((iv) arrayList.get(i2)).c(view, i);
                i2++;
            }
        }
    }

    public final boolean O(View view, float f) {
        if (this.K) {
            return true;
        }
        if (view.getTop() < this.H) {
            return false;
        }
        return Math.abs(((f * this.T) + ((float) view.getTop())) - ((float) this.H)) / ((float) z()) > 0.5f;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0030, code lost:
    
        if (r3 != false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0032, code lost:
    
        N(2);
        R(r4, true);
        r2.B.a(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003f, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0012, code lost:
    
        if (r1.n(r3.getLeft(), r0) != false) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void P(android.view.View r3, int r4, boolean r5) {
        /*
            r2 = this;
            int r0 = r2.F(r4)
            y94 r1 = r2.P
            if (r1 == 0) goto L40
            if (r5 == 0) goto L15
            int r3 = r3.getLeft()
            boolean r3 = r1.n(r3, r0)
            if (r3 == 0) goto L40
            goto L32
        L15:
            int r5 = r3.getLeft()
            r1.r = r3
            r3 = -1
            r1.c = r3
            r3 = 0
            boolean r3 = r1.h(r5, r0, r3, r3)
            if (r3 != 0) goto L30
            int r5 = r1.a
            if (r5 != 0) goto L30
            android.view.View r5 = r1.r
            if (r5 == 0) goto L30
            r5 = 0
            r1.r = r5
        L30:
            if (r3 == 0) goto L40
        L32:
            r3 = 2
            r2.N(r3)
            r3 = 1
            r2.R(r4, r3)
            kv r2 = r2.B
            r2.a(r4)
            return
        L40:
            r2.N(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.bottomsheet.BottomSheetBehavior.P(android.view.View, int, boolean):void");
    }

    public final void Q() {
        View view;
        WeakReference weakReference = this.X;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        s94.k(view, 1048576);
        s94.i(view, 0);
        s94.k(view, 524288);
        s94.i(view, 0);
        s94.k(view, 262144);
        s94.i(view, 0);
        SparseIntArray sparseIntArray = this.i0;
        int i = sparseIntArray.get(0, -1);
        if (i != -1) {
            s94.k(view, i);
            s94.i(view, 0);
            sparseIntArray.delete(0);
        }
        SparseIntArray sparseIntArray2 = this.h0;
        int i2 = sparseIntArray2.get(0, -1);
        if (i2 != -1) {
            s94.k(view, i2);
            s94.i(view, 0);
            sparseIntArray2.delete(0);
        }
        SparseIntArray sparseIntArray3 = this.j0;
        int i3 = sparseIntArray3.get(0, -1);
        if (i3 != -1) {
            s94.k(view, i3);
            s94.i(view, 0);
            sparseIntArray3.delete(0);
        }
        if (!this.b && this.O != 6) {
            sparseIntArray2.put(0, w(view, R.string.bottomsheet_action_expand_halfway, 6));
        }
        int i4 = 3;
        if (this.J) {
            int i5 = 5;
            if (this.O != 5) {
                s94.l(view, p3.k, new y75(i5, i4, this));
            }
        }
        int i6 = this.O;
        if (i6 == 3) {
            sparseIntArray3.put(0, w(view, R.string.bottomsheet_action_collapse, 4));
            return;
        }
        if (i6 == 4) {
            sparseIntArray.put(0, w(view, R.string.bottomsheet_action_expand, 3));
        } else {
            if (i6 != 6) {
                return;
            }
            sparseIntArray3.put(0, w(view, R.string.bottomsheet_action_collapse, 4));
            sparseIntArray.put(0, w(view, R.string.bottomsheet_action_expand, 3));
        }
    }

    public final void R(int i, boolean z) {
        j52 j52Var;
        if (i == 2) {
            return;
        }
        boolean z2 = this.O == 3 && (this.y || G());
        if (this.A == z2 || (j52Var = this.j) == null) {
            return;
        }
        this.A = z2;
        ValueAnimator valueAnimator = this.C;
        if (!z || valueAnimator == null) {
            if (valueAnimator != null && valueAnimator.isRunning()) {
                valueAnimator.cancel();
            }
            j52Var.t(this.A ? y() : 1.0f);
            return;
        }
        if (valueAnimator.isRunning()) {
            valueAnimator.reverse();
        } else {
            valueAnimator.setFloatValues(j52Var.b.j, z2 ? y() : 1.0f);
            valueAnimator.start();
        }
    }

    public final void S(boolean z) {
        WeakReference weakReference = this.X;
        if (weakReference == null) {
            return;
        }
        ViewParent parent = ((View) weakReference.get()).getParent();
        if (parent instanceof CoordinatorLayout) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
            int childCount = coordinatorLayout.getChildCount();
            if (z) {
                if (this.g0 != null) {
                    return;
                } else {
                    this.g0 = new HashMap(childCount);
                }
            }
            for (int i = 0; i < childCount; i++) {
                View childAt = coordinatorLayout.getChildAt(i);
                if (childAt != this.X.get() && z) {
                    this.g0.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                }
            }
            if (z) {
                return;
            }
            this.g0 = null;
        }
    }

    public final void T() {
        View view;
        if (this.X != null) {
            x();
            if (this.O != 4 || (view = (View) this.X.get()) == null) {
                return;
            }
            view.requestLayout();
        }
    }

    @Override // defpackage.h42
    public final void a() {
        l42 l42Var = this.b0;
        if (l42Var == null) {
            return;
        }
        int i = l42Var.d;
        int i2 = l42Var.c;
        qp qpVar = l42Var.f;
        l42Var.f = null;
        if (qpVar != null) {
            float f = qpVar.c;
            if (Build.VERSION.SDK_INT >= 34) {
                if (!this.J) {
                    AnimatorSet animatorSetA = l42Var.a();
                    animatorSetA.setDuration(yg.c(i2, f, i));
                    animatorSetA.start();
                    M(4);
                    return;
                }
                j4 j4Var = new j4(3, this);
                View view = l42Var.b;
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, view.getScaleY() * view.getHeight());
                objectAnimatorOfFloat.setInterpolator(new bz0(1));
                objectAnimatorOfFloat.setDuration(yg.c(i2, f, i));
                objectAnimatorOfFloat.addListener(new j4(10, l42Var));
                objectAnimatorOfFloat.addListener(j4Var);
                objectAnimatorOfFloat.start();
                return;
            }
        }
        M(this.J ? 5 : 4);
    }

    @Override // defpackage.h42
    public final void b(qp qpVar) {
        l42 l42Var = this.b0;
        if (l42Var == null) {
            return;
        }
        if (l42Var.f == null) {
            Log.w("MaterialBackHelper", "Must call startBackProgress() before updateBackProgress()");
        }
        qp qpVar2 = l42Var.f;
        l42Var.f = qpVar;
        if (qpVar2 == null) {
            return;
        }
        l42Var.b(qpVar.c);
    }

    @Override // defpackage.h42
    public final void c(qp qpVar) {
        l42 l42Var = this.b0;
        if (l42Var == null) {
            return;
        }
        l42Var.f = qpVar;
    }

    @Override // defpackage.h42
    public final void d() {
        l42 l42Var = this.b0;
        if (l42Var == null) {
            return;
        }
        if (l42Var.f == null) {
            Log.w("MaterialBackHelper", "Must call startBackProgress() and updateBackProgress() before cancelBackProgress()");
        }
        qp qpVar = l42Var.f;
        l42Var.f = null;
        if (qpVar == null) {
            return;
        }
        AnimatorSet animatorSetA = l42Var.a();
        animatorSetA.setDuration(l42Var.e);
        animatorSetA.start();
    }

    @Override // defpackage.me0
    public final void g(pe0 pe0Var) {
        this.X = null;
        this.P = null;
        this.b0 = null;
    }

    @Override // defpackage.me0
    public final void j() {
        this.X = null;
        this.P = null;
        this.b0 = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x011d  */
    @Override // defpackage.me0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean k(androidx.coordinatorlayout.widget.CoordinatorLayout r18, android.view.View r19, android.view.MotionEvent r20) {
        /*
            Method dump skipped, instruction units count: 317
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.bottomsheet.BottomSheetBehavior.k(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.MotionEvent):boolean");
    }

    @Override // defpackage.me0
    public final boolean l(CoordinatorLayout coordinatorLayout, View view, int i) {
        if (coordinatorLayout.getFitsSystemWindows() && !view.getFitsSystemWindows()) {
            view.setFitsSystemWindows(true);
        }
        int i2 = 0;
        if (this.X == null) {
            this.h = coordinatorLayout.getResources().getDimensionPixelSize(R.dimen.design_bottom_sheet_peek_height_min);
            boolean z = (Build.VERSION.SDK_INT < 29 || this.o || this.g) ? false : true;
            if (this.p || this.q || this.r || this.t || this.u || this.v || z) {
                gv gvVar = new gv(this, z);
                int paddingStart = view.getPaddingStart();
                view.getPaddingTop();
                int paddingEnd = view.getPaddingEnd();
                int paddingBottom = view.getPaddingBottom();
                os0 os0Var = new os0();
                os0Var.a = paddingStart;
                os0Var.b = paddingEnd;
                os0Var.c = paddingBottom;
                ps3 ps3Var = new ps3(10, gvVar, os0Var);
                WeakHashMap weakHashMap = s94.a;
                j94.l(view, ps3Var);
                if (view.isAttachedToWindow()) {
                    view.requestApplyInsets();
                } else {
                    view.addOnAttachStateChangeListener(new dy2(2));
                }
            }
            s94.p(view, new gl1(view));
            this.X = new WeakReference(view);
            this.b0 = new l42(view);
            j52 j52Var = this.j;
            if (j52Var != null) {
                view.setBackground(j52Var);
                float elevation = this.I;
                if (elevation == -1.0f) {
                    elevation = view.getElevation();
                }
                j52Var.r(elevation);
            } else {
                ColorStateList colorStateList = this.k;
                if (colorStateList != null) {
                    j94.i(view, colorStateList);
                }
            }
            Q();
            if (view.getImportantForAccessibility() == 0) {
                view.setImportantForAccessibility(1);
            }
        }
        if (this.P == null) {
            this.P = new y94(coordinatorLayout.getContext(), coordinatorLayout, this.k0);
        }
        int top = view.getTop();
        coordinatorLayout.r(view, i);
        this.V = coordinatorLayout.getWidth();
        this.W = coordinatorLayout.getHeight();
        int height = view.getHeight();
        this.U = height;
        int iMin = this.W;
        int i3 = iMin - height;
        int i4 = this.x;
        if (i3 < i4) {
            boolean z2 = this.s;
            int i5 = this.m;
            if (z2) {
                if (i5 != -1) {
                    iMin = Math.min(iMin, i5);
                }
                this.U = iMin;
            } else {
                int iMin2 = iMin - i4;
                if (i5 != -1) {
                    iMin2 = Math.min(iMin2, i5);
                }
                this.U = iMin2;
            }
        }
        this.E = Math.max(0, this.W - this.U);
        this.F = (int) ((1.0f - this.G) * this.W);
        x();
        int i6 = this.O;
        if (i6 == 3) {
            int iE = E();
            WeakHashMap weakHashMap2 = s94.a;
            view.offsetTopAndBottom(iE);
        } else if (i6 == 6) {
            int i7 = this.F;
            WeakHashMap weakHashMap3 = s94.a;
            view.offsetTopAndBottom(i7);
        } else if (this.J && i6 == 5) {
            int i8 = this.W;
            WeakHashMap weakHashMap4 = s94.a;
            view.offsetTopAndBottom(i8);
        } else if (i6 == 4) {
            int i9 = this.H;
            WeakHashMap weakHashMap5 = s94.a;
            view.offsetTopAndBottom(i9);
        } else if (i6 == 1 || i6 == 2) {
            int top2 = top - view.getTop();
            WeakHashMap weakHashMap6 = s94.a;
            view.offsetTopAndBottom(top2);
        }
        R(this.O, false);
        ArrayList arrayList = this.Y;
        arrayList.clear();
        if (this.e) {
            I(view);
        } else {
            arrayList.add(new WeakReference(B(view)));
        }
        while (true) {
            ArrayList arrayList2 = this.Z;
            if (i2 >= arrayList2.size()) {
                return true;
            }
            ((iv) arrayList2.get(i2)).a(view);
            i2++;
        }
    }

    @Override // defpackage.me0
    public final boolean m(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(D(i, coordinatorLayout.getPaddingRight() + coordinatorLayout.getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, this.l, marginLayoutParams.width), D(i3, coordinatorLayout.getPaddingBottom() + coordinatorLayout.getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, this.m, marginLayoutParams.height));
        return true;
    }

    @Override // defpackage.me0
    public final boolean n(View view) {
        ArrayList arrayList = this.Y;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                break;
            }
            Object obj = arrayList.get(i);
            i++;
            if (((WeakReference) obj).get() != null) {
                if (!H(view) || this.O == 3 || this.N) {
                    break;
                }
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.me0
    public final void o(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2, int[] iArr, int i3) {
        boolean zH;
        if (i3 != 1 && (zH = H(view2))) {
            int top = view.getTop();
            int i4 = top - i2;
            boolean z = this.L;
            boolean z2 = this.M;
            if (i2 > 0) {
                if (!this.S && !z2 && zH && view2.canScrollVertically(1)) {
                    this.N = true;
                    return;
                }
                if (i4 < E()) {
                    int iE = top - E();
                    iArr[1] = iE;
                    WeakHashMap weakHashMap = s94.a;
                    view.offsetTopAndBottom(-iE);
                    N(3);
                } else {
                    if (!z) {
                        return;
                    }
                    iArr[1] = i2;
                    WeakHashMap weakHashMap2 = s94.a;
                    view.offsetTopAndBottom(-i2);
                    N(1);
                }
            } else if (i2 < 0) {
                boolean zCanScrollVertically = view2.canScrollVertically(-1);
                if (!this.S && !z2 && zH && zCanScrollVertically) {
                    this.N = true;
                    return;
                }
                if (!zCanScrollVertically) {
                    int i5 = this.H;
                    if (i4 > i5 && !this.J) {
                        int i6 = top - i5;
                        iArr[1] = i6;
                        WeakHashMap weakHashMap3 = s94.a;
                        view.offsetTopAndBottom(-i6);
                        N(4);
                    } else {
                        if (!z) {
                            return;
                        }
                        iArr[1] = i2;
                        WeakHashMap weakHashMap4 = s94.a;
                        view.offsetTopAndBottom(-i2);
                        N(1);
                    }
                }
            }
            A(view.getTop());
            this.R = i2;
            this.S = true;
            this.N = false;
        }
    }

    @Override // defpackage.me0
    public final void p(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3, int[] iArr) {
    }

    @Override // defpackage.me0
    public final void r(View view, Parcelable parcelable) {
        jv jvVar = (jv) parcelable;
        int i = this.a;
        if (i != 0) {
            if (i == -1 || (i & 1) == 1) {
                this.f = jvVar.d;
            }
            if (i == -1 || (i & 2) == 2) {
                this.b = jvVar.e;
            }
            if (i == -1 || (i & 4) == 4) {
                this.J = jvVar.f;
            }
            if (i == -1 || (i & 8) == 8) {
                this.K = jvVar.g;
            }
        }
        int i2 = jvVar.c;
        if (i2 == 1 || i2 == 2) {
            this.O = 4;
        } else {
            this.O = i2;
        }
    }

    @Override // defpackage.me0
    public final Parcelable s(View view) {
        AbsSavedState absSavedState = View.BaseSavedState.EMPTY_STATE;
        return new jv(this);
    }

    @Override // defpackage.me0
    public final boolean t(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2) {
        this.R = 0;
        this.S = false;
        return (i & 2) != 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00aa  */
    @Override // defpackage.me0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void u(androidx.coordinatorlayout.widget.CoordinatorLayout r3, android.view.View r4, android.view.View r5, int r6) {
        /*
            r2 = this;
            int r3 = r4.getTop()
            int r6 = r2.E()
            r0 = 3
            if (r3 != r6) goto Lf
            r2.N(r0)
            return
        Lf:
            boolean r3 = r2.H(r5)
            if (r3 == 0) goto Lb1
            boolean r3 = r2.S
            if (r3 != 0) goto L1b
            goto Lb1
        L1b:
            int r3 = r2.R
            r5 = 6
            if (r3 <= 0) goto L30
            boolean r3 = r2.b
            if (r3 == 0) goto L26
            goto Lab
        L26:
            int r3 = r4.getTop()
            int r6 = r2.F
            if (r3 <= r6) goto Lab
            goto Laa
        L30:
            boolean r3 = r2.J
            if (r3 == 0) goto L51
            android.view.VelocityTracker r3 = r2.a0
            if (r3 != 0) goto L3a
            r3 = 0
            goto L49
        L3a:
            r6 = 1000(0x3e8, float:1.401E-42)
            float r1 = r2.c
            r3.computeCurrentVelocity(r6, r1)
            android.view.VelocityTracker r3 = r2.a0
            int r6 = r2.c0
            float r3 = r3.getYVelocity(r6)
        L49:
            boolean r3 = r2.O(r4, r3)
            if (r3 == 0) goto L51
            r0 = 5
            goto Lab
        L51:
            int r3 = r2.R
            r6 = 4
            if (r3 != 0) goto L8f
            int r3 = r4.getTop()
            boolean r1 = r2.b
            if (r1 == 0) goto L70
            int r5 = r2.E
            int r5 = r3 - r5
            int r5 = java.lang.Math.abs(r5)
            int r1 = r2.H
            int r3 = r3 - r1
            int r3 = java.lang.Math.abs(r3)
            if (r5 >= r3) goto L93
            goto Lab
        L70:
            int r1 = r2.F
            if (r3 >= r1) goto L7f
            int r6 = r2.H
            int r6 = r3 - r6
            int r6 = java.lang.Math.abs(r6)
            if (r3 >= r6) goto Laa
            goto Lab
        L7f:
            int r0 = r3 - r1
            int r0 = java.lang.Math.abs(r0)
            int r1 = r2.H
            int r3 = r3 - r1
            int r3 = java.lang.Math.abs(r3)
            if (r0 >= r3) goto L93
            goto Laa
        L8f:
            boolean r3 = r2.b
            if (r3 == 0) goto L95
        L93:
            r0 = r6
            goto Lab
        L95:
            int r3 = r4.getTop()
            int r0 = r2.F
            int r0 = r3 - r0
            int r0 = java.lang.Math.abs(r0)
            int r1 = r2.H
            int r3 = r3 - r1
            int r3 = java.lang.Math.abs(r3)
            if (r0 >= r3) goto L93
        Laa:
            r0 = r5
        Lab:
            r3 = 0
            r2.P(r4, r0, r3)
            r2.S = r3
        Lb1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.bottomsheet.BottomSheetBehavior.u(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.View, int):void");
    }

    @Override // defpackage.me0
    public final boolean v(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        if (!view.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        int i = this.O;
        if (i == 1 && actionMasked == 0) {
            return true;
        }
        y94 y94Var = this.P;
        boolean z = this.L;
        if (y94Var != null && (z || i == 1)) {
            y94Var.i(motionEvent);
        }
        if (actionMasked == 0) {
            J();
        }
        if (this.a0 == null) {
            this.a0 = VelocityTracker.obtain();
        }
        this.a0.addMovement(motionEvent);
        if (this.P != null && ((z || this.O == 1) && actionMasked == 2 && !this.Q)) {
            float fAbs = Math.abs(this.d0 - motionEvent.getY());
            y94 y94Var2 = this.P;
            if (fAbs > y94Var2.b) {
                y94Var2.b(view, motionEvent.getPointerId(motionEvent.getActionIndex()));
            }
        }
        return !this.Q;
    }

    public final int w(View view, int i, int i2) {
        int iA;
        String string = view.getResources().getString(i);
        y75 y75Var = new y75(i2, 3, this);
        ArrayList arrayListG = s94.g(view);
        int i3 = 0;
        while (true) {
            if (i3 >= arrayListG.size()) {
                int i4 = 0;
                int i5 = -1;
                while (true) {
                    int[] iArr = s94.d;
                    if (i4 >= 32 || i5 != -1) {
                        break;
                    }
                    int i6 = iArr[i4];
                    boolean z = true;
                    for (int i7 = 0; i7 < arrayListG.size(); i7++) {
                        z &= ((p3) arrayListG.get(i7)).a() != i6;
                    }
                    if (z) {
                        i5 = i6;
                    }
                    i4++;
                }
                iA = i5;
            } else {
                if (TextUtils.equals(string, ((AccessibilityNodeInfo.AccessibilityAction) ((p3) arrayListG.get(i3)).a).getLabel())) {
                    iA = ((p3) arrayListG.get(i3)).a();
                    break;
                }
                i3++;
            }
        }
        if (iA != -1) {
            p3 p3Var = new p3(null, iA, string, y75Var, null);
            View.AccessibilityDelegate accessibilityDelegateE = s94.e(view);
            d3 d3Var = accessibilityDelegateE == null ? null : accessibilityDelegateE instanceof c3 ? ((c3) accessibilityDelegateE).a : new d3(accessibilityDelegateE);
            if (d3Var == null) {
                d3Var = new d3();
            }
            s94.n(view, d3Var);
            s94.k(view, p3Var.a());
            s94.g(view).add(p3Var);
            s94.i(view, 0);
        }
        return iA;
    }

    public final void x() {
        int iZ = z();
        boolean z = this.b;
        int i = this.W;
        if (z) {
            this.H = Math.max(i - iZ, this.E);
        } else {
            this.H = i - iZ;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final float y() {
        /*
            r5 = this;
            r0 = 0
            j52 r1 = r5.j
            if (r1 == 0) goto L77
            java.lang.ref.WeakReference r2 = r5.X
            if (r2 == 0) goto L77
            java.lang.Object r2 = r2.get()
            if (r2 == 0) goto L77
            int r2 = android.os.Build.VERSION.SDK_INT
            r3 = 31
            if (r2 < r3) goto L77
            java.lang.ref.WeakReference r2 = r5.X
            java.lang.Object r2 = r2.get()
            android.view.View r2 = (android.view.View) r2
            boolean r5 = r5.G()
            if (r5 == 0) goto L77
            android.view.WindowInsets r5 = r2.getRootWindowInsets()
            if (r5 == 0) goto L77
            float r2 = r1.l()
            android.view.RoundedCorner r3 = defpackage.c44.m(r5)
            if (r3 == 0) goto L42
            int r3 = defpackage.qc.c(r3)
            float r3 = (float) r3
            int r4 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r4 <= 0) goto L42
            int r4 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r4 <= 0) goto L42
            float r3 = r3 / r2
            goto L43
        L42:
            r3 = r0
        L43:
            float[] r2 = r1.C
            if (r2 == 0) goto L4b
            r1 = 0
            r1 = r2[r1]
            goto L5d
        L4b:
            h52 r2 = r1.b
            ni3 r2 = r2.a
            oi3 r2 = r2.d()
            ve0 r2 = r2.f
            android.graphics.RectF r1 = r1.h()
            float r1 = r2.a(r1)
        L5d:
            android.view.RoundedCorner r5 = defpackage.c44.n(r5)
            if (r5 == 0) goto L72
            int r5 = defpackage.qc.c(r5)
            float r5 = (float) r5
            int r2 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r2 <= 0) goto L72
            int r2 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r2 <= 0) goto L72
            float r0 = r5 / r1
        L72:
            float r5 = java.lang.Math.max(r3, r0)
            return r5
        L77:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.bottomsheet.BottomSheetBehavior.y():float");
    }

    public final int z() {
        int iMin;
        int i;
        int i2;
        if (this.g) {
            iMin = Math.min(Math.max(this.h, this.W - ((this.V * 9) / 16)), this.U);
            i = this.w;
        } else {
            if (!this.o && !this.p && (i2 = this.n) > 0) {
                return Math.max(this.f, i2 + this.i);
            }
            iMin = this.f;
            i = this.w;
        }
        return iMin + i;
    }

    public BottomSheetBehavior() {
        this.a = 0;
        this.b = true;
        this.l = -1;
        this.m = -1;
        this.B = new kv(this);
        this.G = 0.5f;
        this.I = -1.0f;
        this.L = true;
        this.M = true;
        this.O = 4;
        this.T = 0.1f;
        this.Y = new ArrayList();
        this.Z = new ArrayList();
        this.d0 = -1;
        this.h0 = new SparseIntArray();
        this.i0 = new SparseIntArray();
        this.j0 = new SparseIntArray();
        this.k0 = new hv(this, 0);
    }
}
