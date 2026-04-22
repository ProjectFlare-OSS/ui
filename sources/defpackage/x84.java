package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class x84 extends od4 {
    public do0 k;
    public ls l;

    @Override // defpackage.zn0
    public final void a(zn0 zn0Var) {
        float f;
        float f2;
        float f3;
        int i;
        if (nm4.q(this.j) == 3) {
            ad0 ad0Var = this.b;
            l(ad0Var.I, ad0Var.K, 1);
            return;
        }
        dp0 dp0Var = this.e;
        if (dp0Var.c && !dp0Var.j && this.d == 3) {
            ad0 ad0Var2 = this.b;
            int i2 = ad0Var2.s;
            if (i2 == 2) {
                ad0 ad0Var3 = ad0Var2.S;
                if (ad0Var3 != null) {
                    if (ad0Var3.e.e.j) {
                        dp0Var.d((int) ((r5.g * ad0Var2.z) + 0.5f));
                    }
                }
            } else if (i2 == 3) {
                dp0 dp0Var2 = ad0Var2.d.e;
                if (dp0Var2.j) {
                    int i3 = ad0Var2.W;
                    if (i3 == -1) {
                        f = dp0Var2.g;
                        f2 = ad0Var2.V;
                    } else if (i3 == 0) {
                        f3 = dp0Var2.g * ad0Var2.V;
                        i = (int) (f3 + 0.5f);
                        dp0Var.d(i);
                    } else if (i3 != 1) {
                        i = 0;
                        dp0Var.d(i);
                    } else {
                        f = dp0Var2.g;
                        f2 = ad0Var2.V;
                    }
                    f3 = f / f2;
                    i = (int) (f3 + 0.5f);
                    dp0Var.d(i);
                }
            }
        }
        do0 do0Var = this.h;
        boolean z = do0Var.c;
        ArrayList arrayList = do0Var.l;
        if (z) {
            do0 do0Var2 = this.i;
            boolean z2 = do0Var2.c;
            ArrayList arrayList2 = do0Var2.l;
            if (z2) {
                if (do0Var.j && do0Var2.j && dp0Var.j) {
                    return;
                }
                if (!dp0Var.j && this.d == 3) {
                    ad0 ad0Var4 = this.b;
                    if (ad0Var4.r == 0 && !ad0Var4.w()) {
                        do0 do0Var3 = (do0) arrayList.get(0);
                        do0 do0Var4 = (do0) arrayList2.get(0);
                        int i4 = do0Var3.g + do0Var.f;
                        int i5 = do0Var4.g + do0Var2.f;
                        do0Var.d(i4);
                        do0Var2.d(i5);
                        dp0Var.d(i5 - i4);
                        return;
                    }
                }
                if (!dp0Var.j && this.d == 3 && this.a == 1 && arrayList.size() > 0 && arrayList2.size() > 0) {
                    do0 do0Var5 = (do0) arrayList.get(0);
                    int i6 = (((do0) arrayList2.get(0)).g + do0Var2.f) - (do0Var5.g + do0Var.f);
                    int i7 = dp0Var.m;
                    if (i6 < i7) {
                        dp0Var.d(i6);
                    } else {
                        dp0Var.d(i7);
                    }
                }
                if (dp0Var.j && arrayList.size() > 0 && arrayList2.size() > 0) {
                    do0 do0Var6 = (do0) arrayList.get(0);
                    do0 do0Var7 = (do0) arrayList2.get(0);
                    int i8 = do0Var6.g;
                    int i9 = do0Var.f + i8;
                    int i10 = do0Var7.g;
                    int i11 = do0Var2.f + i10;
                    float f4 = this.b.d0;
                    if (do0Var6 == do0Var7) {
                        f4 = 0.5f;
                    } else {
                        i8 = i9;
                        i10 = i11;
                    }
                    do0Var.d((int) ((((i10 - i8) - dp0Var.g) * f4) + i8 + 0.5f));
                    do0Var2.d(do0Var.g + dp0Var.g);
                }
            }
        }
    }

    @Override // defpackage.od4
    public final void d() {
        ad0 ad0Var;
        ad0 ad0Var2;
        ad0 ad0Var3;
        ad0 ad0Var4;
        do0 do0Var = this.k;
        ad0 ad0Var5 = this.b;
        boolean z = ad0Var5.a;
        dp0 dp0Var = this.e;
        if (z) {
            dp0Var.d(ad0Var5.i());
        }
        boolean z2 = dp0Var.j;
        ArrayList arrayList = dp0Var.k;
        ArrayList arrayList2 = dp0Var.l;
        do0 do0Var2 = this.i;
        do0 do0Var3 = this.h;
        if (!z2) {
            ad0 ad0Var6 = this.b;
            this.d = ad0Var6.o0[1];
            if (ad0Var6.E) {
                this.l = new ls(this);
            }
            int i = this.d;
            if (i != 3) {
                if (i == 4 && (ad0Var4 = this.b.S) != null && ad0Var4.o0[1] == 1) {
                    int i2 = (ad0Var4.i() - this.b.I.d()) - this.b.K.d();
                    od4.b(do0Var3, ad0Var4.e.h, this.b.I.d());
                    od4.b(do0Var2, ad0Var4.e.i, -this.b.K.d());
                    dp0Var.d(i2);
                    return;
                }
                if (i == 1) {
                    dp0Var.d(this.b.i());
                }
            }
        } else if (this.d == 4 && (ad0Var2 = (ad0Var = this.b).S) != null && ad0Var2.o0[1] == 1) {
            od4.b(do0Var3, ad0Var2.e.h, ad0Var.I.d());
            od4.b(do0Var2, ad0Var2.e.i, -this.b.K.d());
            return;
        }
        boolean z3 = dp0Var.j;
        if (z3) {
            ad0 ad0Var7 = this.b;
            if (ad0Var7.a) {
                ic0[] ic0VarArr = ad0Var7.P;
                ic0 ic0Var = ic0VarArr[2];
                ic0 ic0Var2 = ic0Var.f;
                if (ic0Var2 != null && ic0VarArr[3].f != null) {
                    boolean zW = ad0Var7.w();
                    ad0 ad0Var8 = this.b;
                    if (zW) {
                        do0Var3.f = ad0Var8.P[2].d();
                        do0Var2.f = -this.b.P[3].d();
                    } else {
                        do0 do0VarH = od4.h(ad0Var8.P[2]);
                        if (do0VarH != null) {
                            od4.b(do0Var3, do0VarH, this.b.P[2].d());
                        }
                        do0 do0VarH2 = od4.h(this.b.P[3]);
                        if (do0VarH2 != null) {
                            od4.b(do0Var2, do0VarH2, -this.b.P[3].d());
                        }
                        do0Var3.b = true;
                        do0Var2.b = true;
                    }
                    ad0 ad0Var9 = this.b;
                    if (ad0Var9.E) {
                        od4.b(do0Var, do0Var3, ad0Var9.Z);
                        return;
                    }
                    return;
                }
                if (ic0Var2 != null) {
                    do0 do0VarH3 = od4.h(ic0Var);
                    if (do0VarH3 != null) {
                        od4.b(do0Var3, do0VarH3, this.b.P[2].d());
                        od4.b(do0Var2, do0Var3, dp0Var.g);
                        ad0 ad0Var10 = this.b;
                        if (ad0Var10.E) {
                            od4.b(do0Var, do0Var3, ad0Var10.Z);
                            return;
                        }
                        return;
                    }
                    return;
                }
                ic0 ic0Var3 = ic0VarArr[3];
                if (ic0Var3.f != null) {
                    do0 do0VarH4 = od4.h(ic0Var3);
                    if (do0VarH4 != null) {
                        od4.b(do0Var2, do0VarH4, -this.b.P[3].d());
                        od4.b(do0Var3, do0Var2, -dp0Var.g);
                    }
                    ad0 ad0Var11 = this.b;
                    if (ad0Var11.E) {
                        od4.b(do0Var, do0Var3, ad0Var11.Z);
                        return;
                    }
                    return;
                }
                ic0 ic0Var4 = ic0VarArr[4];
                if (ic0Var4.f != null) {
                    do0 do0VarH5 = od4.h(ic0Var4);
                    if (do0VarH5 != null) {
                        od4.b(do0Var, do0VarH5, 0);
                        od4.b(do0Var3, do0Var, -this.b.Z);
                        od4.b(do0Var2, do0Var3, dp0Var.g);
                        return;
                    }
                    return;
                }
                if ((ad0Var7 instanceof qq) || ad0Var7.S == null || ad0Var7.g(7).f != null) {
                    return;
                }
                ad0 ad0Var12 = this.b;
                od4.b(do0Var3, ad0Var12.S.e.h, ad0Var12.q());
                od4.b(do0Var2, do0Var3, dp0Var.g);
                ad0 ad0Var13 = this.b;
                if (ad0Var13.E) {
                    od4.b(do0Var, do0Var3, ad0Var13.Z);
                    return;
                }
                return;
            }
        }
        if (z3 || this.d != 3) {
            dp0Var.b(this);
        } else {
            ad0 ad0Var14 = this.b;
            int i3 = ad0Var14.s;
            if (i3 == 2) {
                ad0 ad0Var15 = ad0Var14.S;
                if (ad0Var15 != null) {
                    dp0 dp0Var2 = ad0Var15.e.e;
                    arrayList2.add(dp0Var2);
                    dp0Var2.k.add(dp0Var);
                    dp0Var.b = true;
                    arrayList.add(do0Var3);
                    arrayList.add(do0Var2);
                }
            } else if (i3 == 3 && !ad0Var14.w()) {
                ad0 ad0Var16 = this.b;
                if (ad0Var16.r != 3) {
                    dp0 dp0Var3 = ad0Var16.d.e;
                    arrayList2.add(dp0Var3);
                    dp0Var3.k.add(dp0Var);
                    dp0Var.b = true;
                    arrayList.add(do0Var3);
                    arrayList.add(do0Var2);
                }
            }
        }
        ad0 ad0Var17 = this.b;
        ic0[] ic0VarArr2 = ad0Var17.P;
        ic0 ic0Var5 = ic0VarArr2[2];
        ic0 ic0Var6 = ic0Var5.f;
        if (ic0Var6 != null && ic0VarArr2[3].f != null) {
            boolean zW2 = ad0Var17.w();
            ad0 ad0Var18 = this.b;
            if (zW2) {
                do0Var3.f = ad0Var18.P[2].d();
                do0Var2.f = -this.b.P[3].d();
            } else {
                do0 do0VarH6 = od4.h(ad0Var18.P[2]);
                do0 do0VarH7 = od4.h(this.b.P[3]);
                if (do0VarH6 != null) {
                    do0VarH6.b(this);
                }
                if (do0VarH7 != null) {
                    do0VarH7.b(this);
                }
                this.j = 4;
            }
            if (this.b.E) {
                c(do0Var, do0Var3, 1, this.l);
            }
        } else if (ic0Var6 != null) {
            do0 do0VarH8 = od4.h(ic0Var5);
            if (do0VarH8 != null) {
                od4.b(do0Var3, do0VarH8, this.b.P[2].d());
                c(do0Var2, do0Var3, 1, dp0Var);
                if (this.b.E) {
                    c(do0Var, do0Var3, 1, this.l);
                }
                if (this.d == 3) {
                    ad0 ad0Var19 = this.b;
                    if (ad0Var19.V > 0.0f) {
                        yf1 yf1Var = ad0Var19.d;
                        if (yf1Var.d == 3) {
                            yf1Var.e.k.add(dp0Var);
                            arrayList2.add(this.b.d.e);
                            dp0Var.a = this;
                        }
                    }
                }
            }
        } else {
            ic0 ic0Var7 = ic0VarArr2[3];
            if (ic0Var7.f != null) {
                do0 do0VarH9 = od4.h(ic0Var7);
                if (do0VarH9 != null) {
                    od4.b(do0Var2, do0VarH9, -this.b.P[3].d());
                    c(do0Var3, do0Var2, -1, dp0Var);
                    if (this.b.E) {
                        c(do0Var, do0Var3, 1, this.l);
                    }
                }
            } else {
                ic0 ic0Var8 = ic0VarArr2[4];
                if (ic0Var8.f != null) {
                    do0 do0VarH10 = od4.h(ic0Var8);
                    if (do0VarH10 != null) {
                        od4.b(do0Var, do0VarH10, 0);
                        c(do0Var3, do0Var, -1, this.l);
                        c(do0Var2, do0Var3, 1, dp0Var);
                    }
                } else if (!(ad0Var17 instanceof qq) && (ad0Var3 = ad0Var17.S) != null) {
                    od4.b(do0Var3, ad0Var3.e.h, ad0Var17.q());
                    c(do0Var2, do0Var3, 1, dp0Var);
                    if (this.b.E) {
                        c(do0Var, do0Var3, 1, this.l);
                    }
                    if (this.d == 3) {
                        ad0 ad0Var20 = this.b;
                        if (ad0Var20.V > 0.0f) {
                            yf1 yf1Var2 = ad0Var20.d;
                            if (yf1Var2.d == 3) {
                                yf1Var2.e.k.add(dp0Var);
                                arrayList2.add(this.b.d.e);
                                dp0Var.a = this;
                            }
                        }
                    }
                }
            }
        }
        if (arrayList2.size() == 0) {
            dp0Var.c = true;
        }
    }

    @Override // defpackage.od4
    public final void e() {
        do0 do0Var = this.h;
        if (do0Var.j) {
            this.b.Y = do0Var.g;
        }
    }

    @Override // defpackage.od4
    public final void f() {
        this.c = null;
        this.h.c();
        this.i.c();
        this.k.c();
        this.e.c();
        this.g = false;
    }

    @Override // defpackage.od4
    public final boolean k() {
        return this.d != 3 || this.b.s == 0;
    }

    public final void m() {
        this.g = false;
        do0 do0Var = this.h;
        do0Var.c();
        do0Var.j = false;
        do0 do0Var2 = this.i;
        do0Var2.c();
        do0Var2.j = false;
        do0 do0Var3 = this.k;
        do0Var3.c();
        do0Var3.j = false;
        this.e.j = false;
    }

    public final String toString() {
        return "VerticalRun " + this.b.g0;
    }
}
