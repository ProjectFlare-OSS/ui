package com.rd;

import android.animation.Animator;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.viewpager2.widget.ViewPager2;
import defpackage.ak1;
import defpackage.bk1;
import defpackage.cd;
import defpackage.db3;
import defpackage.hl2;
import defpackage.mu2;
import defpackage.qg0;
import defpackage.s15;
import defpackage.sg;
import defpackage.t90;
import defpackage.u71;
import defpackage.wa1;
import defpackage.xg;
import defpackage.xq;
import defpackage.xq0;
import defpackage.z51;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class PageIndicatorView2 extends View implements View.OnTouchListener {
    public static final Handler g = new Handler(Looper.getMainLooper());
    public bk1 a;
    public u71 b;
    public t90 c;
    public ViewPager2 d;
    public boolean e;
    public final cd f;

    public PageIndicatorView2(Context context) {
        super(context);
        this.f = new cd(18, this);
        b(null);
    }

    public final void a(ViewParent viewParent) {
        if (viewParent == null || !(viewParent instanceof ViewGroup) || ((ViewGroup) viewParent).getChildCount() <= 0) {
            return;
        }
        int i = ((s15) this.a.b).t().u;
        ViewGroup viewGroup = (ViewGroup) viewParent;
        ViewPager2 viewPager2 = null;
        if (viewGroup.getChildCount() > 0) {
            View viewFindViewById = viewGroup.findViewById(i);
            if (viewFindViewById instanceof ViewPager2) {
                viewPager2 = (ViewPager2) viewFindViewById;
            }
        }
        if (viewPager2 != null) {
            setViewPager(viewPager2);
        } else {
            a(viewParent.getParent());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x01df A[PHI: r8
      0x01df: PHI (r8v12 float) = (r8v4 float), (r8v5 float) binds: [B:47:0x01dd, B:50:0x01e5] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(android.util.AttributeSet r17) {
        /*
            Method dump skipped, instruction units count: 612
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.rd.PageIndicatorView2.b(android.util.AttributeSet):void");
    }

    public final boolean c() {
        ak1 ak1VarT = ((s15) this.a.b).t();
        if (ak1VarT.x == null) {
            ak1VarT.x = db3.b;
        }
        int iOrdinal = ak1VarT.x.ordinal();
        if (iOrdinal != 0) {
            return iOrdinal == 2 && TextUtils.getLayoutDirectionFromLocale(getContext().getResources().getConfiguration().locale) == 1;
        }
        return true;
    }

    public final void d() {
        Handler handler = g;
        cd cdVar = this.f;
        handler.removeCallbacks(cdVar);
        handler.postDelayed(cdVar, ((s15) this.a.b).t().o);
    }

    public final void e() {
        g.removeCallbacks(this.f);
        animate().cancel();
        animate().alpha(1.0f).setDuration(250L);
    }

    public final void f() {
        ViewPager2 viewPager2;
        if (this.b == null || (viewPager2 = this.d) == null || viewPager2.getAdapter() == null) {
            return;
        }
        try {
            this.d.getAdapter().a.unregisterObserver(this.b);
            this.b = null;
        } catch (IllegalStateException e) {
            e.printStackTrace();
        }
    }

    public final void g() {
        xq xqVar;
        Animator animator;
        ViewPager2 viewPager2 = this.d;
        if (viewPager2 == null || viewPager2.getAdapter() == null) {
            return;
        }
        int iA = this.d.getAdapter().a();
        boolean zC = c();
        ViewPager2 viewPager22 = this.d;
        int currentItem = zC ? (iA - 1) - viewPager22.getCurrentItem() : viewPager22.getCurrentItem();
        ((s15) this.a.b).t().r = currentItem;
        ((s15) this.a.b).t().s = currentItem;
        ((s15) this.a.b).t().t = currentItem;
        ((s15) this.a.b).t().q = iA;
        sg sgVar = (sg) ((wa1) this.a.c).b;
        if (sgVar != null && (xqVar = sgVar.c) != null && (animator = xqVar.c) != null && animator.isStarted()) {
            xqVar.c.end();
        }
        h();
        requestLayout();
    }

    public long getAnimationDuration() {
        return ((s15) this.a.b).t().p;
    }

    public int getCount() {
        return ((s15) this.a.b).t().q;
    }

    public int getPadding() {
        return ((s15) this.a.b).t().b;
    }

    public int getRadius() {
        return ((s15) this.a.b).t().a;
    }

    public float getScaleFactor() {
        return ((s15) this.a.b).t().h;
    }

    public int getSelectedColor() {
        return ((s15) this.a.b).t().j;
    }

    public int getSelection() {
        return ((s15) this.a.b).t().r;
    }

    public int getStrokeWidth() {
        return ((s15) this.a.b).t().g;
    }

    public int getUnselectedColor() {
        return ((s15) this.a.b).t().i;
    }

    public final void h() {
        if (((s15) this.a.b).t().l) {
            int i = ((s15) this.a.b).t().q;
            int visibility = getVisibility();
            if (visibility != 0 && i > 1) {
                setVisibility(0);
            } else {
                if (visibility == 4 || i > 1) {
                    return;
                }
                setVisibility(4);
            }
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a(getParent());
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        f();
        super.onDetachedFromWindow();
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x013d  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onDraw(android.graphics.Canvas r21) {
        /*
            Method dump skipped, instruction units count: 1034
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.rd.PageIndicatorView2.onDraw(android.graphics.Canvas):void");
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        s15 s15Var = (s15) this.a.b;
        z51 z51Var = (z51) s15Var.d;
        ak1 ak1Var = (ak1) s15Var.b;
        z51Var.getClass();
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        int i5 = ak1Var.q;
        int i6 = ak1Var.a;
        int i7 = ak1Var.g;
        int i8 = ak1Var.b;
        int i9 = ak1Var.c;
        int i10 = ak1Var.d;
        int i11 = ak1Var.e;
        int i12 = ak1Var.f;
        int i13 = i6 * 2;
        hl2 hl2VarB = ak1Var.b();
        hl2 hl2Var = hl2.a;
        if (i5 != 0) {
            i4 = (i13 * i5) + (i7 * 2 * i5) + ((i5 - 1) * i8);
            i3 = i13 + i7;
            if (hl2VarB != hl2Var) {
                i4 = i3;
                i3 = i4;
            }
        } else {
            i3 = 0;
            i4 = 0;
        }
        if (ak1Var.a() == xg.h) {
            if (hl2VarB == hl2Var) {
                i3 *= 2;
            } else {
                i4 *= 2;
            }
        }
        int i14 = i4 + i9 + i11;
        int i15 = i3 + i10 + i12;
        if (mode != 1073741824) {
            size = mode == Integer.MIN_VALUE ? Math.min(i14, size) : i14;
        }
        if (mode2 != 1073741824) {
            size2 = mode2 == Integer.MIN_VALUE ? Math.min(i15, size2) : i15;
        }
        if (size < 0) {
            size = 0;
        }
        Pair pair = new Pair(Integer.valueOf(size), Integer.valueOf(size2 >= 0 ? size2 : 0));
        setMeasuredDimension(((Integer) pair.first).intValue(), ((Integer) pair.second).intValue());
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof mu2)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        ak1 ak1VarT = ((s15) this.a.b).t();
        mu2 mu2Var = (mu2) parcelable;
        ak1VarT.r = mu2Var.a;
        ak1VarT.s = mu2Var.b;
        ak1VarT.t = mu2Var.c;
        super.onRestoreInstanceState(mu2Var.getSuperState());
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        ak1 ak1VarT = ((s15) this.a.b).t();
        mu2 mu2Var = new mu2(super.onSaveInstanceState());
        mu2Var.a = ak1VarT.r;
        mu2Var.b = ak1VarT.s;
        mu2Var.c = ak1VarT.t;
        return mu2Var;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        if (!((s15) this.a.b).t().n) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            e();
        } else if (action == 1) {
            d();
        }
        return false;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ((s15) ((s15) this.a.b).c).getClass();
        if (motionEvent != null && motionEvent.getAction() == 1) {
            motionEvent.getX();
            motionEvent.getY();
        }
        return true;
    }

    public void setAnimationDuration(long j) {
        ((s15) this.a.b).t().p = j;
    }

    public void setAnimationType(xg xgVar) {
        this.a.w(null);
        bk1 bk1Var = this.a;
        if (xgVar != null) {
            ((s15) bk1Var.b).t().w = xgVar;
        } else {
            ((s15) bk1Var.b).t().w = xg.a;
        }
        invalidate();
    }

    public void setAutoVisibility(boolean z) {
        if (!z) {
            setVisibility(0);
        }
        ((s15) this.a.b).t().l = z;
        h();
    }

    public void setClickListener(xq0 xq0Var) {
        ((s15) ((s15) this.a.b).c).getClass();
    }

    public void setCount(int i) {
        if (i < 0 || ((s15) this.a.b).t().q == i) {
            return;
        }
        ((s15) this.a.b).t().q = i;
        h();
        requestLayout();
    }

    public void setDynamicCount(boolean z) {
        ViewPager2 viewPager2;
        ((s15) this.a.b).t().m = z;
        if (!z) {
            f();
            return;
        }
        if (this.b != null || (viewPager2 = this.d) == null || viewPager2.getAdapter() == null) {
            return;
        }
        this.b = new u71(1, this);
        try {
            this.d.getAdapter().p(this.b);
        } catch (IllegalStateException e) {
            e.printStackTrace();
        }
    }

    public void setFadeOnIdle(boolean z) {
        ((s15) this.a.b).t().n = z;
        if (z) {
            d();
        } else {
            e();
        }
    }

    public void setIdleDuration(long j) {
        ((s15) this.a.b).t().o = j;
        if (((s15) this.a.b).t().n) {
            d();
        } else {
            e();
        }
    }

    public void setInteractiveAnimation(boolean z) {
        ((s15) this.a.b).t().k = z;
        this.e = z;
    }

    public void setOrientation(hl2 hl2Var) {
        if (hl2Var != null) {
            ((s15) this.a.b).t().v = hl2Var;
            requestLayout();
        }
    }

    public void setPadding(int i) {
        if (i < 0) {
            i = 0;
        }
        ((s15) this.a.b).t().b = qg0.t(i);
        invalidate();
    }

    public void setRadius(int i) {
        if (i < 0) {
            i = 0;
        }
        ((s15) this.a.b).t().a = qg0.t(i);
        invalidate();
    }

    public void setRtlMode(db3 db3Var) {
        ak1 ak1VarT = ((s15) this.a.b).t();
        if (db3Var == null) {
            ak1VarT.x = db3.b;
        } else {
            ak1VarT.x = db3Var;
        }
        if (this.d == null) {
            return;
        }
        int currentItem = ak1VarT.r;
        if (c()) {
            currentItem = (ak1VarT.q - 1) - currentItem;
        } else {
            ViewPager2 viewPager2 = this.d;
            if (viewPager2 != null) {
                currentItem = viewPager2.getCurrentItem();
            }
        }
        ak1VarT.t = currentItem;
        ak1VarT.s = currentItem;
        ak1VarT.r = currentItem;
        invalidate();
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x0006 A[PHI: r0
      0x0006: PHI (r0v2 float) = (r0v0 float), (r0v1 float) binds: [B:3:0x0004, B:6:0x000d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setScaleFactor(float r3) {
        /*
            r2 = this;
            r0 = 1065353216(0x3f800000, float:1.0)
            int r1 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r1 <= 0) goto L8
        L6:
            r3 = r0
            goto L10
        L8:
            r0 = 1050253722(0x3e99999a, float:0.3)
            int r1 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r1 >= 0) goto L10
            goto L6
        L10:
            bk1 r2 = r2.a
            java.lang.Object r2 = r2.b
            s15 r2 = (defpackage.s15) r2
            ak1 r2 = r2.t()
            r2.h = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.rd.PageIndicatorView2.setScaleFactor(float):void");
    }

    public void setSelected(int i) {
        ak1 ak1VarT = ((s15) this.a.b).t();
        xg xgVarA = ak1VarT.a();
        ak1VarT.w = xg.a;
        setSelection(i);
        ak1VarT.w = xgVarA;
    }

    public void setSelectedColor(int i) {
        ((s15) this.a.b).t().j = i;
        invalidate();
    }

    public void setSelection(int i) {
        Animator animator;
        ak1 ak1VarT = ((s15) this.a.b).t();
        int i2 = ((s15) this.a.b).t().q - 1;
        if (i < 0) {
            i = 0;
        } else if (i > i2) {
            i = i2;
        }
        int i3 = ak1VarT.r;
        if (i == i3 || i == ak1VarT.s) {
            return;
        }
        ak1VarT.k = false;
        ak1VarT.t = i3;
        ak1VarT.s = i;
        ak1VarT.r = i;
        sg sgVar = (sg) ((wa1) this.a.c).b;
        if (sgVar != null) {
            xq xqVar = sgVar.c;
            if (xqVar != null && (animator = xqVar.c) != null && animator.isStarted()) {
                xqVar.c.end();
            }
            sgVar.f = false;
            sgVar.e = 0.0f;
            sgVar.a();
        }
    }

    public void setStrokeWidth(float f) {
        int i = ((s15) this.a.b).t().a;
        if (f < 0.0f) {
            f = 0.0f;
        } else {
            float f2 = i;
            if (f > f2) {
                f = f2;
            }
        }
        ((s15) this.a.b).t().g = (int) f;
        invalidate();
    }

    public void setUnselectedColor(int i) {
        ((s15) this.a.b).t().i = i;
        invalidate();
    }

    public void setViewPager(ViewPager2 viewPager2) {
        ViewPager2 viewPager22 = this.d;
        if (viewPager22 != null) {
            ((ArrayList) viewPager22.c.b).remove(this.c);
            this.d = null;
        }
        if (viewPager2 == null) {
            return;
        }
        this.d = viewPager2;
        ((ArrayList) viewPager2.c.b).add(this.c);
        this.d.setOnTouchListener(this);
        ((s15) this.a.b).t().u = this.d.getId();
        setDynamicCount(((s15) this.a.b).t().m);
        g();
    }

    public PageIndicatorView2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f = new cd(18, this);
        b(attributeSet);
    }

    public PageIndicatorView2(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f = new cd(18, this);
        b(attributeSet);
    }

    public PageIndicatorView2(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.f = new cd(18, this);
        b(attributeSet);
    }

    public void setPadding(float f) {
        if (f < 0.0f) {
            f = 0.0f;
        }
        ((s15) this.a.b).t().b = (int) f;
        invalidate();
    }

    public void setRadius(float f) {
        if (f < 0.0f) {
            f = 0.0f;
        }
        ((s15) this.a.b).t().a = (int) f;
        invalidate();
    }

    public void setStrokeWidth(int i) {
        int iT = qg0.t(i);
        int i2 = ((s15) this.a.b).t().a;
        if (iT < 0) {
            iT = 0;
        } else if (iT > i2) {
            iT = i2;
        }
        ((s15) this.a.b).t().g = iT;
        invalidate();
    }
}
