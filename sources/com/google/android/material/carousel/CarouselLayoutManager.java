package com.google.android.material.carousel;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.a;
import com.tombayley.volumepanel.R;
import defpackage.d00;
import defpackage.e00;
import defpackage.f00;
import defpackage.f33;
import defpackage.j33;
import defpackage.js0;
import defpackage.k33;
import defpackage.pk4;
import defpackage.qn1;
import defpackage.xw;
import defpackage.y23;
import defpackage.zz2;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class CarouselLayoutManager extends a implements j33 {
    public final js0 p;
    public qn1 q;
    public final View.OnLayoutChangeListener r;

    public CarouselLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        new e00();
        this.r = new View.OnLayoutChangeListener() { // from class: c00
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
                if (i5 - i3 == i9 - i7 && i6 - i4 == i10 - i8) {
                    return;
                }
                view.post(new d5(9, this.a));
            }
        };
        this.p = new js0();
        B0();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, zz2.e);
            typedArrayObtainStyledAttributes.getInt(0, 0);
            B0();
            T0(typedArrayObtainStyledAttributes.getInt(0, 0));
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // androidx.recyclerview.widget.a
    public final boolean A0(RecyclerView recyclerView, View view, Rect rect, boolean z, boolean z2) {
        return false;
    }

    @Override // androidx.recyclerview.widget.a
    public final y23 C() {
        return new y23(-2, -2);
    }

    @Override // androidx.recyclerview.widget.a
    public final int C0(int i, f33 f33Var, k33 k33Var) {
        if (!R0() || G() == 0 || i == 0) {
            return 0;
        }
        f33Var.d(0);
        xw.p("All children of a RecyclerView using CarouselLayoutManager must use MaskableFrameLayout as their root ViewGroup.");
        return 0;
    }

    @Override // androidx.recyclerview.widget.a
    public final void D0(int i) {
    }

    @Override // androidx.recyclerview.widget.a
    public final int E0(int i, f33 f33Var, k33 k33Var) {
        if (!p() || G() == 0 || i == 0) {
            return 0;
        }
        f33Var.d(0);
        xw.p("All children of a RecyclerView using CarouselLayoutManager must use MaskableFrameLayout as their root ViewGroup.");
        return 0;
    }

    @Override // androidx.recyclerview.widget.a
    public final void K(View view, Rect rect) {
        RecyclerView.O(view, rect);
        rect.centerY();
        if (R0()) {
            rect.centerX();
        }
        throw null;
    }

    @Override // androidx.recyclerview.widget.a
    public final void N0(RecyclerView recyclerView, int i) {
        d00 d00Var = new d00(recyclerView.getContext());
        d00Var.a = i;
        O0(d00Var);
    }

    public final float Q0(float f, float f2) {
        return S0() ? f - f2 : f + f2;
    }

    public final boolean R0() {
        return this.q.a == 0;
    }

    public final boolean S0() {
        return R0() && this.b.getLayoutDirection() == 1;
    }

    public final void T0(int i) {
        f00 f00Var;
        if (i != 0 && i != 1) {
            xw.l(pk4.k(i, "invalid orientation:"));
            return;
        }
        m(null);
        qn1 qn1Var = this.q;
        if (qn1Var == null || i != qn1Var.a) {
            if (i == 0) {
                f00Var = new f00(this, 1);
            } else {
                if (i != 1) {
                    xw.l("invalid orientation");
                    return;
                }
                f00Var = new f00(this, 0);
            }
            this.q = f00Var;
            B0();
        }
    }

    @Override // androidx.recyclerview.widget.a
    public final boolean V() {
        return true;
    }

    @Override // defpackage.j33
    public final PointF a(int i) {
        return null;
    }

    @Override // androidx.recyclerview.widget.a
    public final void c0(RecyclerView recyclerView) {
        Context context = recyclerView.getContext();
        js0 js0Var = this.p;
        float dimension = js0Var.a;
        if (dimension <= 0.0f) {
            dimension = context.getResources().getDimension(R.dimen.m3_carousel_small_item_size_min);
        }
        js0Var.a = dimension;
        float dimension2 = js0Var.b;
        if (dimension2 <= 0.0f) {
            dimension2 = context.getResources().getDimension(R.dimen.m3_carousel_small_item_size_max);
        }
        js0Var.b = dimension2;
        B0();
        recyclerView.addOnLayoutChangeListener(this.r);
    }

    @Override // androidx.recyclerview.widget.a
    public final void d0(RecyclerView recyclerView) {
        recyclerView.removeOnLayoutChangeListener(this.r);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0058  */
    @Override // androidx.recyclerview.widget.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View e0(android.view.View r5, int r6, defpackage.f33 r7, defpackage.k33 r8) {
        /*
            r4 = this;
            int r7 = r4.G()
            r8 = 0
            if (r7 != 0) goto L9
            goto L96
        L9:
            qn1 r7 = r4.q
            int r7 = r7.a
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = -1
            r2 = 1
            if (r6 == r2) goto L47
            r3 = 2
            if (r6 == r3) goto L3d
            r3 = 17
            if (r6 == r3) goto L4c
            r3 = 33
            if (r6 == r3) goto L49
            r3 = 66
            if (r6 == r3) goto L3f
            r3 = 130(0x82, float:1.82E-43)
            if (r6 == r3) goto L3b
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r3 = "Unknown focus request:"
            r7.<init>(r3)
            r7.append(r6)
            java.lang.String r6 = r7.toString()
            java.lang.String r7 = "CarouselLayoutManager"
            android.util.Log.d(r7, r6)
        L39:
            r6 = r0
            goto L55
        L3b:
            if (r7 != r2) goto L39
        L3d:
            r6 = r2
            goto L55
        L3f:
            if (r7 != 0) goto L39
            boolean r6 = r4.S0()
            if (r6 == 0) goto L3d
        L47:
            r6 = r1
            goto L55
        L49:
            if (r7 != r2) goto L39
            goto L47
        L4c:
            if (r7 != 0) goto L39
            boolean r6 = r4.S0()
            if (r6 == 0) goto L47
            goto L3d
        L55:
            if (r6 != r0) goto L58
            goto L96
        L58:
            r7 = 0
            if (r6 != r1) goto L8b
            int r5 = androidx.recyclerview.widget.a.R(r5)
            if (r5 != 0) goto L62
            goto L96
        L62:
            android.view.View r5 = r4.F(r7)
            int r5 = androidx.recyclerview.widget.a.R(r5)
            int r5 = r5 - r2
            if (r5 < 0) goto L7a
            int r6 = r4.Q()
            if (r5 < r6) goto L74
            goto L7a
        L74:
            qn1 r4 = r4.q
            r4.j()
            throw r8
        L7a:
            boolean r5 = r4.S0()
            if (r5 == 0) goto L86
            int r5 = r4.G()
            int r7 = r5 + (-1)
        L86:
            android.view.View r4 = r4.F(r7)
            return r4
        L8b:
            int r5 = androidx.recyclerview.widget.a.R(r5)
            int r6 = r4.Q()
            int r6 = r6 - r2
            if (r5 != r6) goto L97
        L96:
            return r8
        L97:
            int r5 = r4.G()
            int r5 = r5 - r2
            android.view.View r5 = r4.F(r5)
            int r5 = androidx.recyclerview.widget.a.R(r5)
            int r5 = r5 + r2
            if (r5 < 0) goto Lb4
            int r6 = r4.Q()
            if (r5 < r6) goto Lae
            goto Lb4
        Lae:
            qn1 r4 = r4.q
            r4.j()
            throw r8
        Lb4:
            boolean r5 = r4.S0()
            if (r5 == 0) goto Lbb
            goto Lc1
        Lbb:
            int r5 = r4.G()
            int r7 = r5 + (-1)
        Lc1:
            android.view.View r4 = r4.F(r7)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.carousel.CarouselLayoutManager.e0(android.view.View, int, f33, k33):android.view.View");
    }

    @Override // androidx.recyclerview.widget.a
    public final void f0(AccessibilityEvent accessibilityEvent) {
        super.f0(accessibilityEvent);
        if (G() > 0) {
            accessibilityEvent.setFromIndex(a.R(F(0)));
            accessibilityEvent.setToIndex(a.R(F(G() - 1)));
        }
    }

    @Override // androidx.recyclerview.widget.a
    public final void j0(int i, int i2) {
        Q();
    }

    @Override // androidx.recyclerview.widget.a
    public final void k0() {
        Q();
    }

    @Override // androidx.recyclerview.widget.a
    public final void m0(int i, int i2) {
        Q();
    }

    @Override // androidx.recyclerview.widget.a
    public final boolean o() {
        return R0();
    }

    @Override // androidx.recyclerview.widget.a
    public final boolean p() {
        return !R0();
    }

    @Override // androidx.recyclerview.widget.a
    public final void p0(f33 f33Var, k33 k33Var) {
        if (k33Var.b() > 0) {
            if ((R0() ? this.n : this.o) > 0.0f) {
                S0();
                f33Var.d(0);
                xw.p("All children of a RecyclerView using CarouselLayoutManager must use MaskableFrameLayout as their root ViewGroup.");
                return;
            }
        }
        x0(f33Var);
    }

    @Override // androidx.recyclerview.widget.a
    public final void q0(k33 k33Var) {
        if (G() == 0) {
            return;
        }
        a.R(F(0));
    }

    @Override // androidx.recyclerview.widget.a
    public final int u(k33 k33Var) {
        G();
        return 0;
    }

    @Override // androidx.recyclerview.widget.a
    public final int v(k33 k33Var) {
        return 0;
    }

    @Override // androidx.recyclerview.widget.a
    public final int w(k33 k33Var) {
        return 0;
    }

    @Override // androidx.recyclerview.widget.a
    public final int x(k33 k33Var) {
        G();
        return 0;
    }

    @Override // androidx.recyclerview.widget.a
    public final int y(k33 k33Var) {
        return 0;
    }

    @Override // androidx.recyclerview.widget.a
    public final int z(k33 k33Var) {
        return 0;
    }

    public CarouselLayoutManager() {
        js0 js0Var = new js0();
        new e00();
        this.r = new View.OnLayoutChangeListener() { // from class: c00
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
                if (i5 - i3 == i9 - i7 && i6 - i4 == i10 - i8) {
                    return;
                }
                view.post(new d5(9, this.a));
            }
        };
        this.p = js0Var;
        B0();
        T0(0);
    }
}
