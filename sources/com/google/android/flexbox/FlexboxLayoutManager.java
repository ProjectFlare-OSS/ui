package com.google.android.flexbox;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.a;
import defpackage.f33;
import defpackage.i21;
import defpackage.il2;
import defpackage.j33;
import defpackage.jg;
import defpackage.k21;
import defpackage.k33;
import defpackage.l21;
import defpackage.o21;
import defpackage.p21;
import defpackage.q21;
import defpackage.r21;
import defpackage.x23;
import defpackage.y23;
import defpackage.yw1;
import defpackage.zu0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class FlexboxLayoutManager extends a implements i21, j33 {
    public static final Rect N = new Rect();
    public final o21 A;
    public zu0 B;
    public zu0 C;
    public r21 D;
    public int E;
    public int F;
    public int G;
    public int H;
    public final SparseArray I;
    public final Context J;
    public View K;
    public int L;
    public final l21 M;
    public int p;
    public final int q;
    public final int r;
    public boolean t;
    public boolean u;
    public f33 x;
    public k33 y;
    public q21 z;
    public final int s = -1;
    public List v = new ArrayList();
    public final jg w = new jg(this);

    public FlexboxLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        o21 o21Var = new o21(this);
        this.A = o21Var;
        this.E = -1;
        this.F = Integer.MIN_VALUE;
        this.G = Integer.MIN_VALUE;
        this.H = Integer.MIN_VALUE;
        this.I = new SparseArray();
        this.L = -1;
        this.M = new l21();
        x23 x23VarS = a.S(context, attributeSet, i, i2);
        int i3 = x23VarS.a;
        if (i3 != 0) {
            if (i3 == 1) {
                if (x23VarS.c) {
                    g1(3);
                } else {
                    g1(2);
                }
            }
        } else if (x23VarS.c) {
            g1(1);
        } else {
            g1(0);
        }
        int i4 = this.q;
        if (i4 != 1) {
            if (i4 == 0) {
                w0();
                this.v.clear();
                o21.b(o21Var);
                o21Var.d = 0;
            }
            this.q = 1;
            this.B = null;
            this.C = null;
            B0();
        }
        if (this.r != 4) {
            w0();
            this.v.clear();
            o21.b(o21Var);
            o21Var.d = 0;
            this.r = 4;
            B0();
        }
        this.J = context;
    }

    public static boolean X(int i, int i2, int i3) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (i3 > 0 && i != i3) {
            return false;
        }
        if (mode == Integer.MIN_VALUE) {
            return size >= i;
        }
        if (mode != 0) {
            return mode == 1073741824 && size == i;
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.a
    public final y23 C() {
        p21 p21Var = new p21(-2, -2);
        p21Var.e = 0.0f;
        p21Var.f = 1.0f;
        p21Var.g = -1;
        p21Var.h = -1.0f;
        p21Var.k = 16777215;
        p21Var.l = 16777215;
        return p21Var;
    }

    @Override // androidx.recyclerview.widget.a
    public final int C0(int i, f33 f33Var, k33 k33Var) {
        if (!j() || this.q == 0) {
            int iD1 = d1(i, f33Var, k33Var);
            this.I.clear();
            return iD1;
        }
        int iE1 = e1(i);
        this.A.d += iE1;
        this.C.r(-iE1);
        return iE1;
    }

    @Override // androidx.recyclerview.widget.a
    public final y23 D(Context context, AttributeSet attributeSet) {
        p21 p21Var = new p21(context, attributeSet);
        p21Var.e = 0.0f;
        p21Var.f = 1.0f;
        p21Var.g = -1;
        p21Var.h = -1.0f;
        p21Var.k = 16777215;
        p21Var.l = 16777215;
        return p21Var;
    }

    @Override // androidx.recyclerview.widget.a
    public final void D0(int i) {
        this.E = i;
        this.F = Integer.MIN_VALUE;
        r21 r21Var = this.D;
        if (r21Var != null) {
            r21Var.a = -1;
        }
        B0();
    }

    @Override // androidx.recyclerview.widget.a
    public final int E0(int i, f33 f33Var, k33 k33Var) {
        if (j() || (this.q == 0 && !j())) {
            int iD1 = d1(i, f33Var, k33Var);
            this.I.clear();
            return iD1;
        }
        int iE1 = e1(i);
        this.A.d += iE1;
        this.C.r(-iE1);
        return iE1;
    }

    @Override // androidx.recyclerview.widget.a
    public final void N0(RecyclerView recyclerView, int i) {
        yw1 yw1Var = new yw1(recyclerView.getContext());
        yw1Var.a = i;
        O0(yw1Var);
    }

    public final int Q0(k33 k33Var) {
        if (G() == 0) {
            return 0;
        }
        int iB = k33Var.b();
        T0();
        View viewV0 = V0(iB);
        View viewX0 = X0(iB);
        if (k33Var.b() == 0 || viewV0 == null || viewX0 == null) {
            return 0;
        }
        return Math.min(this.B.n(), this.B.d(viewX0) - this.B.g(viewV0));
    }

    public final int R0(k33 k33Var) {
        if (G() == 0) {
            return 0;
        }
        int iB = k33Var.b();
        View viewV0 = V0(iB);
        View viewX0 = X0(iB);
        if (k33Var.b() == 0 || viewV0 == null || viewX0 == null) {
            return 0;
        }
        int iR = a.R(viewV0);
        int iR2 = a.R(viewX0);
        int iAbs = Math.abs(this.B.d(viewX0) - this.B.g(viewV0));
        int i = ((int[]) this.w.d)[iR];
        if (i == 0 || i == -1) {
            return 0;
        }
        return Math.round((i * (iAbs / ((r3[iR2] - i) + 1))) + (this.B.m() - this.B.g(viewV0)));
    }

    public final int S0(k33 k33Var) {
        if (G() != 0) {
            int iB = k33Var.b();
            View viewV0 = V0(iB);
            View viewX0 = X0(iB);
            if (k33Var.b() != 0 && viewV0 != null && viewX0 != null) {
                View viewZ0 = Z0(0, G());
                int iR = viewZ0 == null ? -1 : a.R(viewZ0);
                return (int) ((Math.abs(this.B.d(viewX0) - this.B.g(viewV0)) / (((Z0(G() - 1, -1) != null ? a.R(r4) : -1) - iR) + 1)) * k33Var.b());
            }
        }
        return 0;
    }

    public final void T0() {
        if (this.B != null) {
            return;
        }
        boolean zJ = j();
        int i = this.q;
        if (zJ) {
            if (i == 0) {
                this.B = new il2(this, 0);
                this.C = new il2(this, 1);
                return;
            } else {
                this.B = new il2(this, 1);
                this.C = new il2(this, 0);
                return;
            }
        }
        if (i == 0) {
            this.B = new il2(this, 1);
            this.C = new il2(this, 0);
        } else {
            this.B = new il2(this, 0);
            this.C = new il2(this, 1);
        }
    }

    public final int U0(f33 f33Var, k33 k33Var, q21 q21Var) {
        int i;
        int i2;
        boolean z;
        int i3;
        int i4;
        int i5;
        int i6;
        jg jgVar;
        float f;
        int i7;
        Rect rect;
        int i8;
        int i9;
        int i10;
        int i11;
        boolean z2;
        int i12;
        int i13;
        int i14;
        Rect rect2;
        int i15 = q21Var.f;
        if (i15 != Integer.MIN_VALUE) {
            int i16 = q21Var.a;
            if (i16 < 0) {
                q21Var.f = i15 + i16;
            }
            f1(f33Var, q21Var);
        }
        int i17 = q21Var.a;
        boolean zJ = j();
        int i18 = i17;
        int i19 = 0;
        while (true) {
            if (i18 <= 0 && !this.z.b) {
                break;
            }
            List list = this.v;
            int i20 = q21Var.d;
            if (i20 < 0 || i20 >= k33Var.b() || (i = q21Var.c) < 0 || i >= list.size()) {
                break;
            }
            k21 k21Var = (k21) this.v.get(q21Var.c);
            q21Var.d = k21Var.o;
            boolean zJ2 = j();
            o21 o21Var = this.A;
            Rect rect3 = N;
            jg jgVar2 = this.w;
            if (zJ2) {
                int paddingLeft = getPaddingLeft();
                int paddingRight = getPaddingRight();
                int i21 = this.n;
                int i22 = q21Var.e;
                if (q21Var.h == -1) {
                    i22 -= k21Var.g;
                }
                int i23 = i22;
                int i24 = q21Var.d;
                float f2 = o21Var.d;
                float f3 = paddingLeft - f2;
                float measuredWidth = (i21 - paddingRight) - f2;
                float fMax = Math.max(0.0f, 0.0f);
                int i25 = k21Var.h;
                int i26 = i24;
                int i27 = 0;
                while (i26 < i24 + i25) {
                    int i28 = i25;
                    View viewE = e(i26);
                    if (viewE == null) {
                        i11 = i17;
                        z2 = zJ;
                        i12 = i28;
                        i14 = i24;
                        i13 = i26;
                        rect2 = rect3;
                    } else {
                        i11 = i17;
                        z2 = zJ;
                        if (q21Var.h == 1) {
                            n(viewE, rect3);
                            l(viewE, -1, false);
                        } else {
                            n(viewE, rect3);
                            int i29 = i27;
                            l(viewE, i29, false);
                            i27 = i29 + 1;
                        }
                        float f4 = measuredWidth;
                        long j = ((long[]) jgVar2.e)[i26];
                        int i30 = (int) j;
                        int i31 = (int) (j >> 32);
                        if (h1(viewE, i30, i31, (p21) viewE.getLayoutParams())) {
                            viewE.measure(i30, i31);
                        }
                        float f5 = f3 + ((ViewGroup.MarginLayoutParams) r6).leftMargin + ((y23) viewE.getLayoutParams()).b.left;
                        float f6 = f4 - (((ViewGroup.MarginLayoutParams) r6).rightMargin + ((y23) viewE.getLayoutParams()).b.right);
                        int i32 = i23 + ((y23) viewE.getLayoutParams()).b.top;
                        boolean z3 = this.t;
                        i12 = i28;
                        jg jgVar3 = this.w;
                        if (z3) {
                            int iRound = Math.round(f6) - viewE.getMeasuredWidth();
                            Rect rect4 = rect3;
                            int iRound2 = Math.round(f6);
                            int measuredHeight = viewE.getMeasuredHeight() + i32;
                            i13 = i26;
                            i14 = i24;
                            rect2 = rect4;
                            jgVar3.v(viewE, k21Var, iRound, i32, iRound2, measuredHeight);
                        } else {
                            i13 = i26;
                            i14 = i24;
                            rect2 = rect3;
                            jgVar3.v(viewE, k21Var, Math.round(f5), i32, viewE.getMeasuredWidth() + Math.round(f5), viewE.getMeasuredHeight() + i32);
                        }
                        float measuredWidth2 = viewE.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) r6).rightMargin + ((y23) viewE.getLayoutParams()).b.right + fMax + f5;
                        measuredWidth = f6 - (((viewE.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) r6).leftMargin) + ((y23) viewE.getLayoutParams()).b.left) + fMax);
                        f3 = measuredWidth2;
                    }
                    i26 = i13 + 1;
                    i24 = i14;
                    i17 = i11;
                    zJ = z2;
                    i25 = i12;
                    rect3 = rect2;
                }
                i2 = i17;
                z = zJ;
                q21Var.c += this.z.h;
                i6 = k21Var.g;
                i5 = i18;
            } else {
                i2 = i17;
                z = zJ;
                Rect rect5 = rect3;
                int paddingTop = getPaddingTop();
                int paddingBottom = getPaddingBottom();
                int i33 = this.o;
                int i34 = q21Var.e;
                if (q21Var.h == -1) {
                    int i35 = k21Var.g;
                    i4 = i34 + i35;
                    i3 = i34 - i35;
                } else {
                    i3 = i34;
                    i4 = i3;
                }
                int i36 = q21Var.d;
                float f7 = i33 - paddingBottom;
                float f8 = o21Var.d;
                float measuredHeight2 = paddingTop - f8;
                float f9 = f7 - f8;
                float fMax2 = Math.max(0.0f, 0.0f);
                int i37 = k21Var.h;
                float measuredHeight3 = f9;
                int i38 = i36;
                int i39 = 0;
                while (i38 < i36 + i37) {
                    int i40 = i37;
                    View viewE2 = e(i38);
                    if (viewE2 == null) {
                        jgVar = jgVar2;
                        i7 = i18;
                        i8 = i36;
                        i9 = i38;
                        rect = rect5;
                        i10 = i40;
                    } else {
                        jgVar = jgVar2;
                        float f10 = measuredHeight2;
                        long j2 = ((long[]) jgVar2.e)[i38];
                        int i41 = (int) j2;
                        int i42 = (int) (j2 >> 32);
                        if (h1(viewE2, i41, i42, (p21) viewE2.getLayoutParams())) {
                            viewE2.measure(i41, i42);
                        }
                        float f11 = f10 + ((ViewGroup.MarginLayoutParams) r5).topMargin + ((y23) viewE2.getLayoutParams()).b.top;
                        float f12 = measuredHeight3 - (((ViewGroup.MarginLayoutParams) r5).rightMargin + ((y23) viewE2.getLayoutParams()).b.bottom);
                        if (q21Var.h == 1) {
                            rect = rect5;
                            n(viewE2, rect);
                            f = f12;
                            i7 = i18;
                            l(viewE2, -1, false);
                        } else {
                            f = f12;
                            i7 = i18;
                            rect = rect5;
                            n(viewE2, rect);
                            l(viewE2, i39, false);
                            i39++;
                        }
                        int i43 = i3 + ((y23) viewE2.getLayoutParams()).b.left;
                        int i44 = i4 - ((y23) viewE2.getLayoutParams()).b.right;
                        boolean z4 = this.t;
                        boolean z5 = this.u;
                        i8 = i36;
                        jg jgVar4 = this.w;
                        if (!z4) {
                            i9 = i38;
                            i10 = i40;
                            if (z5) {
                                jgVar4.w(viewE2, k21Var, z4, i43, Math.round(f) - viewE2.getMeasuredHeight(), viewE2.getMeasuredWidth() + i43, Math.round(f));
                            } else {
                                jgVar4.w(viewE2, k21Var, z4, i43, Math.round(f11), viewE2.getMeasuredWidth() + i43, viewE2.getMeasuredHeight() + Math.round(f11));
                            }
                        } else if (z5) {
                            i9 = i38;
                            i10 = i40;
                            jgVar4.w(viewE2, k21Var, z4, i44 - viewE2.getMeasuredWidth(), Math.round(f) - viewE2.getMeasuredHeight(), i44, Math.round(f));
                        } else {
                            i9 = i38;
                            i10 = i40;
                            jgVar4.w(viewE2, k21Var, z4, i44 - viewE2.getMeasuredWidth(), Math.round(f11), i44, viewE2.getMeasuredHeight() + Math.round(f11));
                        }
                        measuredHeight3 = f - (((viewE2.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) r5).bottomMargin) + ((y23) viewE2.getLayoutParams()).b.top) + fMax2);
                        measuredHeight2 = viewE2.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) r5).topMargin + ((y23) viewE2.getLayoutParams()).b.bottom + fMax2 + f11;
                    }
                    i38 = i9 + 1;
                    i18 = i7;
                    i36 = i8;
                    i37 = i10;
                    rect5 = rect;
                    jgVar2 = jgVar;
                }
                i5 = i18;
                q21Var.c += this.z.h;
                i6 = k21Var.g;
            }
            i19 += i6;
            if (z || !this.t) {
                q21Var.e += k21Var.g * q21Var.h;
            } else {
                q21Var.e -= k21Var.g * q21Var.h;
            }
            i18 = i5 - k21Var.g;
            i17 = i2;
            zJ = z;
        }
        int i45 = i17;
        int i46 = q21Var.a - i19;
        q21Var.a = i46;
        int i47 = q21Var.f;
        if (i47 != Integer.MIN_VALUE) {
            int i48 = i47 + i19;
            q21Var.f = i48;
            if (i46 < 0) {
                q21Var.f = i48 + i46;
            }
            f1(f33Var, q21Var);
        }
        return i45 - q21Var.a;
    }

    @Override // androidx.recyclerview.widget.a
    public final boolean V() {
        return true;
    }

    public final View V0(int i) {
        View viewA1 = a1(0, G(), i);
        if (viewA1 == null) {
            return null;
        }
        int i2 = ((int[]) this.w.d)[a.R(viewA1)];
        if (i2 == -1) {
            return null;
        }
        return W0(viewA1, (k21) this.v.get(i2));
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View W0(android.view.View r6, defpackage.k21 r7) {
        /*
            r5 = this;
            boolean r0 = r5.j()
            int r7 = r7.h
            r1 = 1
        L7:
            if (r1 >= r7) goto L3f
            android.view.View r2 = r5.F(r1)
            if (r2 == 0) goto L3c
            int r3 = r2.getVisibility()
            r4 = 8
            if (r3 != r4) goto L18
            goto L3c
        L18:
            boolean r3 = r5.t
            if (r3 == 0) goto L2d
            if (r0 != 0) goto L2d
            zu0 r3 = r5.B
            int r3 = r3.d(r6)
            zu0 r4 = r5.B
            int r4 = r4.d(r2)
            if (r3 >= r4) goto L3c
            goto L3b
        L2d:
            zu0 r3 = r5.B
            int r3 = r3.g(r6)
            zu0 r4 = r5.B
            int r4 = r4.g(r2)
            if (r3 <= r4) goto L3c
        L3b:
            r6 = r2
        L3c:
            int r1 = r1 + 1
            goto L7
        L3f:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayoutManager.W0(android.view.View, k21):android.view.View");
    }

    public final View X0(int i) {
        View viewA1 = a1(G() - 1, -1, i);
        if (viewA1 == null) {
            return null;
        }
        return Y0(viewA1, (k21) this.v.get(((int[]) this.w.d)[a.R(viewA1)]));
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View Y0(android.view.View r6, defpackage.k21 r7) {
        /*
            r5 = this;
            boolean r0 = r5.j()
            int r1 = r5.G()
            int r1 = r1 + (-2)
            int r2 = r5.G()
            int r7 = r7.h
            int r2 = r2 - r7
            int r2 = r2 + (-1)
        L13:
            if (r1 <= r2) goto L4b
            android.view.View r7 = r5.F(r1)
            if (r7 == 0) goto L48
            int r3 = r7.getVisibility()
            r4 = 8
            if (r3 != r4) goto L24
            goto L48
        L24:
            boolean r3 = r5.t
            if (r3 == 0) goto L39
            if (r0 != 0) goto L39
            zu0 r3 = r5.B
            int r3 = r3.g(r6)
            zu0 r4 = r5.B
            int r4 = r4.g(r7)
            if (r3 <= r4) goto L48
            goto L47
        L39:
            zu0 r3 = r5.B
            int r3 = r3.d(r6)
            zu0 r4 = r5.B
            int r4 = r4.d(r7)
            if (r3 >= r4) goto L48
        L47:
            r6 = r7
        L48:
            int r1 = r1 + (-1)
            goto L13
        L4b:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayoutManager.Y0(android.view.View, k21):android.view.View");
    }

    public final View Z0(int i, int i2) {
        int i3 = i2 > i ? 1 : -1;
        while (i != i2) {
            View viewF = F(i);
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop();
            int paddingRight = this.n - getPaddingRight();
            int paddingBottom = this.o - getPaddingBottom();
            int iL = a.L(viewF) - ((ViewGroup.MarginLayoutParams) ((y23) viewF.getLayoutParams())).leftMargin;
            int iP = a.P(viewF) - ((ViewGroup.MarginLayoutParams) ((y23) viewF.getLayoutParams())).topMargin;
            int iO = a.O(viewF) + ((ViewGroup.MarginLayoutParams) ((y23) viewF.getLayoutParams())).rightMargin;
            int iJ = a.J(viewF) + ((ViewGroup.MarginLayoutParams) ((y23) viewF.getLayoutParams())).bottomMargin;
            boolean z = iL >= paddingRight || iO >= paddingLeft;
            boolean z2 = iP >= paddingBottom || iJ >= paddingTop;
            if (z && z2) {
                return viewF;
            }
            i += i3;
        }
        return null;
    }

    @Override // defpackage.j33
    public final PointF a(int i) {
        View viewF;
        if (G() == 0 || (viewF = F(0)) == null) {
            return null;
        }
        int i2 = i < a.R(viewF) ? -1 : 1;
        return j() ? new PointF(0.0f, i2) : new PointF(i2, 0.0f);
    }

    public final View a1(int i, int i2, int i3) {
        int iR;
        T0();
        if (this.z == null) {
            q21 q21Var = new q21();
            q21Var.h = 1;
            this.z = q21Var;
        }
        int iM = this.B.m();
        int i4 = this.B.i();
        int i5 = i2 <= i ? -1 : 1;
        View view = null;
        View view2 = null;
        while (i != i2) {
            View viewF = F(i);
            if (viewF != null && (iR = a.R(viewF)) >= 0 && iR < i3) {
                if (((y23) viewF.getLayoutParams()).a.j()) {
                    if (view2 == null) {
                        view2 = viewF;
                    }
                } else {
                    if (this.B.g(viewF) >= iM && this.B.d(viewF) <= i4) {
                        return viewF;
                    }
                    if (view == null) {
                        view = viewF;
                    }
                }
            }
            i += i5;
        }
        return view != null ? view : view2;
    }

    @Override // defpackage.i21
    public final View b(int i) {
        return e(i);
    }

    @Override // androidx.recyclerview.widget.a
    public final void b0() {
        w0();
    }

    public final int b1(int i, f33 f33Var, k33 k33Var, boolean z) {
        int iD1;
        int i2;
        if (j() || !this.t) {
            int i3 = this.B.i() - i;
            if (i3 <= 0) {
                return 0;
            }
            iD1 = -d1(-i3, f33Var, k33Var);
        } else {
            int iM = i - this.B.m();
            if (iM <= 0) {
                return 0;
            }
            iD1 = d1(iM, f33Var, k33Var);
        }
        int i4 = i + iD1;
        if (!z || (i2 = this.B.i() - i4) <= 0) {
            return iD1;
        }
        this.B.r(i2);
        return i2 + iD1;
    }

    @Override // defpackage.i21
    public final int c(int i, int i2, int i3) {
        return a.H(o(), this.n, this.l, i2, i3);
    }

    @Override // androidx.recyclerview.widget.a
    public final void c0(RecyclerView recyclerView) {
        this.K = (View) recyclerView.getParent();
    }

    public final int c1(int i, f33 f33Var, k33 k33Var, boolean z) {
        int iD1;
        int iM;
        if (j() || !this.t) {
            int iM2 = i - this.B.m();
            if (iM2 <= 0) {
                return 0;
            }
            iD1 = -d1(iM2, f33Var, k33Var);
        } else {
            int i2 = this.B.i() - i;
            if (i2 <= 0) {
                return 0;
            }
            iD1 = d1(-i2, f33Var, k33Var);
        }
        int i3 = i + iD1;
        if (!z || (iM = i3 - this.B.m()) <= 0) {
            return iD1;
        }
        this.B.r(-iM);
        return iD1 - iM;
    }

    @Override // defpackage.i21
    public final void d(View view, int i, int i2, k21 k21Var) {
        n(view, N);
        if (j()) {
            int i3 = ((y23) view.getLayoutParams()).b.left + ((y23) view.getLayoutParams()).b.right;
            k21Var.e += i3;
            k21Var.f += i3;
        } else {
            int i4 = ((y23) view.getLayoutParams()).b.top + ((y23) view.getLayoutParams()).b.bottom;
            k21Var.e += i4;
            k21Var.f += i4;
        }
    }

    @Override // androidx.recyclerview.widget.a
    public final void d0(RecyclerView recyclerView) {
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01ef  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int d1(int r20, defpackage.f33 r21, defpackage.k33 r22) {
        /*
            Method dump skipped, instruction units count: 514
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayoutManager.d1(int, f33, k33):int");
    }

    @Override // defpackage.i21
    public final View e(int i) {
        View view = (View) this.I.get(i);
        return view != null ? view : this.x.d(i);
    }

    public final int e1(int i) {
        if (G() == 0 || i == 0) {
            return 0;
        }
        T0();
        boolean zJ = j();
        View view = this.K;
        int width = zJ ? view.getWidth() : view.getHeight();
        int i2 = zJ ? this.n : this.o;
        int layoutDirection = this.b.getLayoutDirection();
        o21 o21Var = this.A;
        if (layoutDirection == 1) {
            int iAbs = Math.abs(i);
            if (i < 0) {
                return -Math.min((i2 + o21Var.d) - width, iAbs);
            }
            int i3 = o21Var.d;
            if (i3 + i > 0) {
                return -i3;
            }
        } else {
            if (i > 0) {
                return Math.min((i2 - o21Var.d) - width, i);
            }
            int i4 = o21Var.d;
            if (i4 + i < 0) {
                return -i4;
            }
        }
        return i;
    }

    @Override // defpackage.i21
    public final int f(View view, int i, int i2) {
        int i3;
        int i4;
        if (j()) {
            i3 = ((y23) view.getLayoutParams()).b.left;
            i4 = ((y23) view.getLayoutParams()).b.right;
        } else {
            i3 = ((y23) view.getLayoutParams()).b.top;
            i4 = ((y23) view.getLayoutParams()).b.bottom;
        }
        return i3 + i4;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0114 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void f1(defpackage.f33 r10, defpackage.q21 r11) {
        /*
            Method dump skipped, instruction units count: 304
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayoutManager.f1(f33, q21):void");
    }

    @Override // defpackage.i21
    public final int g(int i, int i2, int i3) {
        return a.H(p(), this.o, this.m, i2, i3);
    }

    public final void g1(int i) {
        if (this.p != i) {
            w0();
            this.p = i;
            this.B = null;
            this.C = null;
            this.v.clear();
            o21 o21Var = this.A;
            o21.b(o21Var);
            o21Var.d = 0;
            B0();
        }
    }

    @Override // defpackage.i21
    public final int getAlignContent() {
        return 5;
    }

    @Override // defpackage.i21
    public final int getAlignItems() {
        return this.r;
    }

    @Override // defpackage.i21
    public final int getFlexDirection() {
        return this.p;
    }

    @Override // defpackage.i21
    public final int getFlexItemCount() {
        return this.y.b();
    }

    @Override // defpackage.i21
    public final List getFlexLinesInternal() {
        return this.v;
    }

    @Override // defpackage.i21
    public final int getFlexWrap() {
        return this.q;
    }

    @Override // defpackage.i21
    public final int getLargestMainSize() {
        if (this.v.size() == 0) {
            return 0;
        }
        int size = this.v.size();
        int iMax = Integer.MIN_VALUE;
        for (int i = 0; i < size; i++) {
            iMax = Math.max(iMax, ((k21) this.v.get(i)).e);
        }
        return iMax;
    }

    @Override // defpackage.i21
    public final int getMaxLine() {
        return this.s;
    }

    @Override // defpackage.i21
    public final int getSumOfCrossSize() {
        int size = this.v.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += ((k21) this.v.get(i2)).g;
        }
        return i;
    }

    @Override // defpackage.i21
    public final void h(k21 k21Var) {
    }

    public final boolean h1(View view, int i, int i2, p21 p21Var) {
        return (!view.isLayoutRequested() && this.h && X(view.getWidth(), i, ((ViewGroup.MarginLayoutParams) p21Var).width) && X(view.getHeight(), i2, ((ViewGroup.MarginLayoutParams) p21Var).height)) ? false : true;
    }

    @Override // defpackage.i21
    public final void i(View view, int i) {
        this.I.put(i, view);
    }

    public final void i1(int i) {
        View viewZ0 = Z0(G() - 1, -1);
        if (i >= (viewZ0 != null ? a.R(viewZ0) : -1)) {
            return;
        }
        int iG = G();
        jg jgVar = this.w;
        jgVar.o(iG);
        jgVar.p(iG);
        jgVar.n(iG);
        if (i >= ((int[]) jgVar.d).length) {
            return;
        }
        this.L = i;
        View viewF = F(0);
        if (viewF == null) {
            return;
        }
        this.E = a.R(viewF);
        if (j() || !this.t) {
            this.F = this.B.g(viewF) - this.B.m();
        } else {
            this.F = this.B.j() + this.B.d(viewF);
        }
    }

    @Override // defpackage.i21
    public final boolean j() {
        int i = this.p;
        return i == 0 || i == 1;
    }

    @Override // androidx.recyclerview.widget.a
    public final void j0(int i, int i2) {
        i1(i);
    }

    public final void j1(o21 o21Var, boolean z, boolean z2) {
        int i;
        if (z2) {
            int i2 = j() ? this.m : this.l;
            this.z.b = i2 == 0 || i2 == Integer.MIN_VALUE;
        } else {
            this.z.b = false;
        }
        if (j() || !this.t) {
            this.z.a = this.B.i() - o21Var.c;
        } else {
            this.z.a = o21Var.c - getPaddingRight();
        }
        q21 q21Var = this.z;
        q21Var.d = o21Var.a;
        q21Var.h = 1;
        q21Var.e = o21Var.c;
        q21Var.f = Integer.MIN_VALUE;
        q21Var.c = o21Var.b;
        if (!z || this.v.size() <= 1 || (i = o21Var.b) < 0 || i >= this.v.size() - 1) {
            return;
        }
        k21 k21Var = (k21) this.v.get(o21Var.b);
        q21 q21Var2 = this.z;
        q21Var2.c++;
        q21Var2.d += k21Var.h;
    }

    @Override // defpackage.i21
    public final int k(View view) {
        int i;
        int i2;
        if (j()) {
            i = ((y23) view.getLayoutParams()).b.top;
            i2 = ((y23) view.getLayoutParams()).b.bottom;
        } else {
            i = ((y23) view.getLayoutParams()).b.left;
            i2 = ((y23) view.getLayoutParams()).b.right;
        }
        return i + i2;
    }

    public final void k1(o21 o21Var, boolean z, boolean z2) {
        if (z2) {
            int i = j() ? this.m : this.l;
            this.z.b = i == 0 || i == Integer.MIN_VALUE;
        } else {
            this.z.b = false;
        }
        if (j() || !this.t) {
            this.z.a = o21Var.c - this.B.m();
        } else {
            this.z.a = (this.K.getWidth() - o21Var.c) - this.B.m();
        }
        q21 q21Var = this.z;
        q21Var.d = o21Var.a;
        q21Var.h = -1;
        q21Var.e = o21Var.c;
        q21Var.f = Integer.MIN_VALUE;
        int i2 = o21Var.b;
        q21Var.c = i2;
        if (!z || i2 <= 0) {
            return;
        }
        int size = this.v.size();
        int i3 = o21Var.b;
        if (size > i3) {
            k21 k21Var = (k21) this.v.get(i3);
            q21 q21Var2 = this.z;
            q21Var2.c--;
            q21Var2.d -= k21Var.h;
        }
    }

    @Override // androidx.recyclerview.widget.a
    public final void l0(int i, int i2) {
        i1(Math.min(i, i2));
    }

    @Override // androidx.recyclerview.widget.a
    public final void m0(int i, int i2) {
        i1(i);
    }

    @Override // androidx.recyclerview.widget.a
    public final void n0(int i) {
        i1(i);
    }

    @Override // androidx.recyclerview.widget.a
    public final boolean o() {
        if (this.q == 0) {
            return j();
        }
        if (!j()) {
            return true;
        }
        int i = this.n;
        View view = this.K;
        return i > (view != null ? view.getWidth() : 0);
    }

    @Override // androidx.recyclerview.widget.a
    public final void o0(RecyclerView recyclerView, int i, int i2) {
        i1(i);
        i1(i);
    }

    @Override // androidx.recyclerview.widget.a
    public final boolean p() {
        if (this.q == 0) {
            return !j();
        }
        if (!j()) {
            int i = this.o;
            View view = this.K;
            if (i <= (view != null ? view.getHeight() : 0)) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00ea  */
    @Override // androidx.recyclerview.widget.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void p0(defpackage.f33 r22, defpackage.k33 r23) {
        /*
            Method dump skipped, instruction units count: 988
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayoutManager.p0(f33, k33):void");
    }

    @Override // androidx.recyclerview.widget.a
    public final boolean q(y23 y23Var) {
        return y23Var instanceof p21;
    }

    @Override // androidx.recyclerview.widget.a
    public final void q0(k33 k33Var) {
        this.D = null;
        this.E = -1;
        this.F = Integer.MIN_VALUE;
        this.L = -1;
        o21.b(this.A);
        this.I.clear();
    }

    @Override // androidx.recyclerview.widget.a
    public final void r0(Parcelable parcelable) {
        if (parcelable instanceof r21) {
            this.D = (r21) parcelable;
            B0();
        }
    }

    @Override // androidx.recyclerview.widget.a
    public final Parcelable s0() {
        r21 r21Var = this.D;
        if (r21Var != null) {
            r21 r21Var2 = new r21();
            r21Var2.a = r21Var.a;
            r21Var2.b = r21Var.b;
            return r21Var2;
        }
        r21 r21Var3 = new r21();
        if (G() <= 0) {
            r21Var3.a = -1;
            return r21Var3;
        }
        View viewF = F(0);
        r21Var3.a = a.R(viewF);
        r21Var3.b = this.B.g(viewF) - this.B.m();
        return r21Var3;
    }

    @Override // defpackage.i21
    public final void setFlexLines(List list) {
        this.v = list;
    }

    @Override // androidx.recyclerview.widget.a
    public final int u(k33 k33Var) {
        return Q0(k33Var);
    }

    @Override // androidx.recyclerview.widget.a
    public final int v(k33 k33Var) {
        return R0(k33Var);
    }

    @Override // androidx.recyclerview.widget.a
    public final int w(k33 k33Var) {
        return S0(k33Var);
    }

    @Override // androidx.recyclerview.widget.a
    public final int x(k33 k33Var) {
        return Q0(k33Var);
    }

    @Override // androidx.recyclerview.widget.a
    public final int y(k33 k33Var) {
        return R0(k33Var);
    }

    @Override // androidx.recyclerview.widget.a
    public final int z(k33 k33Var) {
        return S0(k33Var);
    }
}
