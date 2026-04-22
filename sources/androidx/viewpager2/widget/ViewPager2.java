package androidx.viewpager2.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;
import androidx.recyclerview.widget.a;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import defpackage.cb4;
import defpackage.cd;
import defpackage.cm2;
import defpackage.db4;
import defpackage.eb4;
import defpackage.fb4;
import defpackage.hb4;
import defpackage.he3;
import defpackage.ib4;
import defpackage.ie3;
import defpackage.jb4;
import defpackage.k24;
import defpackage.kb4;
import defpackage.ki4;
import defpackage.km0;
import defpackage.m71;
import defpackage.nm4;
import defpackage.p02;
import defpackage.p23;
import defpackage.pk4;
import defpackage.s94;
import defpackage.t3;
import defpackage.t90;
import defpackage.v03;
import defpackage.v23;
import defpackage.v61;
import defpackage.v71;
import defpackage.vr;
import defpackage.w61;
import defpackage.xw;
import defpackage.ye2;
import defpackage.yn3;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ViewPager2 extends ViewGroup {
    public final Rect a;
    public final Rect b;
    public final t90 c;
    public int d;
    public boolean e;
    public final cb4 f;
    public fb4 g;
    public int h;
    public Parcelable i;
    public jb4 j;
    public ib4 k;
    public ie3 l;
    public t90 m;
    public ye2 n;
    public cm2 o;
    public v23 p;
    public boolean q;
    public boolean r;
    public int s;
    public k24 t;

    public ViewPager2(Context context) {
        super(context);
        this.a = new Rect();
        this.b = new Rect();
        this.c = new t90();
        this.e = false;
        this.f = new cb4(0, this);
        this.h = -1;
        this.p = null;
        this.q = false;
        this.r = true;
        this.s = -1;
        a(context, null);
    }

    public final void a(Context context, AttributeSet attributeSet) {
        this.t = new k24(this);
        jb4 jb4Var = new jb4(this, context);
        this.j = jb4Var;
        jb4Var.setId(View.generateViewId());
        this.j.setDescendantFocusability(131072);
        fb4 fb4Var = new fb4(this);
        this.g = fb4Var;
        this.j.setLayoutManager(fb4Var);
        int i = 1;
        this.j.setScrollingTouchSlop(1);
        int[] iArr = v03.a;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr);
        s94.m(this, context, iArr, attributeSet, typedArrayObtainStyledAttributes, 0);
        int i2 = 0;
        try {
            setOrientation(typedArrayObtainStyledAttributes.getInt(0, 0));
            typedArrayObtainStyledAttributes.recycle();
            this.j.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            jb4 jb4Var2 = this.j;
            eb4 eb4Var = new eb4();
            if (jb4Var2.D == null) {
                jb4Var2.D = new ArrayList();
            }
            jb4Var2.D.add(eb4Var);
            ie3 ie3Var = new ie3(this);
            this.l = ie3Var;
            this.n = new ye2(21, ie3Var);
            ib4 ib4Var = new ib4(this);
            this.k = ib4Var;
            jb4 jb4Var3 = this.j;
            jb4 jb4Var4 = ib4Var.a;
            if (jb4Var4 != jb4Var3) {
                yn3 yn3Var = ib4Var.b;
                if (jb4Var4 != null) {
                    ArrayList arrayList = jb4Var4.k0;
                    if (arrayList != null) {
                        arrayList.remove(yn3Var);
                    }
                    ib4Var.a.setOnFlingListener(null);
                }
                ib4Var.a = jb4Var3;
                if (jb4Var3 != null) {
                    if (jb4Var3.getOnFlingListener() != null) {
                        xw.p("An instance of OnFlingListener already set.");
                        return;
                    }
                    ib4Var.a.i(yn3Var);
                    ib4Var.a.setOnFlingListener(ib4Var);
                    new Scroller(ib4Var.a.getContext(), new DecelerateInterpolator());
                    ib4Var.g();
                }
            }
            this.j.i(this.l);
            t90 t90Var = new t90();
            this.m = t90Var;
            this.l.a = t90Var;
            db4 db4Var = new db4(this, i2);
            db4 db4Var2 = new db4(this, i);
            ((ArrayList) t90Var.b).add(db4Var);
            ((ArrayList) this.m.b).add(db4Var2);
            k24 k24Var = this.t;
            jb4 jb4Var5 = this.j;
            k24Var.getClass();
            jb4Var5.setImportantForAccessibility(2);
            k24Var.d = new cb4(i, k24Var);
            ViewPager2 viewPager2 = (ViewPager2) k24Var.e;
            if (viewPager2.getImportantForAccessibility() == 0) {
                viewPager2.setImportantForAccessibility(1);
            }
            ((ArrayList) this.m.b).add(this.c);
            cm2 cm2Var = new cm2();
            this.o = cm2Var;
            ((ArrayList) this.m.b).add(cm2Var);
            jb4 jb4Var6 = this.j;
            attachViewToParent(jb4Var6, 0, jb4Var6.getLayoutParams());
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public final void b() {
        p23 adapter;
        String next;
        w61 w61VarS;
        if (this.h == -1 || (adapter = getAdapter()) == null) {
            return;
        }
        Parcelable parcelable = this.i;
        if (parcelable != null) {
            if (adapter instanceof v71) {
                v71 v71Var = (v71) adapter;
                p02 p02Var = v71Var.f;
                p02 p02Var2 = v71Var.g;
                if (!p02Var2.f() || !p02Var.f()) {
                    xw.p("Expected the adapter to be 'fresh' while restoring state.");
                    return;
                }
                Bundle bundle = (Bundle) parcelable;
                if (bundle.getClassLoader() == null) {
                    bundle.setClassLoader(v71Var.getClass().getClassLoader());
                }
                Iterator<String> it = bundle.keySet().iterator();
                while (true) {
                    int i = 2;
                    if (it.hasNext()) {
                        next = it.next();
                        if (next.startsWith("f#") && next.length() > 2) {
                            long j = Long.parseLong(next.substring(2));
                            m71 m71Var = v71Var.e;
                            m71Var.getClass();
                            String string = bundle.getString(next);
                            if (string == null) {
                                w61VarS = null;
                            } else {
                                w61VarS = m71Var.c.s(string);
                                if (w61VarS == null) {
                                    m71Var.d0(new IllegalStateException("Fragment no longer exists for key " + next + ": unique id " + string));
                                    throw null;
                                }
                            }
                            p02Var.h(w61VarS, j);
                        } else {
                            if (!next.startsWith("s#") || next.length() <= 2) {
                                break;
                            }
                            long j2 = Long.parseLong(next.substring(2));
                            v61 v61Var = (v61) bundle.getParcelable(next);
                            if (v71Var.s(j2)) {
                                p02Var2.h(v61Var, j2);
                            }
                        }
                    } else if (!p02Var.f()) {
                        v71Var.l = true;
                        v71Var.k = true;
                        v71Var.u();
                        Handler handler = new Handler(Looper.getMainLooper());
                        cd cdVar = new cd(13, v71Var);
                        v71Var.d.a(new km0(i, handler, cdVar));
                        handler.postDelayed(cdVar, 10000L);
                    }
                }
                xw.l("Unexpected key in savedState: ".concat(next));
                return;
            }
            this.i = null;
        }
        int iMax = Math.max(0, Math.min(this.h, adapter.a() - 1));
        this.d = iMax;
        this.h = -1;
        this.j.j0(iMax);
        this.t.c();
    }

    public final void c(int i, boolean z) {
        Object obj = this.n.b;
        d(i, z);
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i) {
        return this.j.canScrollHorizontally(i);
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i) {
        return this.j.canScrollVertically(i);
    }

    public final void d(int i, boolean z) {
        t90 t90Var;
        p23 adapter = getAdapter();
        if (adapter == null) {
            if (this.h != -1) {
                this.h = Math.max(i, 0);
                return;
            }
            return;
        }
        if (adapter.a() <= 0) {
            return;
        }
        int iMin = Math.min(Math.max(i, 0), adapter.a() - 1);
        int i2 = this.d;
        if (iMin == i2 && this.l.f == 0) {
            return;
        }
        if (iMin == i2 && z) {
            return;
        }
        double d = i2;
        this.d = iMin;
        this.t.c();
        ie3 ie3Var = this.l;
        if (ie3Var.f != 0) {
            ie3Var.e();
            he3 he3Var = ie3Var.g;
            d = ((double) he3Var.a) + ((double) he3Var.b);
        }
        ie3 ie3Var2 = this.l;
        ie3Var2.getClass();
        ie3Var2.e = z ? 2 : 3;
        boolean z2 = ie3Var2.i != iMin;
        ie3Var2.i = iMin;
        ie3Var2.c(2);
        if (z2 && (t90Var = ie3Var2.a) != null) {
            t90Var.c(iMin);
        }
        if (!z) {
            this.j.j0(iMin);
            return;
        }
        double d2 = iMin;
        double dAbs = Math.abs(d2 - d);
        jb4 jb4Var = this.j;
        if (dAbs <= 3.0d) {
            jb4Var.m0(iMin);
            return;
        }
        jb4Var.j0(d2 > d ? iMin - 3 : iMin + 3);
        jb4 jb4Var2 = this.j;
        jb4Var2.post(new vr(iMin, jb4Var2));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray sparseArray) {
        Parcelable parcelable = (Parcelable) sparseArray.get(getId());
        if (parcelable instanceof kb4) {
            int i = ((kb4) parcelable).a;
            sparseArray.put(this.j.getId(), (Parcelable) sparseArray.get(i));
            sparseArray.remove(i);
        }
        super.dispatchRestoreInstanceState(sparseArray);
        b();
    }

    public final void e() {
        ib4 ib4Var = this.k;
        if (ib4Var == null) {
            xw.p("Design assumption violated.");
            return;
        }
        View viewD = ib4Var.d(this.g);
        if (viewD == null) {
            return;
        }
        this.g.getClass();
        int iR = a.R(viewD);
        if (iR != this.d && getScrollState() == 0) {
            this.m.c(iR);
        }
        this.e = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        this.t.getClass();
        this.t.getClass();
        return "androidx.viewpager.widget.ViewPager";
    }

    public p23 getAdapter() {
        return this.j.getAdapter();
    }

    public int getCurrentItem() {
        return this.d;
    }

    public int getItemDecorationCount() {
        return this.j.getItemDecorationCount();
    }

    public int getOffscreenPageLimit() {
        return this.s;
    }

    public int getOrientation() {
        return this.g.p == 1 ? 1 : 0;
    }

    public int getPageSize() {
        int height;
        int paddingBottom;
        jb4 jb4Var = this.j;
        if (getOrientation() == 0) {
            height = jb4Var.getWidth() - jb4Var.getPaddingLeft();
            paddingBottom = jb4Var.getPaddingRight();
        } else {
            height = jb4Var.getHeight() - jb4Var.getPaddingTop();
            paddingBottom = jb4Var.getPaddingBottom();
        }
        return height - paddingBottom;
    }

    public int getScrollState() {
        return this.l.f;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        int iA;
        int iA2;
        int iA3;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        ViewPager2 viewPager2 = (ViewPager2) this.t.e;
        if (viewPager2.getAdapter() == null) {
            iA = 0;
            iA2 = 0;
        } else if (viewPager2.getOrientation() == 1) {
            iA = viewPager2.getAdapter().a();
            iA2 = 1;
        } else {
            iA2 = viewPager2.getAdapter().a();
            iA = 1;
        }
        accessibilityNodeInfo.setCollectionInfo((AccessibilityNodeInfo.CollectionInfo) t3.a(iA, iA2, 0).a);
        p23 adapter = viewPager2.getAdapter();
        if (adapter == null || (iA3 = adapter.a()) == 0 || !viewPager2.r) {
            return;
        }
        if (viewPager2.d > 0) {
            accessibilityNodeInfo.addAction(UserMetadata.MAX_INTERNAL_KEY_SIZE);
        }
        if (viewPager2.d < iA3 - 1) {
            accessibilityNodeInfo.addAction(4096);
        }
        accessibilityNodeInfo.setScrollable(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int measuredWidth = this.j.getMeasuredWidth();
        int measuredHeight = this.j.getMeasuredHeight();
        int paddingLeft = getPaddingLeft();
        Rect rect = this.a;
        rect.left = paddingLeft;
        rect.right = (i3 - i) - getPaddingRight();
        rect.top = getPaddingTop();
        rect.bottom = (i4 - i2) - getPaddingBottom();
        Rect rect2 = this.b;
        Gravity.apply(8388659, measuredWidth, measuredHeight, rect, rect2);
        this.j.layout(rect2.left, rect2.top, rect2.right, rect2.bottom);
        if (this.e) {
            e();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        measureChild(this.j, i, i2);
        int measuredWidth = this.j.getMeasuredWidth();
        int measuredHeight = this.j.getMeasuredHeight();
        int measuredState = this.j.getMeasuredState();
        int paddingRight = getPaddingRight() + getPaddingLeft() + measuredWidth;
        int paddingBottom = getPaddingBottom() + getPaddingTop() + measuredHeight;
        setMeasuredDimension(View.resolveSizeAndState(Math.max(paddingRight, getSuggestedMinimumWidth()), i, measuredState), View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i2, measuredState << 16));
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof kb4)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        kb4 kb4Var = (kb4) parcelable;
        super.onRestoreInstanceState(kb4Var.getSuperState());
        this.h = kb4Var.b;
        this.i = kb4Var.c;
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        kb4 kb4Var = new kb4(super.onSaveInstanceState());
        kb4Var.a = this.j.getId();
        int i = this.h;
        if (i == -1) {
            i = this.d;
        }
        kb4Var.b = i;
        Parcelable parcelable = this.i;
        if (parcelable != null) {
            kb4Var.c = parcelable;
            return kb4Var;
        }
        p23 adapter = this.j.getAdapter();
        if (adapter instanceof v71) {
            v71 v71Var = (v71) adapter;
            p02 p02Var = v71Var.f;
            int iJ = p02Var.j();
            p02 p02Var2 = v71Var.g;
            Bundle bundle = new Bundle(p02Var2.j() + iJ);
            for (int i2 = 0; i2 < p02Var.j(); i2++) {
                long jG = p02Var.g(i2);
                w61 w61Var = (w61) p02Var.c(jG);
                if (w61Var != null && w61Var.z()) {
                    String strM = pk4.m(jG, "f#");
                    m71 m71Var = v71Var.e;
                    m71Var.getClass();
                    if (w61Var.r != m71Var) {
                        m71Var.d0(new IllegalStateException(nm4.i("Fragment ", w61Var, " is not currently in the FragmentManager")));
                        throw null;
                    }
                    bundle.putString(strM, w61Var.e);
                }
            }
            for (int i3 = 0; i3 < p02Var2.j(); i3++) {
                long jG2 = p02Var2.g(i3);
                if (v71Var.s(jG2)) {
                    bundle.putParcelable(pk4.m(jG2, "s#"), (Parcelable) p02Var2.c(jG2));
                }
            }
            kb4Var.c = bundle;
        }
        return kb4Var;
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        throw new IllegalStateException("ViewPager2 does not support direct child views");
    }

    @Override // android.view.View
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        this.t.getClass();
        if (i != 8192 && i != 4096) {
            return super.performAccessibilityAction(i, bundle);
        }
        k24 k24Var = this.t;
        k24Var.getClass();
        ViewPager2 viewPager2 = (ViewPager2) k24Var.e;
        if (i != 8192 && i != 4096) {
            ki4.i();
            return false;
        }
        int currentItem = i == 8192 ? viewPager2.getCurrentItem() - 1 : viewPager2.getCurrentItem() + 1;
        if (viewPager2.r) {
            viewPager2.d(currentItem, true);
        }
        return true;
    }

    public void setAdapter(p23 p23Var) {
        p23 adapter = this.j.getAdapter();
        k24 k24Var = this.t;
        if (adapter != null) {
            adapter.a.unregisterObserver((cb4) k24Var.d);
        } else {
            k24Var.getClass();
        }
        cb4 cb4Var = this.f;
        if (adapter != null) {
            adapter.a.unregisterObserver(cb4Var);
        }
        this.j.setAdapter(p23Var);
        this.d = 0;
        b();
        k24 k24Var2 = this.t;
        k24Var2.c();
        if (p23Var != null) {
            p23Var.p((cb4) k24Var2.d);
        }
        if (p23Var != null) {
            p23Var.p(cb4Var);
        }
    }

    public void setCurrentItem(int i) {
        c(i, true);
    }

    @Override // android.view.View
    public void setLayoutDirection(int i) {
        super.setLayoutDirection(i);
        this.t.c();
    }

    public void setOffscreenPageLimit(int i) {
        if (i < 1 && i != -1) {
            xw.l("Offscreen page limit must be OFFSCREEN_PAGE_LIMIT_DEFAULT or a number > 0");
        } else {
            this.s = i;
            this.j.requestLayout();
        }
    }

    public void setOrientation(int i) {
        this.g.q1(i);
        this.t.c();
    }

    public void setPageTransformer(hb4 hb4Var) {
        boolean z = this.q;
        if (hb4Var != null) {
            if (!z) {
                this.p = this.j.getItemAnimator();
                this.q = true;
            }
            this.j.setItemAnimator(null);
        } else if (z) {
            this.j.setItemAnimator(this.p);
            this.p = null;
            this.q = false;
        }
        this.o.getClass();
        if (hb4Var == null) {
            return;
        }
        this.o.getClass();
        this.o.getClass();
    }

    public void setUserInputEnabled(boolean z) {
        this.r = z;
        this.t.c();
    }

    public ViewPager2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = new Rect();
        this.b = new Rect();
        this.c = new t90();
        this.e = false;
        this.f = new cb4(0, this);
        this.h = -1;
        this.p = null;
        this.q = false;
        this.r = true;
        this.s = -1;
        a(context, attributeSet);
    }

    public ViewPager2(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = new Rect();
        this.b = new Rect();
        this.c = new t90();
        this.e = false;
        this.f = new cb4(0, this);
        this.h = -1;
        this.p = null;
        this.q = false;
        this.r = true;
        this.s = -1;
        a(context, attributeSet);
    }

    public ViewPager2(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.a = new Rect();
        this.b = new Rect();
        this.c = new t90();
        this.e = false;
        this.f = new cb4(0, this);
        this.h = -1;
        this.p = null;
        this.q = false;
        this.r = true;
        this.s = -1;
        a(context, attributeSet);
    }
}
