package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class yf1 extends od4 {
    public static final int[] k = new int[2];

    public static void m(int[] iArr, int i, int i2, int i3, int i4, float f, int i5) {
        int i6 = i2 - i;
        int i7 = i4 - i3;
        if (i5 != -1) {
            if (i5 == 0) {
                iArr[0] = (int) ((i7 * f) + 0.5f);
                iArr[1] = i7;
                return;
            } else {
                if (i5 != 1) {
                    return;
                }
                iArr[0] = i6;
                iArr[1] = (int) ((i6 * f) + 0.5f);
                return;
            }
        }
        int i8 = (int) ((i7 * f) + 0.5f);
        int i9 = (int) ((i6 / f) + 0.5f);
        if (i8 <= i6) {
            iArr[0] = i8;
            iArr[1] = i7;
        } else if (i9 <= i7) {
            iArr[0] = i6;
            iArr[1] = i9;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0026  */
    @Override // defpackage.zn0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(defpackage.zn0 r24) {
        /*
            Method dump skipped, instruction units count: 901
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yf1.a(zn0):void");
    }

    @Override // defpackage.od4
    public final void d() {
        ad0 ad0Var;
        ad0 ad0Var2;
        int i;
        ad0 ad0Var3;
        ad0 ad0Var4;
        int i2;
        ad0 ad0Var5 = this.b;
        boolean z = ad0Var5.a;
        dp0 dp0Var = this.e;
        if (z) {
            dp0Var.d(ad0Var5.o());
        }
        boolean z2 = dp0Var.j;
        ArrayList arrayList = dp0Var.k;
        ArrayList arrayList2 = dp0Var.l;
        do0 do0Var = this.i;
        do0 do0Var2 = this.h;
        if (!z2) {
            ad0 ad0Var6 = this.b;
            int i3 = ad0Var6.o0[0];
            this.d = i3;
            if (i3 != 3) {
                if (i3 == 4 && (ad0Var4 = ad0Var6.S) != null && ((i2 = ad0Var4.o0[0]) == 1 || i2 == 4)) {
                    int iO = (ad0Var4.o() - this.b.H.d()) - this.b.J.d();
                    od4.b(do0Var2, ad0Var4.d.h, this.b.H.d());
                    od4.b(do0Var, ad0Var4.d.i, -this.b.J.d());
                    dp0Var.d(iO);
                    return;
                }
                if (i3 == 1) {
                    dp0Var.d(ad0Var6.o());
                }
            }
        } else if (this.d == 4 && (ad0Var2 = (ad0Var = this.b).S) != null && ((i = ad0Var2.o0[0]) == 1 || i == 4)) {
            od4.b(do0Var2, ad0Var2.d.h, ad0Var.H.d());
            od4.b(do0Var, ad0Var2.d.i, -this.b.J.d());
            return;
        }
        if (dp0Var.j) {
            ad0 ad0Var7 = this.b;
            if (ad0Var7.a) {
                ic0[] ic0VarArr = ad0Var7.P;
                ic0 ic0Var = ic0VarArr[0];
                ic0 ic0Var2 = ic0Var.f;
                if (ic0Var2 != null && ic0VarArr[1].f != null) {
                    boolean zV = ad0Var7.v();
                    ad0 ad0Var8 = this.b;
                    if (zV) {
                        do0Var2.f = ad0Var8.P[0].d();
                        do0Var.f = -this.b.P[1].d();
                        return;
                    }
                    do0 do0VarH = od4.h(ad0Var8.P[0]);
                    if (do0VarH != null) {
                        od4.b(do0Var2, do0VarH, this.b.P[0].d());
                    }
                    do0 do0VarH2 = od4.h(this.b.P[1]);
                    if (do0VarH2 != null) {
                        od4.b(do0Var, do0VarH2, -this.b.P[1].d());
                    }
                    do0Var2.b = true;
                    do0Var.b = true;
                    return;
                }
                if (ic0Var2 != null) {
                    do0 do0VarH3 = od4.h(ic0Var);
                    if (do0VarH3 != null) {
                        od4.b(do0Var2, do0VarH3, this.b.P[0].d());
                        od4.b(do0Var, do0Var2, dp0Var.g);
                        return;
                    }
                    return;
                }
                ic0 ic0Var3 = ic0VarArr[1];
                if (ic0Var3.f != null) {
                    do0 do0VarH4 = od4.h(ic0Var3);
                    if (do0VarH4 != null) {
                        od4.b(do0Var, do0VarH4, -this.b.P[1].d());
                        od4.b(do0Var2, do0Var, -dp0Var.g);
                        return;
                    }
                    return;
                }
                if ((ad0Var7 instanceof qq) || ad0Var7.S == null || ad0Var7.g(7).f != null) {
                    return;
                }
                ad0 ad0Var9 = this.b;
                od4.b(do0Var2, ad0Var9.S.d.h, ad0Var9.p());
                od4.b(do0Var, do0Var2, dp0Var.g);
                return;
            }
        }
        if (this.d == 3) {
            ad0 ad0Var10 = this.b;
            int i4 = ad0Var10.r;
            if (i4 == 2) {
                ad0 ad0Var11 = ad0Var10.S;
                if (ad0Var11 != null) {
                    dp0 dp0Var2 = ad0Var11.e.e;
                    arrayList2.add(dp0Var2);
                    dp0Var2.k.add(dp0Var);
                    dp0Var.b = true;
                    arrayList.add(do0Var2);
                    arrayList.add(do0Var);
                }
            } else if (i4 == 3) {
                if (ad0Var10.s == 3) {
                    do0Var2.a = this;
                    do0Var.a = this;
                    x84 x84Var = ad0Var10.e;
                    x84Var.h.a = this;
                    x84Var.i.a = this;
                    dp0Var.a = this;
                    if (ad0Var10.w()) {
                        arrayList2.add(this.b.e.e);
                        this.b.e.e.k.add(dp0Var);
                        x84 x84Var2 = this.b.e;
                        x84Var2.e.a = this;
                        arrayList2.add(x84Var2.h);
                        arrayList2.add(this.b.e.i);
                        this.b.e.h.k.add(dp0Var);
                        this.b.e.i.k.add(dp0Var);
                    } else {
                        boolean zV2 = this.b.v();
                        ad0 ad0Var12 = this.b;
                        if (zV2) {
                            ad0Var12.e.e.l.add(dp0Var);
                            arrayList.add(this.b.e.e);
                        } else {
                            ad0Var12.e.e.l.add(dp0Var);
                        }
                    }
                } else {
                    dp0 dp0Var3 = ad0Var10.e.e;
                    arrayList2.add(dp0Var3);
                    dp0Var3.k.add(dp0Var);
                    this.b.e.h.k.add(dp0Var);
                    this.b.e.i.k.add(dp0Var);
                    dp0Var.b = true;
                    arrayList.add(do0Var2);
                    arrayList.add(do0Var);
                    do0Var2.l.add(dp0Var);
                    do0Var.l.add(dp0Var);
                }
            }
        }
        ad0 ad0Var13 = this.b;
        ic0[] ic0VarArr2 = ad0Var13.P;
        ic0 ic0Var4 = ic0VarArr2[0];
        ic0 ic0Var5 = ic0Var4.f;
        if (ic0Var5 != null && ic0VarArr2[1].f != null) {
            boolean zV3 = ad0Var13.v();
            ad0 ad0Var14 = this.b;
            if (zV3) {
                do0Var2.f = ad0Var14.P[0].d();
                do0Var.f = -this.b.P[1].d();
                return;
            }
            do0 do0VarH5 = od4.h(ad0Var14.P[0]);
            do0 do0VarH6 = od4.h(this.b.P[1]);
            if (do0VarH5 != null) {
                do0VarH5.b(this);
            }
            if (do0VarH6 != null) {
                do0VarH6.b(this);
            }
            this.j = 4;
            return;
        }
        if (ic0Var5 != null) {
            do0 do0VarH7 = od4.h(ic0Var4);
            if (do0VarH7 != null) {
                od4.b(do0Var2, do0VarH7, this.b.P[0].d());
                c(do0Var, do0Var2, 1, dp0Var);
                return;
            }
            return;
        }
        ic0 ic0Var6 = ic0VarArr2[1];
        if (ic0Var6.f != null) {
            do0 do0VarH8 = od4.h(ic0Var6);
            if (do0VarH8 != null) {
                od4.b(do0Var, do0VarH8, -this.b.P[1].d());
                c(do0Var2, do0Var, -1, dp0Var);
                return;
            }
            return;
        }
        if ((ad0Var13 instanceof qq) || (ad0Var3 = ad0Var13.S) == null) {
            return;
        }
        od4.b(do0Var2, ad0Var3.d.h, ad0Var13.p());
        c(do0Var, do0Var2, 1, dp0Var);
    }

    @Override // defpackage.od4
    public final void e() {
        do0 do0Var = this.h;
        if (do0Var.j) {
            this.b.X = do0Var.g;
        }
    }

    @Override // defpackage.od4
    public final void f() {
        this.c = null;
        this.h.c();
        this.i.c();
        this.e.c();
        this.g = false;
    }

    @Override // defpackage.od4
    public final boolean k() {
        return this.d != 3 || this.b.r == 0;
    }

    public final void n() {
        this.g = false;
        do0 do0Var = this.h;
        do0Var.c();
        do0Var.j = false;
        do0 do0Var2 = this.i;
        do0Var2.c();
        do0Var2.j = false;
        this.e.j = false;
    }

    public final String toString() {
        return "HorizontalRun " + this.b.g0;
    }
}
