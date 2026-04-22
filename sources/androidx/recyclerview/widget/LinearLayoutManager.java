package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import defpackage.f33;
import defpackage.j33;
import defpackage.k33;
import defpackage.p23;
import defpackage.p3;
import defpackage.pk4;
import defpackage.qg0;
import defpackage.uw1;
import defpackage.v3;
import defpackage.vw1;
import defpackage.ww1;
import defpackage.x23;
import defpackage.xw;
import defpackage.xw1;
import defpackage.y23;
import defpackage.y40;
import defpackage.yw1;
import defpackage.zu0;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class LinearLayoutManager extends a implements j33 {
    public final uw1 A;
    public final vw1 B;
    public final int C;
    public final int[] D;
    public int p;
    public ww1 q;
    public zu0 r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public final boolean w;
    public int x;
    public int y;
    public xw1 z;

    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        this.p = 1;
        this.t = false;
        this.u = false;
        this.v = false;
        this.w = true;
        this.x = -1;
        this.y = Integer.MIN_VALUE;
        this.z = null;
        this.A = new uw1();
        this.B = new vw1();
        this.C = 2;
        this.D = new int[2];
        x23 x23VarS = a.S(context, attributeSet, i, i2);
        q1(x23VarS.a);
        boolean z = x23VarS.c;
        m(null);
        if (z != this.t) {
            this.t = z;
            B0();
        }
        r1(x23VarS.d);
    }

    @Override // androidx.recyclerview.widget.a
    public final View B(int i) {
        int iG = G();
        if (iG == 0) {
            return null;
        }
        int iR = i - a.R(F(0));
        if (iR >= 0 && iR < iG) {
            View viewF = F(iR);
            if (a.R(viewF) == i) {
                return viewF;
            }
        }
        return super.B(i);
    }

    @Override // androidx.recyclerview.widget.a
    public y23 C() {
        return new y23(-2, -2);
    }

    @Override // androidx.recyclerview.widget.a
    public int C0(int i, f33 f33Var, k33 k33Var) {
        if (this.p == 1) {
            return 0;
        }
        return o1(i, f33Var, k33Var);
    }

    @Override // androidx.recyclerview.widget.a
    public final void D0(int i) {
        this.x = i;
        this.y = Integer.MIN_VALUE;
        xw1 xw1Var = this.z;
        if (xw1Var != null) {
            xw1Var.a = -1;
        }
        B0();
    }

    @Override // androidx.recyclerview.widget.a
    public int E0(int i, f33 f33Var, k33 k33Var) {
        if (this.p == 0) {
            return 0;
        }
        return o1(i, f33Var, k33Var);
    }

    @Override // androidx.recyclerview.widget.a
    public final boolean L0() {
        if (this.m != 1073741824 && this.l != 1073741824) {
            int iG = G();
            for (int i = 0; i < iG; i++) {
                ViewGroup.LayoutParams layoutParams = F(i).getLayoutParams();
                if (layoutParams.width < 0 && layoutParams.height < 0) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.a
    public final void N0(RecyclerView recyclerView, int i) {
        yw1 yw1Var = new yw1(recyclerView.getContext());
        yw1Var.a = i;
        O0(yw1Var);
    }

    @Override // androidx.recyclerview.widget.a
    public boolean P0() {
        return this.z == null && this.s == this.v;
    }

    public void Q0(k33 k33Var, int[] iArr) {
        int i;
        int iN = k33Var.a != -1 ? this.r.n() : 0;
        if (this.q.f == -1) {
            i = 0;
        } else {
            i = iN;
            iN = 0;
        }
        iArr[0] = iN;
        iArr[1] = i;
    }

    public void R0(k33 k33Var, ww1 ww1Var, y40 y40Var) {
        int i = ww1Var.d;
        if (i < 0 || i >= k33Var.b()) {
            return;
        }
        y40Var.a(i, Math.max(0, ww1Var.g));
    }

    public final int S0(k33 k33Var) {
        if (G() == 0) {
            return 0;
        }
        W0();
        zu0 zu0Var = this.r;
        boolean z = !this.w;
        return qg0.o(k33Var, zu0Var, Z0(z), Y0(z), this, this.w);
    }

    public final int T0(k33 k33Var) {
        if (G() == 0) {
            return 0;
        }
        W0();
        zu0 zu0Var = this.r;
        boolean z = !this.w;
        return qg0.p(k33Var, zu0Var, Z0(z), Y0(z), this, this.w, this.u);
    }

    public final int U0(k33 k33Var) {
        if (G() == 0) {
            return 0;
        }
        W0();
        zu0 zu0Var = this.r;
        boolean z = !this.w;
        return qg0.q(k33Var, zu0Var, Z0(z), Y0(z), this, this.w);
    }

    @Override // androidx.recyclerview.widget.a
    public final boolean V() {
        return true;
    }

    public final int V0(int i) {
        return i != 1 ? i != 2 ? i != 17 ? i != 33 ? i != 66 ? (i == 130 && this.p == 1) ? 1 : Integer.MIN_VALUE : this.p == 0 ? 1 : Integer.MIN_VALUE : this.p == 1 ? -1 : Integer.MIN_VALUE : this.p == 0 ? -1 : Integer.MIN_VALUE : (this.p != 1 && i1()) ? -1 : 1 : (this.p != 1 && i1()) ? 1 : -1;
    }

    @Override // androidx.recyclerview.widget.a
    public final boolean W() {
        return this.t;
    }

    public final void W0() {
        if (this.q == null) {
            ww1 ww1Var = new ww1();
            ww1Var.a = true;
            ww1Var.h = 0;
            ww1Var.i = 0;
            ww1Var.k = null;
            this.q = ww1Var;
        }
    }

    public final int X0(f33 f33Var, ww1 ww1Var, k33 k33Var, boolean z) {
        int i;
        int i2 = ww1Var.c;
        int i3 = ww1Var.g;
        if (i3 != Integer.MIN_VALUE) {
            if (i2 < 0) {
                ww1Var.g = i3 + i2;
            }
            l1(f33Var, ww1Var);
        }
        int i4 = ww1Var.c + ww1Var.h;
        while (true) {
            if ((!ww1Var.l && i4 <= 0) || (i = ww1Var.d) < 0 || i >= k33Var.b()) {
                break;
            }
            vw1 vw1Var = this.B;
            vw1Var.a = 0;
            vw1Var.b = false;
            vw1Var.c = false;
            vw1Var.d = false;
            j1(f33Var, k33Var, ww1Var, vw1Var);
            if (!vw1Var.b) {
                int i5 = ww1Var.b;
                int i6 = vw1Var.a;
                ww1Var.b = (ww1Var.f * i6) + i5;
                if (!vw1Var.c || ww1Var.k != null || !k33Var.g) {
                    ww1Var.c -= i6;
                    i4 -= i6;
                }
                int i7 = ww1Var.g;
                if (i7 != Integer.MIN_VALUE) {
                    int i8 = i7 + i6;
                    ww1Var.g = i8;
                    int i9 = ww1Var.c;
                    if (i9 < 0) {
                        ww1Var.g = i8 + i9;
                    }
                    l1(f33Var, ww1Var);
                }
                if (z && vw1Var.d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i2 - ww1Var.c;
    }

    public final View Y0(boolean z) {
        return this.u ? c1(0, G(), z) : c1(G() - 1, -1, z);
    }

    public final View Z0(boolean z) {
        return this.u ? c1(G() - 1, -1, z) : c1(0, G(), z);
    }

    @Override // defpackage.j33
    public final PointF a(int i) {
        if (G() == 0) {
            return null;
        }
        int i2 = (i < a.R(F(0))) != this.u ? -1 : 1;
        return this.p == 0 ? new PointF(i2, 0.0f) : new PointF(0.0f, i2);
    }

    public final int a1() {
        View viewC1 = c1(0, G(), false);
        if (viewC1 == null) {
            return -1;
        }
        return a.R(viewC1);
    }

    public final View b1(int i, int i2) {
        int i3;
        int i4;
        W0();
        if (i2 <= i && i2 >= i) {
            return F(i);
        }
        if (this.r.g(F(i)) < this.r.m()) {
            i3 = 16644;
            i4 = 16388;
        } else {
            i3 = 4161;
            i4 = 4097;
        }
        return this.p == 0 ? this.c.h(i, i2, i3, i4) : this.d.h(i, i2, i3, i4);
    }

    public final View c1(int i, int i2, boolean z) {
        W0();
        int i3 = z ? 24579 : 320;
        return this.p == 0 ? this.c.h(i, i2, i3, 320) : this.d.h(i, i2, i3, 320);
    }

    @Override // androidx.recyclerview.widget.a
    public final void d0(RecyclerView recyclerView) {
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.view.View d1(defpackage.f33 r17, defpackage.k33 r18, boolean r19, boolean r20) {
        /*
            r16 = this;
            r0 = r16
            r0.W0()
            int r1 = r0.G()
            r2 = 0
            r3 = 1
            if (r20 == 0) goto L15
            int r1 = r0.G()
            int r1 = r1 - r3
            r4 = -1
            r5 = r4
            goto L18
        L15:
            r4 = r1
            r1 = r2
            r5 = r3
        L18:
            int r6 = r18.b()
            zu0 r7 = r0.r
            int r7 = r7.m()
            zu0 r8 = r0.r
            int r8 = r8.i()
            r9 = 0
            r10 = r9
            r11 = r10
        L2b:
            if (r1 == r4) goto L7c
            android.view.View r12 = r0.F(r1)
            int r13 = androidx.recyclerview.widget.a.R(r12)
            zu0 r14 = r0.r
            int r14 = r14.g(r12)
            zu0 r15 = r0.r
            int r15 = r15.d(r12)
            if (r13 < 0) goto L7a
            if (r13 >= r6) goto L7a
            android.view.ViewGroup$LayoutParams r13 = r12.getLayoutParams()
            y23 r13 = (defpackage.y23) r13
            o33 r13 = r13.a
            boolean r13 = r13.j()
            if (r13 == 0) goto L57
            if (r11 != 0) goto L7a
            r11 = r12
            goto L7a
        L57:
            if (r15 > r7) goto L5d
            if (r14 >= r7) goto L5d
            r13 = r3
            goto L5e
        L5d:
            r13 = r2
        L5e:
            if (r14 < r8) goto L64
            if (r15 <= r8) goto L64
            r14 = r3
            goto L65
        L64:
            r14 = r2
        L65:
            if (r13 != 0) goto L6b
            if (r14 == 0) goto L6a
            goto L6b
        L6a:
            return r12
        L6b:
            if (r19 == 0) goto L73
            if (r14 == 0) goto L70
            goto L75
        L70:
            if (r9 != 0) goto L7a
            goto L79
        L73:
            if (r13 == 0) goto L77
        L75:
            r10 = r12
            goto L7a
        L77:
            if (r9 != 0) goto L7a
        L79:
            r9 = r12
        L7a:
            int r1 = r1 + r5
            goto L2b
        L7c:
            if (r9 == 0) goto L7f
            return r9
        L7f:
            if (r10 == 0) goto L82
            return r10
        L82:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.LinearLayoutManager.d1(f33, k33, boolean, boolean):android.view.View");
    }

    @Override // androidx.recyclerview.widget.a
    public View e0(View view, int i, f33 f33Var, k33 k33Var) {
        int iV0;
        n1();
        if (G() != 0 && (iV0 = V0(i)) != Integer.MIN_VALUE) {
            W0();
            s1(iV0, (int) (this.r.n() * 0.33333334f), false, k33Var);
            ww1 ww1Var = this.q;
            ww1Var.g = Integer.MIN_VALUE;
            ww1Var.a = false;
            X0(f33Var, ww1Var, k33Var, true);
            boolean z = this.u;
            View viewB1 = iV0 == -1 ? z ? b1(G() - 1, -1) : b1(0, G()) : z ? b1(0, G()) : b1(G() - 1, -1);
            View viewH1 = iV0 == -1 ? h1() : g1();
            if (!viewH1.hasFocusable()) {
                return viewB1;
            }
            if (viewB1 != null) {
                return viewH1;
            }
        }
        return null;
    }

    public final int e1(int i, f33 f33Var, k33 k33Var, boolean z) {
        int i2;
        int i3 = this.r.i() - i;
        if (i3 <= 0) {
            return 0;
        }
        int i4 = -o1(-i3, f33Var, k33Var);
        int i5 = i + i4;
        if (!z || (i2 = this.r.i() - i5) <= 0) {
            return i4;
        }
        this.r.r(i2);
        return i2 + i4;
    }

    @Override // androidx.recyclerview.widget.a
    public final void f0(AccessibilityEvent accessibilityEvent) {
        super.f0(accessibilityEvent);
        if (G() > 0) {
            accessibilityEvent.setFromIndex(a1());
            View viewC1 = c1(G() - 1, -1, false);
            accessibilityEvent.setToIndex(viewC1 != null ? a.R(viewC1) : -1);
        }
    }

    public final int f1(int i, f33 f33Var, k33 k33Var, boolean z) {
        int iM;
        int iM2 = i - this.r.m();
        if (iM2 <= 0) {
            return 0;
        }
        int i2 = -o1(iM2, f33Var, k33Var);
        int i3 = i + i2;
        if (!z || (iM = i3 - this.r.m()) <= 0) {
            return i2;
        }
        this.r.r(-iM);
        return i2 - iM;
    }

    @Override // androidx.recyclerview.widget.a
    public void g0(f33 f33Var, k33 k33Var, v3 v3Var) {
        super.g0(f33Var, k33Var, v3Var);
        p23 p23Var = this.b.m;
        if (p23Var == null || p23Var.a() <= 0) {
            return;
        }
        v3Var.b(p3.l);
    }

    public final View g1() {
        return F(this.u ? 0 : G() - 1);
    }

    public final View h1() {
        return F(this.u ? G() - 1 : 0);
    }

    public final boolean i1() {
        return this.b.getLayoutDirection() == 1;
    }

    public void j1(f33 f33Var, k33 k33Var, ww1 ww1Var, vw1 vw1Var) {
        int i;
        int iF;
        int i2;
        int iF2;
        View viewB = ww1Var.b(f33Var);
        if (viewB == null) {
            vw1Var.b = true;
            return;
        }
        y23 y23Var = (y23) viewB.getLayoutParams();
        List list = ww1Var.k;
        boolean z = this.u;
        int i3 = ww1Var.f;
        if (list == null) {
            if (z == (i3 == -1)) {
                l(viewB, -1, false);
            } else {
                l(viewB, 0, false);
            }
        } else {
            if (z == (i3 == -1)) {
                l(viewB, -1, true);
            } else {
                l(viewB, 0, true);
            }
        }
        y23 y23Var2 = (y23) viewB.getLayoutParams();
        Rect rectP = this.b.P(viewB);
        int i4 = rectP.left + rectP.right;
        int i5 = rectP.top + rectP.bottom;
        int iH = a.H(o(), this.n, this.l, getPaddingRight() + getPaddingLeft() + ((ViewGroup.MarginLayoutParams) y23Var2).leftMargin + ((ViewGroup.MarginLayoutParams) y23Var2).rightMargin + i4, ((ViewGroup.MarginLayoutParams) y23Var2).width);
        int iH2 = a.H(p(), this.o, this.m, getPaddingBottom() + getPaddingTop() + ((ViewGroup.MarginLayoutParams) y23Var2).topMargin + ((ViewGroup.MarginLayoutParams) y23Var2).bottomMargin + i5, ((ViewGroup.MarginLayoutParams) y23Var2).height);
        if (K0(viewB, iH, iH2, y23Var2)) {
            viewB.measure(iH, iH2);
        }
        vw1Var.a = this.r.e(viewB);
        if (this.p == 1) {
            if (i1()) {
                iF2 = this.n - getPaddingRight();
                iF = iF2 - this.r.f(viewB);
            } else {
                int paddingLeft = getPaddingLeft();
                iF2 = this.r.f(viewB) + paddingLeft;
                iF = paddingLeft;
            }
            int i6 = ww1Var.f;
            i2 = ww1Var.b;
            int i7 = vw1Var.a;
            if (i6 == -1) {
                int i8 = i2 - i7;
                i = i2;
                i2 = i8;
            } else {
                i = i7 + i2;
            }
        } else {
            int paddingTop = getPaddingTop();
            int iF3 = this.r.f(viewB) + paddingTop;
            int i9 = ww1Var.f;
            int i10 = ww1Var.b;
            int i11 = vw1Var.a;
            if (i9 == -1) {
                int i12 = i10 - i11;
                iF2 = i10;
                i2 = paddingTop;
                i = iF3;
                iF = i12;
            } else {
                int i13 = i10 + i11;
                i = iF3;
                iF = i10;
                i2 = paddingTop;
                iF2 = i13;
            }
        }
        a.Y(viewB, iF, i2, iF2, i);
        if (y23Var.a.j() || y23Var.a.m()) {
            vw1Var.c = true;
        }
        vw1Var.d = viewB.hasFocusable();
    }

    public void k1(f33 f33Var, k33 k33Var, uw1 uw1Var, int i) {
    }

    public final void l1(f33 f33Var, ww1 ww1Var) {
        if (!ww1Var.a || ww1Var.l) {
            return;
        }
        int i = ww1Var.g;
        int i2 = ww1Var.i;
        if (ww1Var.f == -1) {
            int iG = G();
            if (i < 0) {
                return;
            }
            int iH = (this.r.h() - i) + i2;
            if (this.u) {
                for (int i3 = 0; i3 < iG; i3++) {
                    View viewF = F(i3);
                    if (this.r.g(viewF) < iH || this.r.q(viewF) < iH) {
                        m1(f33Var, 0, i3);
                        return;
                    }
                }
                return;
            }
            int i4 = iG - 1;
            for (int i5 = i4; i5 >= 0; i5--) {
                View viewF2 = F(i5);
                if (this.r.g(viewF2) < iH || this.r.q(viewF2) < iH) {
                    m1(f33Var, i4, i5);
                    return;
                }
            }
            return;
        }
        if (i < 0) {
            return;
        }
        int i6 = i - i2;
        int iG2 = G();
        if (!this.u) {
            for (int i7 = 0; i7 < iG2; i7++) {
                View viewF3 = F(i7);
                if (this.r.d(viewF3) > i6 || this.r.p(viewF3) > i6) {
                    m1(f33Var, 0, i7);
                    return;
                }
            }
            return;
        }
        int i8 = iG2 - 1;
        for (int i9 = i8; i9 >= 0; i9--) {
            View viewF4 = F(i9);
            if (this.r.d(viewF4) > i6 || this.r.p(viewF4) > i6) {
                m1(f33Var, i8, i9);
                return;
            }
        }
    }

    @Override // androidx.recyclerview.widget.a
    public final void m(String str) {
        if (this.z == null) {
            super.m(str);
        }
    }

    public final void m1(f33 f33Var, int i, int i2) {
        if (i == i2) {
            return;
        }
        if (i2 <= i) {
            while (i > i2) {
                View viewF = F(i);
                if (F(i) != null) {
                    this.a.w(i);
                }
                f33Var.i(viewF);
                i--;
            }
            return;
        }
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            View viewF2 = F(i3);
            if (F(i3) != null) {
                this.a.w(i3);
            }
            f33Var.i(viewF2);
        }
    }

    public final void n1() {
        if (this.p == 1 || !i1()) {
            this.u = this.t;
        } else {
            this.u = !this.t;
        }
    }

    @Override // androidx.recyclerview.widget.a
    public final boolean o() {
        return this.p == 0;
    }

    public final int o1(int i, f33 f33Var, k33 k33Var) {
        if (G() != 0 && i != 0) {
            W0();
            this.q.a = true;
            int i2 = i > 0 ? 1 : -1;
            int iAbs = Math.abs(i);
            s1(i2, iAbs, true, k33Var);
            ww1 ww1Var = this.q;
            int iX0 = X0(f33Var, ww1Var, k33Var, false) + ww1Var.g;
            if (iX0 >= 0) {
                if (iAbs > iX0) {
                    i = i2 * iX0;
                }
                this.r.r(-i);
                this.q.j = i;
                return i;
            }
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.a
    public final boolean p() {
        return this.p == 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0183  */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v14 */
    @Override // androidx.recyclerview.widget.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void p0(defpackage.f33 r18, defpackage.k33 r19) {
        /*
            Method dump skipped, instruction units count: 1090
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.LinearLayoutManager.p0(f33, k33):void");
    }

    public final void p1(int i, int i2) {
        this.x = i;
        this.y = i2;
        xw1 xw1Var = this.z;
        if (xw1Var != null) {
            xw1Var.a = -1;
        }
        B0();
    }

    @Override // androidx.recyclerview.widget.a
    public void q0(k33 k33Var) {
        this.z = null;
        this.x = -1;
        this.y = Integer.MIN_VALUE;
        this.A.c();
    }

    public final void q1(int i) {
        if (i != 0 && i != 1) {
            xw.l(pk4.k(i, "invalid orientation:"));
            return;
        }
        m(null);
        if (i != this.p || this.r == null) {
            zu0 zu0VarB = zu0.b(this, i);
            this.r = zu0VarB;
            this.A.a = zu0VarB;
            this.p = i;
            B0();
        }
    }

    @Override // androidx.recyclerview.widget.a
    public final void r0(Parcelable parcelable) {
        if (parcelable instanceof xw1) {
            xw1 xw1Var = (xw1) parcelable;
            this.z = xw1Var;
            if (this.x != -1) {
                xw1Var.a = -1;
            }
            B0();
        }
    }

    public void r1(boolean z) {
        m(null);
        if (this.v == z) {
            return;
        }
        this.v = z;
        B0();
    }

    @Override // androidx.recyclerview.widget.a
    public final void s(int i, int i2, k33 k33Var, y40 y40Var) {
        if (this.p != 0) {
            i = i2;
        }
        if (G() == 0 || i == 0) {
            return;
        }
        W0();
        s1(i > 0 ? 1 : -1, Math.abs(i), true, k33Var);
        R0(k33Var, this.q, y40Var);
    }

    @Override // androidx.recyclerview.widget.a
    public final Parcelable s0() {
        xw1 xw1Var = this.z;
        if (xw1Var != null) {
            xw1 xw1Var2 = new xw1();
            xw1Var2.a = xw1Var.a;
            xw1Var2.b = xw1Var.b;
            xw1Var2.c = xw1Var.c;
            return xw1Var2;
        }
        xw1 xw1Var3 = new xw1();
        if (G() <= 0) {
            xw1Var3.a = -1;
            return xw1Var3;
        }
        W0();
        boolean z = this.s ^ this.u;
        xw1Var3.c = z;
        if (z) {
            View viewG1 = g1();
            xw1Var3.b = this.r.i() - this.r.d(viewG1);
            xw1Var3.a = a.R(viewG1);
            return xw1Var3;
        }
        View viewH1 = h1();
        xw1Var3.a = a.R(viewH1);
        xw1Var3.b = this.r.g(viewH1) - this.r.m();
        return xw1Var3;
    }

    public final void s1(int i, int i2, boolean z, k33 k33Var) {
        int iM;
        this.q.l = this.r.k() == 0 && this.r.h() == 0;
        this.q.f = i;
        int[] iArr = this.D;
        iArr[0] = 0;
        iArr[1] = 0;
        Q0(k33Var, iArr);
        int iMax = Math.max(0, iArr[0]);
        int iMax2 = Math.max(0, iArr[1]);
        boolean z2 = i == 1;
        ww1 ww1Var = this.q;
        int i3 = z2 ? iMax2 : iMax;
        ww1Var.h = i3;
        if (!z2) {
            iMax = iMax2;
        }
        ww1Var.i = iMax;
        if (z2) {
            ww1Var.h = this.r.j() + i3;
            View viewG1 = g1();
            ww1 ww1Var2 = this.q;
            ww1Var2.e = this.u ? -1 : 1;
            int iR = a.R(viewG1);
            ww1 ww1Var3 = this.q;
            ww1Var2.d = iR + ww1Var3.e;
            ww1Var3.b = this.r.d(viewG1);
            iM = this.r.d(viewG1) - this.r.i();
        } else {
            View viewH1 = h1();
            ww1 ww1Var4 = this.q;
            ww1Var4.h = this.r.m() + ww1Var4.h;
            ww1 ww1Var5 = this.q;
            ww1Var5.e = this.u ? 1 : -1;
            int iR2 = a.R(viewH1);
            ww1 ww1Var6 = this.q;
            ww1Var5.d = iR2 + ww1Var6.e;
            ww1Var6.b = this.r.g(viewH1);
            iM = (-this.r.g(viewH1)) + this.r.m();
        }
        ww1 ww1Var7 = this.q;
        ww1Var7.c = i2;
        if (z) {
            ww1Var7.c = i2 - iM;
        }
        ww1Var7.g = iM;
    }

    @Override // androidx.recyclerview.widget.a
    public final void t(int i, y40 y40Var) {
        boolean z;
        int i2;
        xw1 xw1Var = this.z;
        if (xw1Var == null || (i2 = xw1Var.a) < 0) {
            n1();
            z = this.u;
            i2 = this.x;
            if (i2 == -1) {
                i2 = z ? i - 1 : 0;
            }
        } else {
            z = xw1Var.c;
        }
        int i3 = z ? -1 : 1;
        for (int i4 = 0; i4 < this.C && i2 >= 0 && i2 < i; i4++) {
            y40Var.a(i2, 0);
            i2 += i3;
        }
    }

    public final void t1(int i, int i2) {
        this.q.c = this.r.i() - i2;
        ww1 ww1Var = this.q;
        ww1Var.e = this.u ? -1 : 1;
        ww1Var.d = i;
        ww1Var.f = 1;
        ww1Var.b = i2;
        ww1Var.g = Integer.MIN_VALUE;
    }

    @Override // androidx.recyclerview.widget.a
    public final int u(k33 k33Var) {
        return S0(k33Var);
    }

    @Override // androidx.recyclerview.widget.a
    public boolean u0(int i, Bundle bundle) {
        int iMin;
        if (super.u0(i, bundle)) {
            return true;
        }
        if (i == 16908343 && bundle != null) {
            if (this.p == 1) {
                int i2 = bundle.getInt("android.view.accessibility.action.ARGUMENT_ROW_INT", -1);
                if (i2 < 0) {
                    return false;
                }
                RecyclerView recyclerView = this.b;
                iMin = Math.min(i2, T(recyclerView.c, recyclerView.i0) - 1);
            } else {
                int i3 = bundle.getInt("android.view.accessibility.action.ARGUMENT_COLUMN_INT", -1);
                if (i3 < 0) {
                    return false;
                }
                RecyclerView recyclerView2 = this.b;
                iMin = Math.min(i3, I(recyclerView2.c, recyclerView2.i0) - 1);
            }
            if (iMin >= 0) {
                p1(iMin, 0);
                return true;
            }
        }
        return false;
    }

    public final void u1(int i, int i2) {
        this.q.c = i2 - this.r.m();
        ww1 ww1Var = this.q;
        ww1Var.d = i;
        ww1Var.e = this.u ? 1 : -1;
        ww1Var.f = -1;
        ww1Var.b = i2;
        ww1Var.g = Integer.MIN_VALUE;
    }

    @Override // androidx.recyclerview.widget.a
    public int v(k33 k33Var) {
        return T0(k33Var);
    }

    @Override // androidx.recyclerview.widget.a
    public int w(k33 k33Var) {
        return U0(k33Var);
    }

    @Override // androidx.recyclerview.widget.a
    public final int x(k33 k33Var) {
        return S0(k33Var);
    }

    @Override // androidx.recyclerview.widget.a
    public int y(k33 k33Var) {
        return T0(k33Var);
    }

    @Override // androidx.recyclerview.widget.a
    public int z(k33 k33Var) {
        return U0(k33Var);
    }

    public LinearLayoutManager(boolean z) {
        this.p = 1;
        this.t = false;
        this.u = false;
        this.v = false;
        this.w = true;
        this.x = -1;
        this.y = Integer.MIN_VALUE;
        this.z = null;
        this.A = new uw1();
        this.B = new vw1();
        this.C = 2;
        this.D = new int[2];
        q1(1);
        m(null);
        if (z == this.t) {
            return;
        }
        this.t = z;
        B0();
    }
}
