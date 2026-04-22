package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import defpackage.cd;
import defpackage.f33;
import defpackage.h22;
import defpackage.iq3;
import defpackage.iu1;
import defpackage.j33;
import defpackage.jq3;
import defpackage.k33;
import defpackage.l92;
import defpackage.lq3;
import defpackage.qg0;
import defpackage.s94;
import defpackage.u3;
import defpackage.v3;
import defpackage.x23;
import defpackage.xw;
import defpackage.y23;
import defpackage.y40;
import defpackage.yw1;
import defpackage.zu0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class StaggeredGridLayoutManager extends a implements j33 {
    public final l92 B;
    public final int C;
    public boolean D;
    public boolean E;
    public lq3 F;
    public final Rect G;
    public final iq3 H;
    public final boolean I;
    public int[] J;
    public final cd K;
    public final int p;
    public final h22[] q;
    public final zu0 r;
    public final zu0 s;
    public final int t;
    public int u;
    public final iu1 v;
    public boolean w;
    public final BitSet y;
    public boolean x = false;
    public int z = -1;
    public int A = Integer.MIN_VALUE;

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        this.p = -1;
        this.w = false;
        l92 l92Var = new l92(28, false);
        this.B = l92Var;
        this.C = 2;
        this.G = new Rect();
        this.H = new iq3(this);
        this.I = true;
        this.K = new cd(23, this);
        x23 x23VarS = a.S(context, attributeSet, i, i2);
        int i3 = x23VarS.a;
        if (i3 != 0 && i3 != 1) {
            xw.l("invalid orientation.");
            throw null;
        }
        m(null);
        if (i3 != this.t) {
            this.t = i3;
            zu0 zu0Var = this.r;
            this.r = this.s;
            this.s = zu0Var;
            B0();
        }
        int i4 = x23VarS.b;
        m(null);
        if (i4 != this.p) {
            l92Var.i();
            B0();
            this.p = i4;
            this.y = new BitSet(this.p);
            this.q = new h22[this.p];
            for (int i5 = 0; i5 < this.p; i5++) {
                this.q[i5] = new h22(this, i5);
            }
            B0();
        }
        boolean z = x23VarS.c;
        m(null);
        lq3 lq3Var = this.F;
        if (lq3Var != null && lq3Var.h != z) {
            lq3Var.h = z;
        }
        this.w = z;
        B0();
        iu1 iu1Var = new iu1();
        iu1Var.a = true;
        iu1Var.f = 0;
        iu1Var.g = 0;
        this.v = iu1Var;
        this.r = zu0.b(this, this.t);
        this.s = zu0.b(this, 1 - this.t);
    }

    public static int q1(int i, int i2, int i3) {
        int mode;
        return (!(i2 == 0 && i3 == 0) && ((mode = View.MeasureSpec.getMode(i)) == Integer.MIN_VALUE || mode == 1073741824)) ? View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i) - i2) - i3), mode) : i;
    }

    @Override // androidx.recyclerview.widget.a
    public final y23 C() {
        return this.t == 0 ? new jq3(-2, -1) : new jq3(-1, -2);
    }

    @Override // androidx.recyclerview.widget.a
    public final int C0(int i, f33 f33Var, k33 k33Var) {
        return m1(i, f33Var, k33Var);
    }

    @Override // androidx.recyclerview.widget.a
    public final y23 D(Context context, AttributeSet attributeSet) {
        return new jq3(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.a
    public final void D0(int i) {
        lq3 lq3Var = this.F;
        if (lq3Var != null && lq3Var.a != i) {
            lq3Var.d = null;
            lq3Var.c = 0;
            lq3Var.a = -1;
            lq3Var.b = -1;
        }
        this.z = i;
        this.A = Integer.MIN_VALUE;
        B0();
    }

    @Override // androidx.recyclerview.widget.a
    public final y23 E(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new jq3((ViewGroup.MarginLayoutParams) layoutParams) : new jq3(layoutParams);
    }

    @Override // androidx.recyclerview.widget.a
    public final int E0(int i, f33 f33Var, k33 k33Var) {
        return m1(i, f33Var, k33Var);
    }

    @Override // androidx.recyclerview.widget.a
    public final void H0(Rect rect, int i, int i2) {
        int iR;
        int iR2;
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int i3 = this.t;
        int i4 = this.p;
        if (i3 == 1) {
            int iHeight = rect.height() + paddingBottom;
            RecyclerView recyclerView = this.b;
            WeakHashMap weakHashMap = s94.a;
            iR2 = a.r(i2, iHeight, recyclerView.getMinimumHeight());
            iR = a.r(i, (this.u * i4) + paddingRight, this.b.getMinimumWidth());
        } else {
            int iWidth = rect.width() + paddingRight;
            RecyclerView recyclerView2 = this.b;
            WeakHashMap weakHashMap2 = s94.a;
            iR = a.r(i, iWidth, recyclerView2.getMinimumWidth());
            iR2 = a.r(i2, (this.u * i4) + paddingBottom, this.b.getMinimumHeight());
        }
        this.b.setMeasuredDimension(iR, iR2);
    }

    @Override // androidx.recyclerview.widget.a
    public final int I(f33 f33Var, k33 k33Var) {
        if (this.t == 1) {
            return Math.min(this.p, k33Var.b());
        }
        return -1;
    }

    @Override // androidx.recyclerview.widget.a
    public final void N0(RecyclerView recyclerView, int i) {
        yw1 yw1Var = new yw1(recyclerView.getContext());
        yw1Var.a = i;
        O0(yw1Var);
    }

    @Override // androidx.recyclerview.widget.a
    public final boolean P0() {
        return this.F == null;
    }

    public final boolean Q0() {
        int iX0;
        if (G() != 0 && this.C != 0 && this.g) {
            if (this.x) {
                iX0 = Y0();
                X0();
            } else {
                iX0 = X0();
                Y0();
            }
            if (iX0 == 0 && c1() != null) {
                this.B.i();
                this.f = true;
                B0();
                return true;
            }
        }
        return false;
    }

    public final int R0(k33 k33Var) {
        if (G() == 0) {
            return 0;
        }
        boolean z = !this.I;
        return qg0.p(k33Var, this.r, U0(z), T0(z), this, this.I, this.x);
    }

    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [boolean, int] */
    public final int S0(f33 f33Var, iu1 iu1Var, k33 k33Var) {
        h22[] h22VarArr;
        BitSet bitSet;
        int i;
        h22[] h22VarArr2;
        h22 h22Var;
        ?? r5;
        int iK;
        int iE;
        int iE2;
        int i2;
        BitSet bitSet2;
        int i3;
        int i4;
        f33 f33Var2 = f33Var;
        BitSet bitSet3 = this.y;
        int i5 = this.p;
        bitSet3.set(0, i5, true);
        iu1 iu1Var2 = this.v;
        int i6 = iu1Var2.i ? iu1Var.e == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE : iu1Var.e == 1 ? iu1Var.g + iu1Var.b : iu1Var.f - iu1Var.b;
        int i7 = iu1Var.e;
        int i8 = 0;
        while (true) {
            h22VarArr = this.q;
            if (i8 >= i5) {
                break;
            }
            if (!((ArrayList) h22VarArr[i8].f).isEmpty()) {
                p1(h22VarArr[i8], i7, i6);
            }
            i8++;
        }
        boolean z = this.x;
        zu0 zu0Var = this.r;
        int i9 = z ? zu0Var.i() : zu0Var.m();
        boolean z2 = false;
        while (true) {
            int i10 = iu1Var.c;
            if (i10 < 0 || i10 >= k33Var.b() || (!iu1Var2.i && bitSet3.isEmpty())) {
                break;
            }
            View viewD = f33Var2.d(iu1Var.c);
            iu1Var.c += iu1Var.d;
            jq3 jq3Var = (jq3) viewD.getLayoutParams();
            int iD = jq3Var.a.d();
            l92 l92Var = this.B;
            int[] iArr = (int[]) l92Var.b;
            int i11 = (iArr == null || iD >= iArr.length) ? -1 : iArr[iD];
            if (i11 == -1) {
                if (g1(iu1Var.e)) {
                    i = i5;
                    i4 = i5 - 1;
                    i5 = -1;
                    i3 = -1;
                } else {
                    i = i5;
                    i3 = 1;
                    i4 = 0;
                }
                h22 h22Var2 = null;
                int i12 = i3;
                if (iu1Var.e == 1) {
                    int iM = zu0Var.m();
                    h22VarArr2 = h22VarArr;
                    int i13 = i4;
                    int i14 = Integer.MAX_VALUE;
                    while (i13 != i5) {
                        int i15 = i13;
                        h22 h22Var3 = h22VarArr2[i15];
                        BitSet bitSet4 = bitSet3;
                        int i16 = h22Var3.i(iM);
                        if (i16 < i14) {
                            i14 = i16;
                            h22Var2 = h22Var3;
                        }
                        i13 = i15 + i12;
                        bitSet3 = bitSet4;
                    }
                    bitSet = bitSet3;
                } else {
                    bitSet = bitSet3;
                    h22VarArr2 = h22VarArr;
                    int i17 = zu0Var.i();
                    int i18 = i4;
                    int i19 = Integer.MIN_VALUE;
                    while (i18 != i5) {
                        h22 h22Var4 = h22VarArr2[i18];
                        int i20 = i5;
                        int iK2 = h22Var4.k(i17);
                        if (iK2 > i19) {
                            i19 = iK2;
                            h22Var2 = h22Var4;
                        }
                        i18 += i12;
                        i5 = i20;
                    }
                }
                h22Var = h22Var2;
                l92Var.k(iD);
                ((int[]) l92Var.b)[iD] = h22Var.e;
            } else {
                bitSet = bitSet3;
                i = i5;
                h22VarArr2 = h22VarArr;
                h22Var = h22VarArr2[i11];
            }
            jq3Var.e = h22Var;
            if (iu1Var.e == 1) {
                r5 = 0;
                l(viewD, -1, false);
            } else {
                r5 = 0;
                l(viewD, 0, false);
            }
            int i21 = this.t;
            if (i21 == 1) {
                e1(viewD, a.H(r5, this.u, this.l, r5, ((ViewGroup.MarginLayoutParams) jq3Var).width), a.H(true, this.o, this.m, getPaddingBottom() + getPaddingTop(), ((ViewGroup.MarginLayoutParams) jq3Var).height));
            } else {
                e1(viewD, a.H(true, this.n, this.l, getPaddingRight() + getPaddingLeft(), ((ViewGroup.MarginLayoutParams) jq3Var).width), a.H(false, this.u, this.m, 0, ((ViewGroup.MarginLayoutParams) jq3Var).height));
            }
            if (iu1Var.e == 1) {
                iE = h22Var.i(i9);
                iK = zu0Var.e(viewD) + iE;
            } else {
                iK = h22Var.k(i9);
                iE = iK - zu0Var.e(viewD);
            }
            int i22 = iu1Var.e;
            h22 h22Var5 = jq3Var.e;
            if (i22 == 1) {
                h22Var5.getClass();
                jq3 jq3Var2 = (jq3) viewD.getLayoutParams();
                jq3Var2.e = h22Var5;
                ArrayList arrayList = (ArrayList) h22Var5.f;
                arrayList.add(viewD);
                h22Var5.c = Integer.MIN_VALUE;
                if (arrayList.size() == 1) {
                    h22Var5.b = Integer.MIN_VALUE;
                }
                if (jq3Var2.a.j() || jq3Var2.a.m()) {
                    h22Var5.d = ((StaggeredGridLayoutManager) h22Var5.g).r.e(viewD) + h22Var5.d;
                }
            } else {
                h22Var5.getClass();
                jq3 jq3Var3 = (jq3) viewD.getLayoutParams();
                jq3Var3.e = h22Var5;
                ArrayList arrayList2 = (ArrayList) h22Var5.f;
                arrayList2.add(0, viewD);
                h22Var5.b = Integer.MIN_VALUE;
                if (arrayList2.size() == 1) {
                    h22Var5.c = Integer.MIN_VALUE;
                }
                if (jq3Var3.a.j() || jq3Var3.a.m()) {
                    h22Var5.d = ((StaggeredGridLayoutManager) h22Var5.g).r.e(viewD) + h22Var5.d;
                }
            }
            boolean zD1 = d1();
            zu0 zu0Var2 = this.s;
            if (zD1 && i21 == 1) {
                i2 = zu0Var2.i() - (((i - 1) - h22Var.e) * this.u);
                iE2 = i2 - zu0Var2.e(viewD);
            } else {
                int iM2 = (h22Var.e * this.u) + zu0Var2.m();
                int iE3 = zu0Var2.e(viewD) + iM2;
                iE2 = iM2;
                i2 = iE3;
            }
            z2 = true;
            if (i21 == 1) {
                a.Y(viewD, iE2, iE, i2, iK);
            } else {
                a.Y(viewD, iE, iE2, iK, i2);
            }
            p1(h22Var, iu1Var2.e, i6);
            f33Var2 = f33Var;
            i1(f33Var2, iu1Var2);
            if (iu1Var2.h && viewD.hasFocusable()) {
                bitSet2 = bitSet;
                bitSet2.set(h22Var.e, false);
            } else {
                bitSet2 = bitSet;
            }
            bitSet3 = bitSet2;
            i5 = i;
            h22VarArr = h22VarArr2;
        }
        if (!z2) {
            i1(f33Var2, iu1Var2);
        }
        int iM3 = iu1Var2.e == -1 ? zu0Var.m() - a1(zu0Var.m()) : Z0(zu0Var.i()) - zu0Var.i();
        if (iM3 > 0) {
            return Math.min(iu1Var.b, iM3);
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.a
    public final int T(f33 f33Var, k33 k33Var) {
        if (this.t == 0) {
            return Math.min(this.p, k33Var.b());
        }
        return -1;
    }

    public final View T0(boolean z) {
        zu0 zu0Var = this.r;
        int iM = zu0Var.m();
        int i = zu0Var.i();
        View view = null;
        for (int iG = G() - 1; iG >= 0; iG--) {
            View viewF = F(iG);
            int iG2 = zu0Var.g(viewF);
            int iD = zu0Var.d(viewF);
            if (iD > iM && iG2 < i) {
                if (iD <= i || !z) {
                    return viewF;
                }
                if (view == null) {
                    view = viewF;
                }
            }
        }
        return view;
    }

    public final View U0(boolean z) {
        zu0 zu0Var = this.r;
        int iM = zu0Var.m();
        int i = zu0Var.i();
        int iG = G();
        View view = null;
        for (int i2 = 0; i2 < iG; i2++) {
            View viewF = F(i2);
            int iG2 = zu0Var.g(viewF);
            if (zu0Var.d(viewF) > iM && iG2 < i) {
                if (iG2 >= iM || !z) {
                    return viewF;
                }
                if (view == null) {
                    view = viewF;
                }
            }
        }
        return view;
    }

    @Override // androidx.recyclerview.widget.a
    public final boolean V() {
        return this.C != 0;
    }

    public final void V0(f33 f33Var, k33 k33Var, boolean z) {
        int i;
        int iZ0 = Z0(Integer.MIN_VALUE);
        if (iZ0 != Integer.MIN_VALUE && (i = this.r.i() - iZ0) > 0) {
            int i2 = i - (-m1(-i, f33Var, k33Var));
            if (!z || i2 <= 0) {
                return;
            }
            this.r.r(i2);
        }
    }

    @Override // androidx.recyclerview.widget.a
    public final boolean W() {
        return this.w;
    }

    public final void W0(f33 f33Var, k33 k33Var, boolean z) {
        int iM;
        int iA1 = a1(Integer.MAX_VALUE);
        if (iA1 != Integer.MAX_VALUE && (iM = iA1 - this.r.m()) > 0) {
            int iM1 = iM - m1(iM, f33Var, k33Var);
            if (!z || iM1 <= 0) {
                return;
            }
            this.r.r(-iM1);
        }
    }

    public final int X0() {
        if (G() == 0) {
            return 0;
        }
        return a.R(F(0));
    }

    public final int Y0() {
        int iG = G();
        if (iG == 0) {
            return 0;
        }
        return a.R(F(iG - 1));
    }

    @Override // androidx.recyclerview.widget.a
    public final void Z(int i) {
        super.Z(i);
        for (int i2 = 0; i2 < this.p; i2++) {
            h22 h22Var = this.q[i2];
            int i3 = h22Var.b;
            if (i3 != Integer.MIN_VALUE) {
                h22Var.b = i3 + i;
            }
            int i4 = h22Var.c;
            if (i4 != Integer.MIN_VALUE) {
                h22Var.c = i4 + i;
            }
        }
    }

    public final int Z0(int i) {
        int i2 = this.q[0].i(i);
        for (int i3 = 1; i3 < this.p; i3++) {
            int i4 = this.q[i3].i(i);
            if (i4 > i2) {
                i2 = i4;
            }
        }
        return i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x000c  */
    @Override // defpackage.j33
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.graphics.PointF a(int r4) {
        /*
            r3 = this;
            int r0 = r3.G()
            r1 = -1
            r2 = 1
            if (r0 != 0) goto Le
            boolean r4 = r3.x
            if (r4 == 0) goto L1b
        Lc:
            r1 = r2
            goto L1b
        Le:
            int r0 = r3.X0()
            if (r4 >= r0) goto L16
            r4 = r2
            goto L17
        L16:
            r4 = 0
        L17:
            boolean r0 = r3.x
            if (r4 == r0) goto Lc
        L1b:
            android.graphics.PointF r4 = new android.graphics.PointF
            r4.<init>()
            if (r1 != 0) goto L24
            r3 = 0
            return r3
        L24:
            int r3 = r3.t
            r0 = 0
            if (r3 != 0) goto L2f
            float r3 = (float) r1
            r4.x = r3
            r4.y = r0
            return r4
        L2f:
            r4.x = r0
            float r3 = (float) r1
            r4.y = r3
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.a(int):android.graphics.PointF");
    }

    @Override // androidx.recyclerview.widget.a
    public final void a0(int i) {
        super.a0(i);
        for (int i2 = 0; i2 < this.p; i2++) {
            h22 h22Var = this.q[i2];
            int i3 = h22Var.b;
            if (i3 != Integer.MIN_VALUE) {
                h22Var.b = i3 + i;
            }
            int i4 = h22Var.c;
            if (i4 != Integer.MIN_VALUE) {
                h22Var.c = i4 + i;
            }
        }
    }

    public final int a1(int i) {
        int iK = this.q[0].k(i);
        for (int i2 = 1; i2 < this.p; i2++) {
            int iK2 = this.q[i2].k(i);
            if (iK2 < iK) {
                iK = iK2;
            }
        }
        return iK;
    }

    @Override // androidx.recyclerview.widget.a
    public final void b0() {
        this.B.i();
        for (int i = 0; i < this.p; i++) {
            this.q[i].b();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:66:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b1(int r11, int r12, int r13) {
        /*
            Method dump skipped, instruction units count: 214
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.b1(int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00f7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x002a A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View c1() {
        /*
            Method dump skipped, instruction units count: 250
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.c1():android.view.View");
    }

    @Override // androidx.recyclerview.widget.a
    public final void d0(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.b;
        if (recyclerView2 != null) {
            recyclerView2.removeCallbacks(this.K);
        }
        for (int i = 0; i < this.p; i++) {
            this.q[i].b();
        }
        recyclerView.requestLayout();
    }

    public final boolean d1() {
        return this.b.getLayoutDirection() == 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x004f  */
    @Override // androidx.recyclerview.widget.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View e0(android.view.View r9, int r10, defpackage.f33 r11, defpackage.k33 r12) {
        /*
            Method dump skipped, instruction units count: 327
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.e0(android.view.View, int, f33, k33):android.view.View");
    }

    public final void e1(View view, int i, int i2) {
        Rect rect = this.G;
        n(view, rect);
        jq3 jq3Var = (jq3) view.getLayoutParams();
        int iQ1 = q1(i, ((ViewGroup.MarginLayoutParams) jq3Var).leftMargin + rect.left, ((ViewGroup.MarginLayoutParams) jq3Var).rightMargin + rect.right);
        int iQ12 = q1(i2, ((ViewGroup.MarginLayoutParams) jq3Var).topMargin + rect.top, ((ViewGroup.MarginLayoutParams) jq3Var).bottomMargin + rect.bottom);
        if (K0(view, iQ1, iQ12, jq3Var)) {
            view.measure(iQ1, iQ12);
        }
    }

    @Override // androidx.recyclerview.widget.a
    public final void f0(AccessibilityEvent accessibilityEvent) {
        super.f0(accessibilityEvent);
        if (G() > 0) {
            View viewU0 = U0(false);
            View viewT0 = T0(false);
            if (viewU0 == null || viewT0 == null) {
                return;
            }
            int iR = a.R(viewU0);
            int iR2 = a.R(viewT0);
            if (iR < iR2) {
                accessibilityEvent.setFromIndex(iR);
                accessibilityEvent.setToIndex(iR2);
            } else {
                accessibilityEvent.setFromIndex(iR2);
                accessibilityEvent.setToIndex(iR);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x03e8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void f1(defpackage.f33 r18, defpackage.k33 r19, boolean r20) {
        /*
            Method dump skipped, instruction units count: 1027
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.f1(f33, k33, boolean):void");
    }

    @Override // androidx.recyclerview.widget.a
    public final void g0(f33 f33Var, k33 k33Var, v3 v3Var) {
        super.g0(f33Var, k33Var, v3Var);
        v3Var.j("androidx.recyclerview.widget.StaggeredGridLayoutManager");
    }

    public final boolean g1(int i) {
        if (this.t == 0) {
            return (i == -1) != this.x;
        }
        return ((i == -1) == this.x) == d1();
    }

    @Override // androidx.recyclerview.widget.a
    public final void h0(f33 f33Var, k33 k33Var, View view, v3 v3Var) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof jq3)) {
            i0(view, v3Var);
            return;
        }
        h22 h22Var = ((jq3) layoutParams).e;
        if (this.t == 0) {
            v3Var.k(u3.b(false, h22Var == null ? -1 : h22Var.e, 1, -1, -1));
        } else {
            v3Var.k(u3.b(false, -1, -1, h22Var == null ? -1 : h22Var.e, 1));
        }
    }

    public final void h1(int i, k33 k33Var) {
        int iX0;
        int i2;
        if (i > 0) {
            iX0 = Y0();
            i2 = 1;
        } else {
            iX0 = X0();
            i2 = -1;
        }
        iu1 iu1Var = this.v;
        iu1Var.a = true;
        o1(iX0, k33Var);
        n1(i2);
        iu1Var.c = iX0 + iu1Var.d;
        iu1Var.b = Math.abs(i);
    }

    public final void i1(f33 f33Var, iu1 iu1Var) {
        if (!iu1Var.a || iu1Var.i) {
            return;
        }
        int i = iu1Var.b;
        int i2 = iu1Var.e;
        if (i == 0) {
            if (i2 == -1) {
                j1(f33Var, iu1Var.g);
                return;
            } else {
                k1(f33Var, iu1Var.f);
                return;
            }
        }
        int i3 = this.p;
        h22[] h22VarArr = this.q;
        int i4 = 1;
        if (i2 == -1) {
            int i5 = iu1Var.f;
            int iK = h22VarArr[0].k(i5);
            while (i4 < i3) {
                int iK2 = h22VarArr[i4].k(i5);
                if (iK2 > iK) {
                    iK = iK2;
                }
                i4++;
            }
            int i6 = i5 - iK;
            int iMin = iu1Var.g;
            if (i6 >= 0) {
                iMin -= Math.min(i6, iu1Var.b);
            }
            j1(f33Var, iMin);
            return;
        }
        int i7 = iu1Var.g;
        int i8 = h22VarArr[0].i(i7);
        while (i4 < i3) {
            int i9 = h22VarArr[i4].i(i7);
            if (i9 < i8) {
                i8 = i9;
            }
            i4++;
        }
        int i10 = i8 - iu1Var.g;
        int iMin2 = iu1Var.f;
        if (i10 >= 0) {
            iMin2 += Math.min(i10, iu1Var.b);
        }
        k1(f33Var, iMin2);
    }

    @Override // androidx.recyclerview.widget.a
    public final void j0(int i, int i2) {
        b1(i, i2, 1);
    }

    public final void j1(f33 f33Var, int i) {
        for (int iG = G() - 1; iG >= 0; iG--) {
            View viewF = F(iG);
            zu0 zu0Var = this.r;
            if (zu0Var.g(viewF) < i || zu0Var.q(viewF) < i) {
                return;
            }
            jq3 jq3Var = (jq3) viewF.getLayoutParams();
            jq3Var.getClass();
            if (((ArrayList) jq3Var.e.f).size() == 1) {
                return;
            }
            h22 h22Var = jq3Var.e;
            ArrayList arrayList = (ArrayList) h22Var.f;
            int size = arrayList.size();
            View view = (View) arrayList.remove(size - 1);
            jq3 jq3Var2 = (jq3) view.getLayoutParams();
            jq3Var2.e = null;
            if (jq3Var2.a.j() || jq3Var2.a.m()) {
                h22Var.d -= ((StaggeredGridLayoutManager) h22Var.g).r.e(view);
            }
            if (size == 1) {
                h22Var.b = Integer.MIN_VALUE;
            }
            h22Var.c = Integer.MIN_VALUE;
            z0(viewF, f33Var);
        }
    }

    @Override // androidx.recyclerview.widget.a
    public final void k0() {
        this.B.i();
        B0();
    }

    public final void k1(f33 f33Var, int i) {
        while (G() > 0) {
            View viewF = F(0);
            zu0 zu0Var = this.r;
            if (zu0Var.d(viewF) > i || zu0Var.p(viewF) > i) {
                return;
            }
            jq3 jq3Var = (jq3) viewF.getLayoutParams();
            jq3Var.getClass();
            if (((ArrayList) jq3Var.e.f).size() == 1) {
                return;
            }
            h22 h22Var = jq3Var.e;
            ArrayList arrayList = (ArrayList) h22Var.f;
            View view = (View) arrayList.remove(0);
            jq3 jq3Var2 = (jq3) view.getLayoutParams();
            jq3Var2.e = null;
            if (arrayList.size() == 0) {
                h22Var.c = Integer.MIN_VALUE;
            }
            if (jq3Var2.a.j() || jq3Var2.a.m()) {
                h22Var.d -= ((StaggeredGridLayoutManager) h22Var.g).r.e(view);
            }
            h22Var.b = Integer.MIN_VALUE;
            z0(viewF, f33Var);
        }
    }

    @Override // androidx.recyclerview.widget.a
    public final void l0(int i, int i2) {
        b1(i, i2, 8);
    }

    public final void l1() {
        if (this.t == 1 || !d1()) {
            this.x = this.w;
        } else {
            this.x = !this.w;
        }
    }

    @Override // androidx.recyclerview.widget.a
    public final void m(String str) {
        if (this.F == null) {
            super.m(str);
        }
    }

    @Override // androidx.recyclerview.widget.a
    public final void m0(int i, int i2) {
        b1(i, i2, 2);
    }

    public final int m1(int i, f33 f33Var, k33 k33Var) {
        if (G() == 0 || i == 0) {
            return 0;
        }
        h1(i, k33Var);
        iu1 iu1Var = this.v;
        int iS0 = S0(f33Var, iu1Var, k33Var);
        if (iu1Var.b >= iS0) {
            i = i < 0 ? -iS0 : iS0;
        }
        this.r.r(-i);
        this.D = this.x;
        iu1Var.b = 0;
        i1(f33Var, iu1Var);
        return i;
    }

    public final void n1(int i) {
        iu1 iu1Var = this.v;
        iu1Var.e = i;
        iu1Var.d = this.x != (i == -1) ? -1 : 1;
    }

    @Override // androidx.recyclerview.widget.a
    public final boolean o() {
        return this.t == 0;
    }

    @Override // androidx.recyclerview.widget.a
    public final void o0(RecyclerView recyclerView, int i, int i2) {
        b1(i, i2, 4);
    }

    public final void o1(int i, k33 k33Var) {
        int iN;
        int iN2;
        int i2;
        iu1 iu1Var = this.v;
        boolean z = false;
        iu1Var.b = 0;
        iu1Var.c = i;
        yw1 yw1Var = this.e;
        zu0 zu0Var = this.r;
        if (yw1Var == null || !yw1Var.e || (i2 = k33Var.a) == -1) {
            iN = 0;
            iN2 = 0;
        } else {
            if (this.x == (i2 < i)) {
                iN = zu0Var.n();
                iN2 = 0;
            } else {
                iN2 = zu0Var.n();
                iN = 0;
            }
        }
        RecyclerView recyclerView = this.b;
        if (recyclerView == null || !recyclerView.h) {
            iu1Var.g = zu0Var.h() + iN;
            iu1Var.f = -iN2;
        } else {
            iu1Var.f = zu0Var.m() - iN2;
            iu1Var.g = zu0Var.i() + iN;
        }
        iu1Var.h = false;
        iu1Var.a = true;
        if (zu0Var.k() == 0 && zu0Var.h() == 0) {
            z = true;
        }
        iu1Var.i = z;
    }

    @Override // androidx.recyclerview.widget.a
    public final boolean p() {
        return this.t == 1;
    }

    @Override // androidx.recyclerview.widget.a
    public final void p0(f33 f33Var, k33 k33Var) {
        f1(f33Var, k33Var, true);
    }

    public final void p1(h22 h22Var, int i, int i2) {
        int i3 = h22Var.d;
        int i4 = h22Var.e;
        BitSet bitSet = this.y;
        if (i != -1) {
            int i5 = h22Var.c;
            if (i5 == Integer.MIN_VALUE) {
                h22Var.a();
                i5 = h22Var.c;
            }
            if (i5 - i3 >= i2) {
                bitSet.set(i4, false);
                return;
            }
            return;
        }
        int i6 = h22Var.b;
        if (i6 == Integer.MIN_VALUE) {
            View view = (View) ((ArrayList) h22Var.f).get(0);
            jq3 jq3Var = (jq3) view.getLayoutParams();
            h22Var.b = ((StaggeredGridLayoutManager) h22Var.g).r.g(view);
            jq3Var.getClass();
            i6 = h22Var.b;
        }
        if (i6 + i3 <= i2) {
            bitSet.set(i4, false);
        }
    }

    @Override // androidx.recyclerview.widget.a
    public final boolean q(y23 y23Var) {
        return y23Var instanceof jq3;
    }

    @Override // androidx.recyclerview.widget.a
    public final void q0(k33 k33Var) {
        this.z = -1;
        this.A = Integer.MIN_VALUE;
        this.F = null;
        this.H.a();
    }

    @Override // androidx.recyclerview.widget.a
    public final void r0(Parcelable parcelable) {
        if (parcelable instanceof lq3) {
            lq3 lq3Var = (lq3) parcelable;
            this.F = lq3Var;
            if (this.z != -1) {
                lq3Var.a = -1;
                lq3Var.b = -1;
                lq3Var.d = null;
                lq3Var.c = 0;
                lq3Var.e = 0;
                lq3Var.f = null;
                lq3Var.g = null;
            }
            B0();
        }
    }

    @Override // androidx.recyclerview.widget.a
    public final void s(int i, int i2, k33 k33Var, y40 y40Var) {
        iu1 iu1Var;
        int i3;
        if (this.t != 0) {
            i = i2;
        }
        if (G() == 0 || i == 0) {
            return;
        }
        h1(i, k33Var);
        int[] iArr = this.J;
        int i4 = this.p;
        if (iArr == null || iArr.length < i4) {
            this.J = new int[i4];
        }
        int i5 = 0;
        int i6 = 0;
        while (true) {
            iu1Var = this.v;
            if (i5 >= i4) {
                break;
            }
            int i7 = iu1Var.d;
            h22[] h22VarArr = this.q;
            if (i7 == -1) {
                int i8 = iu1Var.f;
                i3 = i8 - h22VarArr[i5].k(i8);
            } else {
                i3 = h22VarArr[i5].i(iu1Var.g) - iu1Var.g;
            }
            if (i3 >= 0) {
                this.J[i6] = i3;
                i6++;
            }
            i5++;
        }
        Arrays.sort(this.J, 0, i6);
        for (int i9 = 0; i9 < i6; i9++) {
            int i10 = iu1Var.c;
            if (i10 < 0 || i10 >= k33Var.b()) {
                return;
            }
            y40Var.a(iu1Var.c, this.J[i9]);
            iu1Var.c += iu1Var.d;
        }
    }

    @Override // androidx.recyclerview.widget.a
    public final Parcelable s0() {
        int iK;
        int iM;
        int[] iArr;
        lq3 lq3Var = this.F;
        if (lq3Var != null) {
            lq3 lq3Var2 = new lq3();
            lq3Var2.c = lq3Var.c;
            lq3Var2.a = lq3Var.a;
            lq3Var2.b = lq3Var.b;
            lq3Var2.d = lq3Var.d;
            lq3Var2.e = lq3Var.e;
            lq3Var2.f = lq3Var.f;
            lq3Var2.h = lq3Var.h;
            lq3Var2.i = lq3Var.i;
            lq3Var2.j = lq3Var.j;
            lq3Var2.g = lq3Var.g;
            return lq3Var2;
        }
        lq3 lq3Var3 = new lq3();
        lq3Var3.h = this.w;
        lq3Var3.i = this.D;
        lq3Var3.j = this.E;
        l92 l92Var = this.B;
        if (l92Var == null || (iArr = (int[]) l92Var.b) == null) {
            lq3Var3.e = 0;
        } else {
            lq3Var3.f = iArr;
            lq3Var3.e = iArr.length;
            lq3Var3.g = (ArrayList) l92Var.c;
        }
        if (G() <= 0) {
            lq3Var3.a = -1;
            lq3Var3.b = -1;
            lq3Var3.c = 0;
            return lq3Var3;
        }
        lq3Var3.a = this.D ? Y0() : X0();
        View viewT0 = this.x ? T0(true) : U0(true);
        lq3Var3.b = viewT0 != null ? a.R(viewT0) : -1;
        int i = this.p;
        lq3Var3.c = i;
        lq3Var3.d = new int[i];
        for (int i2 = 0; i2 < i; i2++) {
            boolean z = this.D;
            zu0 zu0Var = this.r;
            h22[] h22VarArr = this.q;
            if (z) {
                iK = h22VarArr[i2].i(Integer.MIN_VALUE);
                if (iK != Integer.MIN_VALUE) {
                    iM = zu0Var.i();
                    iK -= iM;
                }
            } else {
                iK = h22VarArr[i2].k(Integer.MIN_VALUE);
                if (iK != Integer.MIN_VALUE) {
                    iM = zu0Var.m();
                    iK -= iM;
                }
            }
            lq3Var3.d[i2] = iK;
        }
        return lq3Var3;
    }

    @Override // androidx.recyclerview.widget.a
    public final void t0(int i) {
        if (i == 0) {
            Q0();
        }
    }

    @Override // androidx.recyclerview.widget.a
    public final int u(k33 k33Var) {
        if (G() == 0) {
            return 0;
        }
        boolean z = !this.I;
        return qg0.o(k33Var, this.r, U0(z), T0(z), this, this.I);
    }

    @Override // androidx.recyclerview.widget.a
    public final int v(k33 k33Var) {
        return R0(k33Var);
    }

    @Override // androidx.recyclerview.widget.a
    public final int w(k33 k33Var) {
        if (G() == 0) {
            return 0;
        }
        boolean z = !this.I;
        return qg0.q(k33Var, this.r, U0(z), T0(z), this, this.I);
    }

    @Override // androidx.recyclerview.widget.a
    public final int x(k33 k33Var) {
        if (G() == 0) {
            return 0;
        }
        boolean z = !this.I;
        return qg0.o(k33Var, this.r, U0(z), T0(z), this, this.I);
    }

    @Override // androidx.recyclerview.widget.a
    public final int y(k33 k33Var) {
        return R0(k33Var);
    }

    @Override // androidx.recyclerview.widget.a
    public final int z(k33 k33Var) {
        if (G() == 0) {
            return 0;
        }
        boolean z = !this.I;
        return qg0.q(k33Var, this.r, U0(z), T0(z), this, this.I);
    }
}
