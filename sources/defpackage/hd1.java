package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class hd1 extends ad0 {
    public float p0 = -1.0f;
    public int q0 = -1;
    public int r0 = -1;
    public ic0 s0 = this.I;
    public int t0 = 0;
    public boolean u0;

    public hd1() {
        this.Q.clear();
        this.Q.add(this.s0);
        int length = this.P.length;
        for (int i = 0; i < length; i++) {
            this.P[i] = this.s0;
        }
    }

    @Override // defpackage.ad0
    public final void M(zw1 zw1Var, boolean z) {
        if (this.S == null) {
            return;
        }
        ic0 ic0Var = this.s0;
        zw1Var.getClass();
        int iN = zw1.n(ic0Var);
        if (this.t0 == 1) {
            this.X = iN;
            this.Y = 0;
            H(this.S.i());
            K(0);
            return;
        }
        this.X = 0;
        this.Y = iN;
        K(this.S.o());
        H(0);
    }

    public final void N(int i) {
        this.s0.i(i);
        this.u0 = true;
    }

    public final void O(int i) {
        if (this.t0 == i) {
            return;
        }
        this.t0 = i;
        ArrayList arrayList = this.Q;
        arrayList.clear();
        if (this.t0 == 1) {
            this.s0 = this.H;
        } else {
            this.s0 = this.I;
        }
        arrayList.add(this.s0);
        ic0[] ic0VarArr = this.P;
        int length = ic0VarArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            ic0VarArr[i2] = this.s0;
        }
    }

    @Override // defpackage.ad0
    public final void b(zw1 zw1Var, boolean z) {
        bd0 bd0Var = (bd0) this.S;
        if (bd0Var == null) {
            return;
        }
        Object objG = bd0Var.g(2);
        Object objG2 = bd0Var.g(4);
        ad0 ad0Var = this.S;
        boolean z2 = ad0Var != null && ad0Var.o0[0] == 2;
        if (this.t0 == 0) {
            objG = bd0Var.g(3);
            objG2 = bd0Var.g(5);
            ad0 ad0Var2 = this.S;
            z2 = ad0Var2 != null && ad0Var2.o0[1] == 2;
        }
        if (this.u0) {
            ic0 ic0Var = this.s0;
            if (ic0Var.c) {
                xo3 xo3VarK = zw1Var.k(ic0Var);
                zw1Var.d(xo3VarK, this.s0.c());
                if (this.q0 != -1) {
                    if (z2) {
                        zw1Var.f(zw1Var.k(objG2), xo3VarK, 0, 5);
                    }
                } else if (this.r0 != -1 && z2) {
                    xo3 xo3VarK2 = zw1Var.k(objG2);
                    zw1Var.f(xo3VarK, zw1Var.k(objG), 0, 5);
                    zw1Var.f(xo3VarK2, xo3VarK, 0, 5);
                }
                this.u0 = false;
                return;
            }
        }
        if (this.q0 != -1) {
            xo3 xo3VarK3 = zw1Var.k(this.s0);
            zw1Var.e(xo3VarK3, zw1Var.k(objG), this.q0, 8);
            if (z2) {
                zw1Var.f(zw1Var.k(objG2), xo3VarK3, 0, 5);
                return;
            }
            return;
        }
        if (this.r0 != -1) {
            xo3 xo3VarK4 = zw1Var.k(this.s0);
            xo3 xo3VarK5 = zw1Var.k(objG2);
            zw1Var.e(xo3VarK4, xo3VarK5, -this.r0, 8);
            if (z2) {
                zw1Var.f(xo3VarK4, zw1Var.k(objG), 0, 5);
                zw1Var.f(xo3VarK5, xo3VarK4, 0, 5);
                return;
            }
            return;
        }
        if (this.p0 != -1.0f) {
            xo3 xo3VarK6 = zw1Var.k(this.s0);
            xo3 xo3VarK7 = zw1Var.k(objG2);
            float f = this.p0;
            zl zlVarL = zw1Var.l();
            zlVarL.d.g(xo3VarK6, -1.0f);
            zlVarL.d.g(xo3VarK7, f);
            zw1Var.c(zlVarL);
        }
    }

    @Override // defpackage.ad0
    public final boolean c() {
        return true;
    }

    @Override // defpackage.ad0
    public final ic0 g(int i) {
        int iQ = nm4.q(i);
        if (iQ != 1) {
            if (iQ != 2) {
                if (iQ != 3) {
                    if (iQ != 4) {
                        return null;
                    }
                }
            }
            if (this.t0 == 0) {
                return this.s0;
            }
            return null;
        }
        if (this.t0 == 1) {
            return this.s0;
        }
        return null;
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
