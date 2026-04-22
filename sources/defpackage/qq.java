package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class qq extends ad0 {
    public ad0[] p0;
    public int q0;
    public int r0;
    public boolean s0;
    public int t0;
    public boolean u0;

    public final void N(int i, nd4 nd4Var, ArrayList arrayList) {
        for (int i2 = 0; i2 < this.q0; i2++) {
            ad0 ad0Var = this.p0[i2];
            ArrayList arrayList2 = nd4Var.a;
            if (!arrayList2.contains(ad0Var)) {
                arrayList2.add(ad0Var);
            }
        }
        for (int i3 = 0; i3 < this.q0; i3++) {
            mk5.D(this.p0[i3], i, arrayList, nd4Var);
        }
    }

    public final boolean O() {
        int i;
        int i2;
        int i3;
        boolean z = true;
        int i4 = 0;
        while (true) {
            i = this.q0;
            if (i4 >= i) {
                break;
            }
            ad0 ad0Var = this.p0[i4];
            if ((this.s0 || ad0Var.c()) && ((((i2 = this.r0) == 0 || i2 == 1) && !ad0Var.y()) || (((i3 = this.r0) == 2 || i3 == 3) && !ad0Var.z()))) {
                z = false;
            }
            i4++;
        }
        if (!z || i <= 0) {
            return false;
        }
        int iMax = 0;
        boolean z2 = false;
        for (int i5 = 0; i5 < this.q0; i5++) {
            ad0 ad0Var2 = this.p0[i5];
            if (this.s0 || ad0Var2.c()) {
                if (!z2) {
                    int i6 = this.r0;
                    if (i6 == 0) {
                        iMax = ad0Var2.g(2).c();
                    } else if (i6 == 1) {
                        iMax = ad0Var2.g(4).c();
                    } else if (i6 == 2) {
                        iMax = ad0Var2.g(3).c();
                    } else if (i6 == 3) {
                        iMax = ad0Var2.g(5).c();
                    }
                    z2 = true;
                }
                int i7 = this.r0;
                if (i7 == 0) {
                    iMax = Math.min(iMax, ad0Var2.g(2).c());
                } else if (i7 == 1) {
                    iMax = Math.max(iMax, ad0Var2.g(4).c());
                } else if (i7 == 2) {
                    iMax = Math.min(iMax, ad0Var2.g(3).c());
                } else if (i7 == 3) {
                    iMax = Math.max(iMax, ad0Var2.g(5).c());
                }
            }
        }
        int i8 = iMax + this.t0;
        int i9 = this.r0;
        if (i9 == 0 || i9 == 1) {
            F(i8, i8);
        } else {
            G(i8, i8);
        }
        this.u0 = true;
        return true;
    }

    public final int P() {
        int i = this.r0;
        if (i == 0 || i == 1) {
            return 0;
        }
        return (i == 2 || i == 3) ? 1 : -1;
    }

    @Override // defpackage.ad0
    public final void b(zw1 zw1Var, boolean z) {
        boolean z2;
        int i;
        int i2;
        ic0[] ic0VarArr = this.P;
        ic0 ic0Var = this.H;
        ic0VarArr[0] = ic0Var;
        int i3 = 2;
        ic0 ic0Var2 = this.I;
        ic0VarArr[2] = ic0Var2;
        ic0 ic0Var3 = this.J;
        ic0VarArr[1] = ic0Var3;
        ic0 ic0Var4 = this.K;
        ic0VarArr[3] = ic0Var4;
        for (ic0 ic0Var5 : ic0VarArr) {
            ic0Var5.i = zw1Var.k(ic0Var5);
        }
        int i4 = this.r0;
        if (i4 < 0 || i4 >= 4) {
            return;
        }
        ic0 ic0Var6 = ic0VarArr[i4];
        if (!this.u0) {
            O();
        }
        if (this.u0) {
            this.u0 = false;
            int i5 = this.r0;
            if (i5 == 0 || i5 == 1) {
                zw1Var.d(ic0Var.i, this.X);
                zw1Var.d(ic0Var3.i, this.X);
                return;
            } else {
                if (i5 == 2 || i5 == 3) {
                    zw1Var.d(ic0Var2.i, this.Y);
                    zw1Var.d(ic0Var4.i, this.Y);
                    return;
                }
                return;
            }
        }
        for (int i6 = 0; i6 < this.q0; i6++) {
            ad0 ad0Var = this.p0[i6];
            if ((this.s0 || ad0Var.c()) && ((((i2 = this.r0) == 0 || i2 == 1) && ad0Var.o0[0] == 3 && ad0Var.H.f != null && ad0Var.J.f != null) || ((i2 == 2 || i2 == 3) && ad0Var.o0[1] == 3 && ad0Var.I.f != null && ad0Var.K.f != null))) {
                z2 = true;
                break;
            }
        }
        z2 = false;
        boolean z3 = ic0Var.e() || ic0Var3.e();
        boolean z4 = ic0Var2.e() || ic0Var4.e();
        int i7 = !(!z2 && (((i = this.r0) == 0 && z3) || ((i == 2 && z4) || ((i == 1 && z3) || (i == 3 && z4))))) ? 4 : 5;
        int i8 = 0;
        while (i8 < this.q0) {
            ad0 ad0Var2 = this.p0[i8];
            if (this.s0 || ad0Var2.c()) {
                xo3 xo3VarK = zw1Var.k(ad0Var2.P[this.r0]);
                ic0[] ic0VarArr2 = ad0Var2.P;
                int i9 = this.r0;
                ic0 ic0Var7 = ic0VarArr2[i9];
                ic0Var7.i = xo3VarK;
                ic0 ic0Var8 = ic0Var7.f;
                int i10 = (ic0Var8 == null || ic0Var8.d != this) ? 0 : ic0Var7.g;
                if (i9 == 0 || i9 == i3) {
                    xo3 xo3Var = ic0Var6.i;
                    int i11 = this.t0 - i10;
                    zl zlVarL = zw1Var.l();
                    xo3 xo3VarM = zw1Var.m();
                    xo3VarM.d = 0;
                    zlVarL.c(xo3Var, xo3VarK, xo3VarM, i11);
                    zw1Var.c(zlVarL);
                } else {
                    xo3 xo3Var2 = ic0Var6.i;
                    int i12 = this.t0 + i10;
                    zl zlVarL2 = zw1Var.l();
                    xo3 xo3VarM2 = zw1Var.m();
                    xo3VarM2.d = 0;
                    zlVarL2.b(xo3Var2, xo3VarK, xo3VarM2, i12);
                    zw1Var.c(zlVarL2);
                }
                zw1Var.e(ic0Var6.i, xo3VarK, this.t0 + i10, i7);
            }
            i8++;
            i3 = 2;
        }
        int i13 = this.r0;
        if (i13 == 0) {
            zw1Var.e(ic0Var3.i, ic0Var.i, 0, 8);
            zw1Var.e(ic0Var.i, this.S.J.i, 0, 4);
            zw1Var.e(ic0Var.i, this.S.H.i, 0, 0);
            return;
        }
        if (i13 == 1) {
            zw1Var.e(ic0Var.i, ic0Var3.i, 0, 8);
            zw1Var.e(ic0Var.i, this.S.H.i, 0, 4);
            zw1Var.e(ic0Var.i, this.S.J.i, 0, 0);
        } else if (i13 == 2) {
            zw1Var.e(ic0Var4.i, ic0Var2.i, 0, 8);
            zw1Var.e(ic0Var2.i, this.S.K.i, 0, 4);
            zw1Var.e(ic0Var2.i, this.S.I.i, 0, 0);
        } else if (i13 == 3) {
            zw1Var.e(ic0Var2.i, ic0Var4.i, 0, 8);
            zw1Var.e(ic0Var2.i, this.S.I.i, 0, 4);
            zw1Var.e(ic0Var2.i, this.S.K.i, 0, 0);
        }
    }

    @Override // defpackage.ad0
    public final boolean c() {
        return true;
    }

    @Override // defpackage.ad0
    public final String toString() {
        String strP = pk4.p(new StringBuilder("[Barrier] "), this.g0, " {");
        for (int i = 0; i < this.q0; i++) {
            ad0 ad0Var = this.p0[i];
            if (i > 0) {
                strP = strP.concat(", ");
            }
            strP = strP + ad0Var.g0;
        }
        return strP.concat("}");
    }

    @Override // defpackage.ad0
    public final boolean y() {
        return this.u0;
    }

    @Override // defpackage.ad0
    public final boolean z() {
        return this.u0;
    }
}
