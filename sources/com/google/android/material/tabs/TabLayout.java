package com.google.android.material.tabs;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tombayley.volumepanel.R;
import defpackage.dm2;
import defpackage.fv;
import defpackage.j52;
import defpackage.ju2;
import defpackage.jw;
import defpackage.k85;
import defpackage.ku2;
import defpackage.lb4;
import defpackage.m51;
import defpackage.mk5;
import defpackage.nl1;
import defpackage.ou0;
import defpackage.pw3;
import defpackage.q74;
import defpackage.qg0;
import defpackage.qw3;
import defpackage.rx;
import defpackage.sw3;
import defpackage.t3;
import defpackage.tw3;
import defpackage.vk5;
import defpackage.vw3;
import defpackage.w03;
import defpackage.yg;
import defpackage.yi1;
import defpackage.z34;
import defpackage.zz2;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class TabLayout extends HorizontalScrollView {
    public static final ku2 Q = new ku2(16);
    public int A;
    public final int B;
    public int C;
    public int D;
    public boolean E;
    public boolean F;
    public int G;
    public int H;
    public boolean I;
    public m51 J;
    public final TimeInterpolator K;
    public pw3 L;
    public final ArrayList M;
    public ValueAnimator N;
    public int O;
    public final ju2 P;
    public int a;
    public final ArrayList b;
    public tw3 c;
    public final sw3 d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final int j;
    public final int k;
    public ColorStateList l;
    public ColorStateList m;
    public ColorStateList n;
    public Drawable o;
    public int p;
    public final PorterDuff.Mode q;
    public final float r;
    public final float s;
    public final float t;
    public final int u;
    public int v;
    public final int w;
    public final int x;
    public final int y;
    public final int z;

    public TabLayout(Context context, AttributeSet attributeSet, int i) {
        super(qg0.S(context, attributeSet, i, R.style.Widget_Design_TabLayout), attributeSet, i);
        this.a = -1;
        this.b = new ArrayList();
        this.k = -1;
        this.p = 0;
        this.v = Integer.MAX_VALUE;
        this.G = -1;
        this.M = new ArrayList();
        this.P = new ju2(12);
        Context context2 = getContext();
        setHorizontalScrollBarEnabled(false);
        sw3 sw3Var = new sw3(this, context2);
        this.d = sw3Var;
        super.addView(sw3Var, 0, new FrameLayout.LayoutParams(-2, -1));
        TypedArray typedArrayW = jw.w(context2, attributeSet, zz2.G, i, R.style.Widget_Design_TabLayout, 24);
        ColorStateList colorStateListN = q74.n(getBackground());
        if (colorStateListN != null) {
            j52 j52Var = new j52();
            j52Var.s(colorStateListN);
            j52Var.o(context2);
            j52Var.r(getElevation());
            setBackground(j52Var);
        }
        setSelectedTabIndicator(mk5.I(context2, typedArrayW, 5));
        setSelectedTabIndicatorColor(typedArrayW.getColor(8, 0));
        sw3Var.b(typedArrayW.getDimensionPixelSize(11, -1));
        setSelectedTabIndicatorGravity(typedArrayW.getInt(10, 0));
        setTabIndicatorAnimationMode(typedArrayW.getInt(7, 0));
        setTabIndicatorFullWidth(typedArrayW.getBoolean(9, true));
        int dimensionPixelSize = typedArrayW.getDimensionPixelSize(16, 0);
        this.h = dimensionPixelSize;
        this.g = dimensionPixelSize;
        this.f = dimensionPixelSize;
        this.e = dimensionPixelSize;
        this.e = typedArrayW.getDimensionPixelSize(19, dimensionPixelSize);
        this.f = typedArrayW.getDimensionPixelSize(20, dimensionPixelSize);
        this.g = typedArrayW.getDimensionPixelSize(18, dimensionPixelSize);
        this.h = typedArrayW.getDimensionPixelSize(17, dimensionPixelSize);
        if (k85.A(context2, R.attr.isMaterial3Theme, false)) {
            this.i = R.attr.textAppearanceTitleSmall;
        } else {
            this.i = R.attr.textAppearanceButton;
        }
        int resourceId = typedArrayW.getResourceId(24, R.style.TextAppearance_Design_Tab);
        this.j = resourceId;
        int[] iArr = w03.x;
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(resourceId, iArr);
        try {
            this.r = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
            this.l = mk5.H(context2, typedArrayObtainStyledAttributes, 3);
            typedArrayObtainStyledAttributes.recycle();
            if (typedArrayW.hasValue(22)) {
                this.k = typedArrayW.getResourceId(22, resourceId);
            }
            int i2 = this.k;
            int[] iArr2 = HorizontalScrollView.EMPTY_STATE_SET;
            int[] iArr3 = HorizontalScrollView.SELECTED_STATE_SET;
            if (i2 != -1) {
                typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(i2, iArr);
                try {
                    this.s = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, (int) r6);
                    ColorStateList colorStateListH = mk5.H(context2, typedArrayObtainStyledAttributes, 3);
                    if (colorStateListH != null) {
                        this.l = new ColorStateList(new int[][]{iArr3, iArr2}, new int[]{colorStateListH.getColorForState(new int[]{android.R.attr.state_selected}, colorStateListH.getDefaultColor()), this.l.getDefaultColor()});
                    }
                } finally {
                }
            }
            if (typedArrayW.hasValue(25)) {
                this.l = mk5.H(context2, typedArrayW, 25);
            }
            if (typedArrayW.hasValue(23)) {
                this.l = new ColorStateList(new int[][]{iArr3, iArr2}, new int[]{typedArrayW.getColor(23, 0), this.l.getDefaultColor()});
            }
            this.m = mk5.H(context2, typedArrayW, 3);
            this.q = z34.I(typedArrayW.getInt(4, -1), null);
            this.n = mk5.H(context2, typedArrayW, 21);
            this.B = typedArrayW.getInt(6, 300);
            this.K = nl1.K(context2, R.attr.motionEasingEmphasizedInterpolator, yg.b);
            this.w = typedArrayW.getDimensionPixelSize(14, -1);
            this.x = typedArrayW.getDimensionPixelSize(13, -1);
            this.u = typedArrayW.getResourceId(0, 0);
            this.z = typedArrayW.getDimensionPixelSize(1, 0);
            this.D = typedArrayW.getInt(15, 1);
            this.A = typedArrayW.getInt(2, 0);
            this.E = typedArrayW.getBoolean(12, false);
            this.I = typedArrayW.getBoolean(26, false);
            typedArrayW.recycle();
            Resources resources = getResources();
            this.t = resources.getDimensionPixelSize(R.dimen.design_tab_text_size_2line);
            this.y = resources.getDimensionPixelSize(R.dimen.design_tab_scrollable_min_width);
            b();
        } finally {
        }
    }

    private int getDefaultHeight() {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            tw3 tw3Var = (tw3) arrayList.get(i);
            if (tw3Var != null && tw3Var.a != null && !TextUtils.isEmpty(tw3Var.b)) {
                return !this.E ? 72 : 48;
            }
        }
        return 48;
    }

    private int getTabMinWidth() {
        int i = this.w;
        if (i != -1) {
            return i;
        }
        int i2 = this.D;
        if (i2 == 0 || i2 == 2) {
            return this.y;
        }
        return 0;
    }

    private int getTabScrollRange() {
        return Math.max(0, ((this.d.getWidth() - getWidth()) - getPaddingLeft()) - getPaddingRight());
    }

    private void setSelectedTabView(int i) {
        sw3 sw3Var = this.d;
        int childCount = sw3Var.getChildCount();
        if (i < childCount) {
            int i2 = 0;
            while (i2 < childCount) {
                View childAt = sw3Var.getChildAt(i2);
                if ((i2 != i || childAt.isSelected()) && (i2 == i || !childAt.isSelected())) {
                    childAt.setSelected(i2 == i);
                    childAt.setActivated(i2 == i);
                } else {
                    childAt.setSelected(i2 == i);
                    childAt.setActivated(i2 == i);
                    if (childAt instanceof vw3) {
                        ((vw3) childAt).g();
                    }
                }
                i2++;
            }
        }
    }

    public final void a(int i) {
        if (i == -1) {
            return;
        }
        if (getWindowToken() != null && isLaidOut()) {
            sw3 sw3Var = this.d;
            int childCount = sw3Var.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                if (sw3Var.getChildAt(i2).getWidth() > 0) {
                }
            }
            int scrollX = getScrollX();
            int iC = c(i, 0.0f);
            if (scrollX != iC) {
                d();
                this.N.setIntValues(scrollX, iC);
                this.N.start();
            }
            ValueAnimator valueAnimator = sw3Var.a;
            if (valueAnimator != null && valueAnimator.isRunning() && sw3Var.b.a != i) {
                sw3Var.a.cancel();
            }
            sw3Var.d(i, this.B, true);
            return;
        }
        h(i, 0.0f, true, true, true);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final void addView(View view) {
        throw new IllegalArgumentException("Only TabItem instances can be added to TabLayout");
    }

    public final void b() {
        int i = this.D;
        int iMax = (i == 0 || i == 2) ? Math.max(0, this.z - this.e) : 0;
        sw3 sw3Var = this.d;
        sw3Var.setPaddingRelative(iMax, 0, 0, 0);
        int i2 = this.D;
        if (i2 == 0) {
            int i3 = this.A;
            if (i3 == 0) {
                Log.w("TabLayout", "MODE_SCROLLABLE + GRAVITY_FILL is not supported, GRAVITY_START will be used instead");
            } else if (i3 == 1) {
                sw3Var.setGravity(1);
            } else if (i3 == 2) {
            }
            sw3Var.setGravity(8388611);
        } else if (i2 == 1 || i2 == 2) {
            if (this.A == 2) {
                Log.w("TabLayout", "GRAVITY_START is not supported with the current tab mode, GRAVITY_CENTER will be used instead");
            }
            sw3Var.setGravity(1);
        }
        i(true);
    }

    public final int c(int i, float f) {
        sw3 sw3Var;
        View childAt;
        int i2 = this.D;
        if ((i2 != 0 && i2 != 2) || (childAt = (sw3Var = this.d).getChildAt(i)) == null) {
            return 0;
        }
        int i3 = i + 1;
        View childAt2 = i3 < sw3Var.getChildCount() ? sw3Var.getChildAt(i3) : null;
        int width = childAt.getWidth();
        int width2 = childAt2 != null ? childAt2.getWidth() : 0;
        int left = ((width / 2) + childAt.getLeft()) - (getWidth() / 2);
        int i4 = (int) ((width + width2) * 0.5f * f);
        return getLayoutDirection() == 0 ? left + i4 : left - i4;
    }

    public final void d() {
        if (this.N == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.N = valueAnimator;
            valueAnimator.setInterpolator(this.K);
            this.N.setDuration(this.B);
            this.N.addUpdateListener(new fv(12, this));
        }
    }

    public final tw3 e() {
        tw3 tw3Var = (tw3) Q.a();
        if (tw3Var == null) {
            tw3Var = new tw3();
            tw3Var.c = -1;
        }
        tw3Var.e = this;
        ju2 ju2Var = this.P;
        vw3 vw3Var = ju2Var != null ? (vw3) ju2Var.a() : null;
        if (vw3Var == null) {
            vw3Var = new vw3(this, getContext());
        }
        vw3Var.setTab(tw3Var);
        vw3Var.setFocusable(true);
        vw3Var.setMinimumWidth(getTabMinWidth());
        if (TextUtils.isEmpty(null)) {
            vw3Var.setContentDescription(tw3Var.b);
        } else {
            vw3Var.setContentDescription(null);
        }
        tw3Var.f = vw3Var;
        return tw3Var;
    }

    public final void f() {
        sw3 sw3Var = this.d;
        int childCount = sw3Var.getChildCount();
        while (true) {
            childCount--;
            if (childCount < 0) {
                break;
            }
            vw3 vw3Var = (vw3) sw3Var.getChildAt(childCount);
            sw3Var.removeViewAt(childCount);
            if (vw3Var != null) {
                vw3Var.setTab(null);
                vw3Var.setSelected(false);
                this.P.c(vw3Var);
            }
            requestLayout();
        }
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            tw3 tw3Var = (tw3) it.next();
            it.remove();
            tw3Var.e = null;
            tw3Var.f = null;
            tw3Var.a = null;
            tw3Var.b = null;
            tw3Var.c = -1;
            tw3Var.d = null;
            Q.c(tw3Var);
        }
        this.c = null;
    }

    public final void g(tw3 tw3Var, boolean z) {
        TabLayout tabLayout;
        tw3 tw3Var2 = this.c;
        ArrayList arrayList = this.M;
        if (tw3Var2 == tw3Var) {
            if (tw3Var2 != null) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    ((pw3) arrayList.get(size)).getClass();
                }
                a(tw3Var.c);
                return;
            }
            return;
        }
        int i = tw3Var != null ? tw3Var.c : -1;
        if (z) {
            if ((tw3Var2 == null || tw3Var2.c == -1) && i != -1) {
                tabLayout = this;
                tabLayout.h(i, 0.0f, true, true, true);
            } else {
                tabLayout = this;
                tabLayout.a(i);
            }
            if (i != -1) {
                tabLayout.setSelectedTabView(i);
            }
        } else {
            tabLayout = this;
        }
        tabLayout.c = tw3Var;
        if (tw3Var2 != null && tw3Var2.e != null) {
            for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                ((pw3) arrayList.get(size2)).getClass();
            }
        }
        if (tw3Var != null) {
            for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                ((pw3) arrayList.get(size3)).a(tw3Var);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return generateDefaultLayoutParams();
    }

    public int getSelectedTabPosition() {
        tw3 tw3Var = this.c;
        if (tw3Var != null) {
            return tw3Var.c;
        }
        return -1;
    }

    public int getTabCount() {
        return this.b.size();
    }

    public int getTabGravity() {
        return this.A;
    }

    public ColorStateList getTabIconTint() {
        return this.m;
    }

    public int getTabIndicatorAnimationMode() {
        return this.H;
    }

    public int getTabIndicatorGravity() {
        return this.C;
    }

    public int getTabMaxWidth() {
        return this.v;
    }

    public int getTabMode() {
        return this.D;
    }

    public ColorStateList getTabRippleColor() {
        return this.n;
    }

    public Drawable getTabSelectedIndicator() {
        return this.o;
    }

    public ColorStateList getTabTextColors() {
        return this.l;
    }

    public final void h(int i, float f, boolean z, boolean z2, boolean z3) {
        float f2 = i + f;
        int iRound = Math.round(f2);
        if (iRound >= 0) {
            sw3 sw3Var = this.d;
            if (iRound >= sw3Var.getChildCount()) {
                return;
            }
            if (z2) {
                sw3Var.b.a = Math.round(f2);
                ValueAnimator valueAnimator = sw3Var.a;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    sw3Var.a.cancel();
                }
                sw3Var.c(sw3Var.getChildAt(i), sw3Var.getChildAt(i + 1), f);
            }
            ValueAnimator valueAnimator2 = this.N;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.N.cancel();
            }
            int iC = c(i, f);
            int scrollX = getScrollX();
            boolean z4 = (i < getSelectedTabPosition() && iC >= scrollX) || (i > getSelectedTabPosition() && iC <= scrollX) || i == getSelectedTabPosition();
            if (getLayoutDirection() == 1) {
                z4 = (i < getSelectedTabPosition() && iC <= scrollX) || (i > getSelectedTabPosition() && iC >= scrollX) || i == getSelectedTabPosition();
            }
            if (z4 || this.O == 1 || z3) {
                if (i < 0) {
                    iC = 0;
                }
                scrollTo(iC, 0);
            }
            if (z) {
                setSelectedTabView(iRound);
            }
        }
    }

    public final void i(boolean z) {
        int i = 0;
        while (true) {
            sw3 sw3Var = this.d;
            if (i >= sw3Var.getChildCount()) {
                return;
            }
            View childAt = sw3Var.getChildAt(i);
            childAt.setMinimumWidth(getTabMinWidth());
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
            if (this.D == 1 && this.A == 0) {
                layoutParams.width = 0;
                layoutParams.weight = 1.0f;
            } else {
                layoutParams.width = -2;
                layoutParams.weight = 0.0f;
            }
            if (z) {
                childAt.requestLayout();
            }
            i++;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable background = getBackground();
        if (background instanceof j52) {
            vk5.C(this, (j52) background);
        }
        getParent();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        vw3 vw3Var;
        Drawable drawable;
        int i = 0;
        while (true) {
            sw3 sw3Var = this.d;
            if (i >= sw3Var.getChildCount()) {
                super.onDraw(canvas);
                return;
            }
            View childAt = sw3Var.getChildAt(i);
            if ((childAt instanceof vw3) && (drawable = (vw3Var = (vw3) childAt).i) != null) {
                drawable.setBounds(vw3Var.getLeft(), vw3Var.getTop(), vw3Var.getRight(), vw3Var.getBottom());
                vw3Var.i.draw(canvas);
            }
            i++;
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setCollectionInfo((AccessibilityNodeInfo.CollectionInfo) t3.a(1, getTabCount(), 1).a);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return (getTabMode() == 0 || getTabMode() == 2) && super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMeasure(int r7, int r8) {
        /*
            r6 = this;
            android.content.Context r0 = r6.getContext()
            int r1 = r6.getDefaultHeight()
            float r0 = defpackage.z34.q(r0, r1)
            int r0 = java.lang.Math.round(r0)
            int r1 = android.view.View.MeasureSpec.getMode(r8)
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = 0
            r4 = 1073741824(0x40000000, float:2.0)
            r5 = 1
            if (r1 == r2) goto L2e
            if (r1 == 0) goto L1f
            goto L41
        L1f:
            int r8 = r6.getPaddingTop()
            int r8 = r8 + r0
            int r0 = r6.getPaddingBottom()
            int r0 = r0 + r8
            int r8 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r4)
            goto L41
        L2e:
            int r1 = r6.getChildCount()
            if (r1 != r5) goto L41
            int r1 = android.view.View.MeasureSpec.getSize(r8)
            if (r1 < r0) goto L41
            android.view.View r1 = r6.getChildAt(r3)
            r1.setMinimumHeight(r0)
        L41:
            int r0 = android.view.View.MeasureSpec.getSize(r7)
            int r1 = android.view.View.MeasureSpec.getMode(r7)
            if (r1 == 0) goto L5f
            int r1 = r6.x
            if (r1 <= 0) goto L50
            goto L5d
        L50:
            float r0 = (float) r0
            android.content.Context r1 = r6.getContext()
            r2 = 56
            float r1 = defpackage.z34.q(r1, r2)
            float r0 = r0 - r1
            int r1 = (int) r0
        L5d:
            r6.v = r1
        L5f:
            super.onMeasure(r7, r8)
            int r7 = r6.getChildCount()
            if (r7 != r5) goto Laa
            android.view.View r7 = r6.getChildAt(r3)
            int r0 = r6.D
            if (r0 == 0) goto L82
            if (r0 == r5) goto L76
            r1 = 2
            if (r0 == r1) goto L82
            goto Laa
        L76:
            int r0 = r7.getMeasuredWidth()
            int r1 = r6.getMeasuredWidth()
            if (r0 == r1) goto L81
            goto L8c
        L81:
            return
        L82:
            int r0 = r7.getMeasuredWidth()
            int r1 = r6.getMeasuredWidth()
            if (r0 >= r1) goto Laa
        L8c:
            int r0 = r6.getPaddingTop()
            int r1 = r6.getPaddingBottom()
            int r1 = r1 + r0
            android.view.ViewGroup$LayoutParams r0 = r7.getLayoutParams()
            int r0 = r0.height
            int r8 = android.view.ViewGroup.getChildMeasureSpec(r8, r1, r0)
            int r6 = r6.getMeasuredWidth()
            int r6 = android.view.View.MeasureSpec.makeMeasureSpec(r6, r4)
            r7.measure(r6, r8)
        Laa:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.tabs.TabLayout.onMeasure(int, int):void");
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() != 8 || getTabMode() == 0 || getTabMode() == 2) {
            return super.onTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        Drawable background = getBackground();
        if (background instanceof j52) {
            ((j52) background).r(f);
        }
    }

    public void setInlineLabel(boolean z) {
        if (this.E == z) {
            return;
        }
        this.E = z;
        int i = 0;
        while (true) {
            sw3 sw3Var = this.d;
            if (i >= sw3Var.getChildCount()) {
                b();
                return;
            }
            View childAt = sw3Var.getChildAt(i);
            if (childAt instanceof vw3) {
                vw3 vw3Var = (vw3) childAt;
                vw3Var.setOrientation(!vw3Var.k.E ? 1 : 0);
                TextView textView = vw3Var.g;
                if (textView == null && vw3Var.h == null) {
                    vw3Var.h(vw3Var.b, vw3Var.c, true);
                } else {
                    vw3Var.h(textView, vw3Var.h, false);
                }
            }
            i++;
        }
    }

    public void setInlineLabelResource(int i) {
        setInlineLabel(getResources().getBoolean(i));
    }

    @Deprecated
    public void setOnTabSelectedListener(pw3 pw3Var) {
        pw3 pw3Var2 = this.L;
        ArrayList arrayList = this.M;
        if (pw3Var2 != null) {
            arrayList.remove(pw3Var2);
        }
        this.L = pw3Var;
        if (pw3Var == null || arrayList.contains(pw3Var)) {
            return;
        }
        arrayList.add(pw3Var);
    }

    public void setScrollAnimatorListener(Animator.AnimatorListener animatorListener) {
        d();
        this.N.addListener(animatorListener);
    }

    public void setSelectedTabIndicator(Drawable drawable) {
        if (drawable == null) {
            drawable = new GradientDrawable();
        }
        Drawable drawableMutate = drawable.mutate();
        this.o = drawableMutate;
        int i = this.p;
        if (i != 0) {
            drawableMutate.setTint(i);
        } else {
            drawableMutate.setTintList(null);
        }
        int intrinsicHeight = this.G;
        if (intrinsicHeight == -1) {
            intrinsicHeight = this.o.getIntrinsicHeight();
        }
        this.d.b(intrinsicHeight);
    }

    public void setSelectedTabIndicatorColor(int i) {
        this.p = i;
        Drawable drawable = this.o;
        if (i != 0) {
            drawable.setTint(i);
        } else {
            drawable.setTintList(null);
        }
        i(false);
    }

    public void setSelectedTabIndicatorGravity(int i) {
        if (this.C != i) {
            this.C = i;
            this.d.postInvalidateOnAnimation();
        }
    }

    @Deprecated
    public void setSelectedTabIndicatorHeight(int i) {
        this.G = i;
        this.d.b(i);
    }

    public void setTabGravity(int i) {
        if (this.A != i) {
            this.A = i;
            b();
        }
    }

    public void setTabIconTint(ColorStateList colorStateList) {
        if (this.m != colorStateList) {
            this.m = colorStateList;
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                vw3 vw3Var = ((tw3) arrayList.get(i)).f;
                if (vw3Var != null) {
                    vw3Var.e();
                }
            }
        }
    }

    public void setTabIconTintResource(int i) {
        setTabIconTint(yi1.o(getContext(), i));
    }

    public void setTabIndicatorAnimationMode(int i) {
        this.H = i;
        if (i == 0) {
            this.J = new m51(29);
            return;
        }
        int i2 = 1;
        if (i == 1) {
            this.J = new ou0(0);
        } else {
            if (i == 2) {
                this.J = new ou0(i2);
                return;
            }
            throw new IllegalArgumentException(i + " is not a valid TabIndicatorAnimationMode");
        }
    }

    public void setTabIndicatorFullWidth(boolean z) {
        this.F = z;
        int i = sw3.c;
        sw3 sw3Var = this.d;
        sw3Var.a(sw3Var.b.getSelectedTabPosition());
        sw3Var.postInvalidateOnAnimation();
    }

    public void setTabMode(int i) {
        if (i != this.D) {
            this.D = i;
            b();
        }
    }

    public void setTabRippleColor(ColorStateList colorStateList) {
        if (this.n == colorStateList) {
            return;
        }
        this.n = colorStateList;
        int i = 0;
        while (true) {
            sw3 sw3Var = this.d;
            if (i >= sw3Var.getChildCount()) {
                return;
            }
            View childAt = sw3Var.getChildAt(i);
            if (childAt instanceof vw3) {
                Context context = getContext();
                int i2 = vw3.l;
                ((vw3) childAt).f(context);
            }
            i++;
        }
    }

    public void setTabRippleColorResource(int i) {
        setTabRippleColor(yi1.o(getContext(), i));
    }

    public void setTabTextColors(ColorStateList colorStateList) {
        if (this.l != colorStateList) {
            this.l = colorStateList;
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                vw3 vw3Var = ((tw3) arrayList.get(i)).f;
                if (vw3Var != null) {
                    vw3Var.e();
                }
            }
        }
    }

    @Deprecated
    public void setTabsFromPagerAdapter(dm2 dm2Var) {
        f();
    }

    public void setUnboundedRipple(boolean z) {
        if (this.I == z) {
            return;
        }
        this.I = z;
        int i = 0;
        while (true) {
            sw3 sw3Var = this.d;
            if (i >= sw3Var.getChildCount()) {
                return;
            }
            View childAt = sw3Var.getChildAt(i);
            if (childAt instanceof vw3) {
                Context context = getContext();
                int i2 = vw3.l;
                ((vw3) childAt).f(context);
            }
            i++;
        }
    }

    public void setUnboundedRippleResource(int i) {
        setUnboundedRipple(getResources().getBoolean(i));
    }

    public void setupWithViewPager(lb4 lb4Var) {
        f();
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return getTabScrollRange() > 0;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return generateDefaultLayoutParams();
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final void addView(View view, int i) {
        throw new IllegalArgumentException("Only TabItem instances can be added to TabLayout");
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        throw new IllegalArgumentException("Only TabItem instances can be added to TabLayout");
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        throw new IllegalArgumentException("Only TabItem instances can be added to TabLayout");
    }

    @Deprecated
    public void setOnTabSelectedListener(qw3 qw3Var) {
        setOnTabSelectedListener((pw3) qw3Var);
    }

    public void setSelectedTabIndicator(int i) {
        if (i != 0) {
            setSelectedTabIndicator(rx.y(getContext(), i));
        } else {
            setSelectedTabIndicator((Drawable) null);
        }
    }

    public TabLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.tabStyle);
    }

    public TabLayout(Context context) {
        this(context, null);
    }
}
