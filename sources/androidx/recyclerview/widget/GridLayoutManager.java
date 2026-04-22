package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import defpackage.f33;
import defpackage.k33;
import defpackage.ki4;
import defpackage.p23;
import defpackage.p3;
import defpackage.pk4;
import defpackage.s82;
import defpackage.s94;
import defpackage.u3;
import defpackage.uw1;
import defpackage.v3;
import defpackage.vw1;
import defpackage.ww1;
import defpackage.xc1;
import defpackage.xg0;
import defpackage.xw;
import defpackage.y23;
import defpackage.y40;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class GridLayoutManager extends LinearLayoutManager {
    public static final Set P = Collections.unmodifiableSet(new HashSet(Arrays.asList(17, 66, 33, 130)));
    public boolean E;
    public int F;
    public int[] G;
    public View[] H;
    public final SparseIntArray I;
    public final SparseIntArray J;
    public final xg0 K;
    public final Rect L;
    public int M;
    public int N;
    public int O;

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.E = false;
        this.F = -1;
        this.I = new SparseIntArray();
        this.J = new SparseIntArray();
        this.K = new xg0(20);
        this.L = new Rect();
        this.M = -1;
        this.N = -1;
        this.O = -1;
        G1(a.S(context, attributeSet, i, i2).b);
    }

    public final HashSet A1(int i, int i2) {
        HashSet hashSet = new HashSet();
        RecyclerView recyclerView = this.b;
        int iE1 = E1(i2, recyclerView.c, recyclerView.i0);
        for (int i3 = i; i3 < i + iE1; i3++) {
            hashSet.add(Integer.valueOf(i3));
        }
        return hashSet;
    }

    public final int B1(int i, int i2) {
        if (this.p != 1 || !i1()) {
            int[] iArr = this.G;
            return iArr[i2 + i] - iArr[i];
        }
        int[] iArr2 = this.G;
        int i3 = this.F;
        return iArr2[i3 - i] - iArr2[(i3 - i) - i2];
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.a
    public final y23 C() {
        return this.p == 0 ? new xc1(-2, -1) : new xc1(-1, -2);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.a
    public final int C0(int i, f33 f33Var, k33 k33Var) {
        H1();
        w1();
        return super.C0(i, f33Var, k33Var);
    }

    public final int C1(int i, f33 f33Var, k33 k33Var) {
        boolean z = k33Var.g;
        xg0 xg0Var = this.K;
        if (!z) {
            int i2 = this.F;
            xg0Var.getClass();
            return xg0.H(i, i2);
        }
        int iB = f33Var.b(i);
        if (iB != -1) {
            int i3 = this.F;
            xg0Var.getClass();
            return xg0.H(iB, i3);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. " + i);
        return 0;
    }

    @Override // androidx.recyclerview.widget.a
    public final y23 D(Context context, AttributeSet attributeSet) {
        xc1 xc1Var = new xc1(context, attributeSet);
        xc1Var.e = -1;
        xc1Var.f = 0;
        return xc1Var;
    }

    public final int D1(int i, f33 f33Var, k33 k33Var) {
        boolean z = k33Var.g;
        xg0 xg0Var = this.K;
        if (!z) {
            int i2 = this.F;
            xg0Var.getClass();
            return i % i2;
        }
        int i3 = this.J.get(i, -1);
        if (i3 != -1) {
            return i3;
        }
        int iB = f33Var.b(i);
        if (iB != -1) {
            int i4 = this.F;
            xg0Var.getClass();
            return iB % i4;
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i);
        return 0;
    }

    @Override // androidx.recyclerview.widget.a
    public final y23 E(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            xc1 xc1Var = new xc1((ViewGroup.MarginLayoutParams) layoutParams);
            xc1Var.e = -1;
            xc1Var.f = 0;
            return xc1Var;
        }
        xc1 xc1Var2 = new xc1(layoutParams);
        xc1Var2.e = -1;
        xc1Var2.f = 0;
        return xc1Var2;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.a
    public final int E0(int i, f33 f33Var, k33 k33Var) {
        H1();
        w1();
        return super.E0(i, f33Var, k33Var);
    }

    public final int E1(int i, f33 f33Var, k33 k33Var) {
        boolean z = k33Var.g;
        xg0 xg0Var = this.K;
        if (!z) {
            xg0Var.getClass();
            return 1;
        }
        int i2 = this.I.get(i, -1);
        if (i2 != -1) {
            return i2;
        }
        if (f33Var.b(i) != -1) {
            xg0Var.getClass();
            return 1;
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i);
        return 1;
    }

    public final void F1(View view, int i, boolean z) {
        int iH;
        int iH2;
        xc1 xc1Var = (xc1) view.getLayoutParams();
        Rect rect = xc1Var.b;
        int i2 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) xc1Var).topMargin + ((ViewGroup.MarginLayoutParams) xc1Var).bottomMargin;
        int i3 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) xc1Var).leftMargin + ((ViewGroup.MarginLayoutParams) xc1Var).rightMargin;
        int iB1 = B1(xc1Var.e, xc1Var.f);
        if (this.p == 1) {
            iH2 = a.H(false, iB1, i, i3, ((ViewGroup.MarginLayoutParams) xc1Var).width);
            iH = a.H(true, this.r.n(), this.m, i2, ((ViewGroup.MarginLayoutParams) xc1Var).height);
        } else {
            int iH3 = a.H(false, iB1, i, i2, ((ViewGroup.MarginLayoutParams) xc1Var).height);
            int iH4 = a.H(true, this.r.n(), this.l, i3, ((ViewGroup.MarginLayoutParams) xc1Var).width);
            iH = iH3;
            iH2 = iH4;
        }
        y23 y23Var = (y23) view.getLayoutParams();
        if (z ? M0(view, iH2, iH, y23Var) : K0(view, iH2, iH, y23Var)) {
            view.measure(iH2, iH);
        }
    }

    public final void G1(int i) {
        if (i == this.F) {
            return;
        }
        this.E = true;
        if (i < 1) {
            xw.l(pk4.k(i, "Span count should be at least 1. Provided "));
            return;
        }
        this.F = i;
        this.K.K();
        B0();
    }

    @Override // androidx.recyclerview.widget.a
    public final void H0(Rect rect, int i, int i2) {
        int iR;
        int iR2;
        if (this.G == null) {
            super.H0(rect, i, i2);
        }
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        if (this.p == 1) {
            int iHeight = rect.height() + paddingBottom;
            RecyclerView recyclerView = this.b;
            WeakHashMap weakHashMap = s94.a;
            iR2 = a.r(i2, iHeight, recyclerView.getMinimumHeight());
            int[] iArr = this.G;
            iR = a.r(i, iArr[iArr.length - 1] + paddingRight, this.b.getMinimumWidth());
        } else {
            int iWidth = rect.width() + paddingRight;
            RecyclerView recyclerView2 = this.b;
            WeakHashMap weakHashMap2 = s94.a;
            iR = a.r(i, iWidth, recyclerView2.getMinimumWidth());
            int[] iArr2 = this.G;
            iR2 = a.r(i2, iArr2[iArr2.length - 1] + paddingBottom, this.b.getMinimumHeight());
        }
        this.b.setMeasuredDimension(iR, iR2);
    }

    public final void H1() {
        int paddingBottom;
        int paddingTop;
        if (this.p == 1) {
            paddingBottom = this.n - getPaddingRight();
            paddingTop = getPaddingLeft();
        } else {
            paddingBottom = this.o - getPaddingBottom();
            paddingTop = getPaddingTop();
        }
        v1(paddingBottom - paddingTop);
    }

    @Override // androidx.recyclerview.widget.a
    public final int I(f33 f33Var, k33 k33Var) {
        if (this.p == 1) {
            return Math.min(this.F, Q());
        }
        if (k33Var.b() < 1) {
            return 0;
        }
        return C1(k33Var.b() - 1, f33Var, k33Var) + 1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.a
    public final boolean P0() {
        return this.z == null && !this.E;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void R0(k33 k33Var, ww1 ww1Var, y40 y40Var) {
        int i;
        int i2 = this.F;
        for (int i3 = 0; i3 < this.F && (i = ww1Var.d) >= 0 && i < k33Var.b() && i2 > 0; i3++) {
            y40Var.a(ww1Var.d, Math.max(0, ww1Var.g));
            this.K.getClass();
            i2--;
            ww1Var.d += ww1Var.e;
        }
    }

    @Override // androidx.recyclerview.widget.a
    public final int T(f33 f33Var, k33 k33Var) {
        if (this.p == 0) {
            return Math.min(this.F, Q());
        }
        if (k33Var.b() < 1) {
            return 0;
        }
        return C1(k33Var.b() - 1, f33Var, k33Var) + 1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final View d1(f33 f33Var, k33 k33Var, boolean z, boolean z2) {
        int i;
        int iG;
        int iG2 = G();
        int i2 = 1;
        if (z2) {
            iG = G() - 1;
            i = -1;
            i2 = -1;
        } else {
            i = iG2;
            iG = 0;
        }
        int iB = k33Var.b();
        W0();
        int iM = this.r.m();
        int i3 = this.r.i();
        View view = null;
        View view2 = null;
        while (iG != i) {
            View viewF = F(iG);
            int iR = a.R(viewF);
            if (iR >= 0 && iR < iB && D1(iR, f33Var, k33Var) == 0) {
                if (((y23) viewF.getLayoutParams()).a.j()) {
                    if (view2 == null) {
                        view2 = viewF;
                    }
                } else {
                    if (this.r.g(viewF) < i3 && this.r.d(viewF) >= iM) {
                        return viewF;
                    }
                    if (view == null) {
                        view = viewF;
                    }
                }
            }
            iG += i2;
        }
        return view != null ? view : view2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:62:0x00e2, code lost:
    
        if (r13 == (r2 > r15)) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x013f, code lost:
    
        if (r16 == null) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0141, code lost:
    
        return r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0142, code lost:
    
        return r17;
     */
    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View e0(android.view.View r23, int r24, defpackage.f33 r25, defpackage.k33 r26) {
        /*
            Method dump skipped, instruction units count: 323
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GridLayoutManager.e0(android.view.View, int, f33, k33):android.view.View");
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.a
    public final void g0(f33 f33Var, k33 k33Var, v3 v3Var) {
        super.g0(f33Var, k33Var, v3Var);
        v3Var.j(GridView.class.getName());
        p23 p23Var = this.b.m;
        if (p23Var == null || p23Var.a() <= 1) {
            return;
        }
        v3Var.b(p3.p);
    }

    @Override // androidx.recyclerview.widget.a
    public final void h0(f33 f33Var, k33 k33Var, View view, v3 v3Var) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof xc1)) {
            i0(view, v3Var);
            return;
        }
        xc1 xc1Var = (xc1) layoutParams;
        int iC1 = C1(xc1Var.a.d(), f33Var, k33Var);
        int i = this.p;
        int i2 = xc1Var.e;
        int i3 = xc1Var.f;
        if (i == 0) {
            v3Var.k(u3.b(false, i2, i3, iC1, 1));
        } else {
            v3Var.k(u3.b(false, iC1, 1, i2, i3));
        }
    }

    @Override // androidx.recyclerview.widget.a
    public final void j0(int i, int i2) {
        xg0 xg0Var = this.K;
        xg0Var.K();
        ((SparseIntArray) xg0Var.c).clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void j1(f33 f33Var, k33 k33Var, ww1 ww1Var, vw1 vw1Var) {
        int i;
        int i2;
        int i3;
        int iF;
        int paddingTop;
        int paddingLeft;
        int iH;
        int iH2;
        boolean z;
        int i4;
        View viewB;
        int iL = this.r.l();
        boolean z2 = iL != 1073741824;
        int i5 = G() > 0 ? this.G[this.F] : 0;
        if (z2) {
            H1();
        }
        boolean z3 = ww1Var.e == 1;
        int iD1 = this.F;
        if (!z3) {
            iD1 = D1(ww1Var.d, f33Var, k33Var) + E1(ww1Var.d, f33Var, k33Var);
        }
        int i6 = 0;
        while (i6 < this.F && (i4 = ww1Var.d) >= 0 && i4 < k33Var.b() && iD1 > 0) {
            int i7 = ww1Var.d;
            int iE1 = E1(i7, f33Var, k33Var);
            if (iE1 > this.F) {
                xw.l(pk4.n(s82.v(i7, iE1, "Item at position ", " requires ", " spans but GridLayoutManager has only "), this.F, " spans."));
                return;
            }
            iD1 -= iE1;
            if (iD1 < 0 || (viewB = ww1Var.b(f33Var)) == null) {
                break;
            }
            this.H[i6] = viewB;
            i6++;
        }
        if (i6 == 0) {
            vw1Var.b = true;
            return;
        }
        if (z3) {
            i3 = 1;
            i2 = i6;
            i = 0;
        } else {
            i = i6 - 1;
            i2 = -1;
            i3 = -1;
        }
        int i8 = 0;
        while (i != i2) {
            View view = this.H[i];
            xc1 xc1Var = (xc1) view.getLayoutParams();
            int iE12 = E1(a.R(view), f33Var, k33Var);
            xc1Var.f = iE12;
            xc1Var.e = i8;
            i8 += iE12;
            i += i3;
        }
        float f = 0.0f;
        int i9 = 0;
        for (int i10 = 0; i10 < i6; i10++) {
            View view2 = this.H[i10];
            if (ww1Var.k != null) {
                z = false;
                if (z3) {
                    l(view2, -1, true);
                } else {
                    l(view2, 0, true);
                }
            } else if (z3) {
                z = false;
                l(view2, -1, false);
            } else {
                z = false;
                l(view2, 0, false);
            }
            n(view2, this.L);
            F1(view2, iL, z);
            int iE = this.r.e(view2);
            if (iE > i9) {
                i9 = iE;
            }
            float f2 = (this.r.f(view2) * 1.0f) / ((xc1) view2.getLayoutParams()).f;
            if (f2 > f) {
                f = f2;
            }
        }
        if (z2) {
            v1(Math.max(Math.round(f * this.F), i5));
            i9 = 0;
            for (int i11 = 0; i11 < i6; i11++) {
                View view3 = this.H[i11];
                F1(view3, 1073741824, true);
                int iE2 = this.r.e(view3);
                if (iE2 > i9) {
                    i9 = iE2;
                }
            }
        }
        for (int i12 = 0; i12 < i6; i12++) {
            View view4 = this.H[i12];
            if (this.r.e(view4) != i9) {
                xc1 xc1Var2 = (xc1) view4.getLayoutParams();
                Rect rect = xc1Var2.b;
                int i13 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) xc1Var2).topMargin + ((ViewGroup.MarginLayoutParams) xc1Var2).bottomMargin;
                int i14 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) xc1Var2).leftMargin + ((ViewGroup.MarginLayoutParams) xc1Var2).rightMargin;
                int iB1 = B1(xc1Var2.e, xc1Var2.f);
                if (this.p == 1) {
                    iH2 = a.H(false, iB1, 1073741824, i14, ((ViewGroup.MarginLayoutParams) xc1Var2).width);
                    iH = View.MeasureSpec.makeMeasureSpec(i9 - i13, 1073741824);
                } else {
                    int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i9 - i14, 1073741824);
                    iH = a.H(false, iB1, 1073741824, i13, ((ViewGroup.MarginLayoutParams) xc1Var2).height);
                    iH2 = iMakeMeasureSpec;
                }
                if (M0(view4, iH2, iH, (y23) view4.getLayoutParams())) {
                    view4.measure(iH2, iH);
                }
            }
        }
        vw1Var.a = i9;
        int i15 = this.p;
        int i16 = ww1Var.f;
        int iF2 = ww1Var.b;
        if (i15 != 1) {
            if (i16 == -1) {
                paddingLeft = iF2 - i9;
                paddingTop = 0;
                iF = iF2;
            } else {
                iF = iF2 + i9;
                paddingTop = 0;
                paddingLeft = iF2;
            }
            iF2 = paddingTop;
        } else if (i16 == -1) {
            paddingTop = iF2 - i9;
            paddingLeft = 0;
            iF = 0;
        } else {
            iF = 0;
            paddingTop = iF2;
            iF2 += i9;
            paddingLeft = 0;
        }
        int i17 = 0;
        while (true) {
            View[] viewArr = this.H;
            if (i17 >= i6) {
                Arrays.fill(viewArr, (Object) null);
                return;
            }
            View view5 = viewArr[i17];
            xc1 xc1Var3 = (xc1) view5.getLayoutParams();
            if (this.p != 1) {
                paddingTop = getPaddingTop() + this.G[xc1Var3.e];
                iF2 = this.r.f(view5) + paddingTop;
            } else if (i1()) {
                int paddingLeft2 = getPaddingLeft() + this.G[this.F - xc1Var3.e];
                iF = paddingLeft2;
                paddingLeft = paddingLeft2 - this.r.f(view5);
            } else {
                paddingLeft = getPaddingLeft() + this.G[xc1Var3.e];
                iF = this.r.f(view5) + paddingLeft;
            }
            a.Y(view5, paddingLeft, paddingTop, iF, iF2);
            if (xc1Var3.a.j() || xc1Var3.a.m()) {
                vw1Var.c = true;
            }
            vw1Var.d = view5.hasFocusable() | vw1Var.d;
            i17++;
        }
    }

    @Override // androidx.recyclerview.widget.a
    public final void k0() {
        xg0 xg0Var = this.K;
        xg0Var.K();
        ((SparseIntArray) xg0Var.c).clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void k1(f33 f33Var, k33 k33Var, uw1 uw1Var, int i) {
        H1();
        if (k33Var.b() > 0 && !k33Var.g) {
            boolean z = i == 1;
            int iD1 = D1(uw1Var.b, f33Var, k33Var);
            if (z) {
                while (iD1 > 0) {
                    int i2 = uw1Var.b;
                    if (i2 <= 0) {
                        break;
                    }
                    int i3 = i2 - 1;
                    uw1Var.b = i3;
                    iD1 = D1(i3, f33Var, k33Var);
                }
            } else {
                int iB = k33Var.b() - 1;
                int i4 = uw1Var.b;
                while (i4 < iB) {
                    int i5 = i4 + 1;
                    int iD12 = D1(i5, f33Var, k33Var);
                    if (iD12 <= iD1) {
                        break;
                    }
                    i4 = i5;
                    iD1 = iD12;
                }
                uw1Var.b = i4;
            }
        }
        w1();
    }

    @Override // androidx.recyclerview.widget.a
    public final void l0(int i, int i2) {
        xg0 xg0Var = this.K;
        xg0Var.K();
        ((SparseIntArray) xg0Var.c).clear();
    }

    @Override // androidx.recyclerview.widget.a
    public final void m0(int i, int i2) {
        xg0 xg0Var = this.K;
        xg0Var.K();
        ((SparseIntArray) xg0Var.c).clear();
    }

    @Override // androidx.recyclerview.widget.a
    public final void o0(RecyclerView recyclerView, int i, int i2) {
        xg0 xg0Var = this.K;
        xg0Var.K();
        ((SparseIntArray) xg0Var.c).clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.a
    public final void p0(f33 f33Var, k33 k33Var) {
        boolean z = k33Var.g;
        SparseIntArray sparseIntArray = this.J;
        SparseIntArray sparseIntArray2 = this.I;
        if (z) {
            int iG = G();
            for (int i = 0; i < iG; i++) {
                xc1 xc1Var = (xc1) F(i).getLayoutParams();
                int iD = xc1Var.a.d();
                sparseIntArray2.put(iD, xc1Var.f);
                sparseIntArray.put(iD, xc1Var.e);
            }
        }
        super.p0(f33Var, k33Var);
        sparseIntArray2.clear();
        sparseIntArray.clear();
    }

    @Override // androidx.recyclerview.widget.a
    public final boolean q(y23 y23Var) {
        return y23Var instanceof xc1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.a
    public final void q0(k33 k33Var) {
        View viewB;
        super.q0(k33Var);
        this.E = false;
        int i = this.M;
        if (i == -1 || (viewB = B(i)) == null) {
            return;
        }
        viewB.sendAccessibilityEvent(67108864);
        this.M = -1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void r1(boolean z) {
        if (z) {
            ki4.t("GridLayoutManager does not support stack from end. Consider using reverse layout");
        } else {
            super.r1(false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01a9 A[EDGE_INSN: B:206:0x01a9->B:122:0x01a9 BREAK  A[LOOP:2: B:126:0x01b9->B:135:0x01e2, LOOP_LABEL: LOOP:2: B:126:0x01b9->B:135:0x01e2], EDGE_INSN: B:213:0x01a9->B:122:0x01a9 BREAK  A[LOOP:5: B:148:0x0221->B:159:0x0251, LOOP_LABEL: LOOP:5: B:148:0x0221->B:159:0x0251]] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x027e  */
    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean u0(int r12, android.os.Bundle r13) {
        /*
            Method dump skipped, instruction units count: 729
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GridLayoutManager.u0(int, android.os.Bundle):boolean");
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.a
    public final int v(k33 k33Var) {
        return T0(k33Var);
    }

    public final void v1(int i) {
        int i2;
        int[] iArr = this.G;
        int i3 = this.F;
        if (iArr == null || iArr.length != i3 + 1 || iArr[iArr.length - 1] != i) {
            iArr = new int[i3 + 1];
        }
        int i4 = 0;
        iArr[0] = 0;
        int i5 = i / i3;
        int i6 = i % i3;
        int i7 = 0;
        for (int i8 = 1; i8 <= i3; i8++) {
            i4 += i6;
            if (i4 <= 0 || i3 - i4 >= i6) {
                i2 = i5;
            } else {
                i2 = i5 + 1;
                i4 -= i3;
            }
            i7 += i2;
            iArr[i8] = i7;
        }
        this.G = iArr;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.a
    public final int w(k33 k33Var) {
        return U0(k33Var);
    }

    public final void w1() {
        View[] viewArr = this.H;
        if (viewArr == null || viewArr.length != this.F) {
            this.H = new View[this.F];
        }
    }

    public final int x1(int i) {
        int i2 = this.p;
        RecyclerView recyclerView = this.b;
        return i2 == 0 ? C1(i, recyclerView.c, recyclerView.i0) : D1(i, recyclerView.c, recyclerView.i0);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.a
    public final int y(k33 k33Var) {
        return T0(k33Var);
    }

    public final int y1(int i) {
        int i2 = this.p;
        RecyclerView recyclerView = this.b;
        return i2 == 1 ? C1(i, recyclerView.c, recyclerView.i0) : D1(i, recyclerView.c, recyclerView.i0);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.a
    public final int z(k33 k33Var) {
        return U0(k33Var);
    }

    public final HashSet z1(int i) {
        return A1(y1(i), i);
    }

    public GridLayoutManager() {
        super(true);
        this.E = false;
        this.F = -1;
        this.I = new SparseIntArray();
        this.J = new SparseIntArray();
        this.K = new xg0(20);
        this.L = new Rect();
        this.M = -1;
        this.N = -1;
        this.O = -1;
        G1(10);
    }
}
