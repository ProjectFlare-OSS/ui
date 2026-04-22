package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class xt1 extends yf2 {
    public static final ve S;
    public vt1 Q;
    public wt1 R;

    static {
        ve veVarA = mk5.a();
        int i = s50.g;
        veVarA.q(s50.d);
        veVarA.w(1.0f);
        veVarA.x(1);
        S = veVarA;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public xt1(du1 du1Var, vt1 vt1Var) {
        super(du1Var);
        this.Q = vt1Var;
        this.R = du1Var.j != null ? new wt1(this) : null;
        if ((((w92) vt1Var).b.d & 512) == 0) {
            return;
        }
        ki4.p();
        throw null;
    }

    @Override // defpackage.yf2
    public final void P0(xz xzVar, mc1 mc1Var) {
        yf2 yf2Var;
        yf2 yf2Var2 = this.p;
        yf2Var2.getClass();
        yf2Var2.s0(xzVar, mc1Var);
        if (!rx.M(this.o).getShowLayoutBounds() || (yf2Var = this.p) == null) {
            return;
        }
        if (as4.q(this.d, yf2Var.d) && z34.r(yf2Var.z, 0L)) {
            return;
        }
        long j = this.d;
        xzVar.c(0.5f, 0.5f, ((int) (j >> 32)) - 0.5f, ((int) (j & 4294967295L)) - 0.5f, S);
    }

    @Override // defpackage.rs2
    public final void R(long j, float f, q81 q81Var) {
        Q0(j, f, q81Var);
        if (this.j) {
            return;
        }
        L0();
        yf2 yf2Var = this.p;
        yf2Var.getClass();
        yf2Var.k = this.k;
        e0().e();
        yf2Var.k = false;
    }

    @Override // defpackage.t02
    public final int V(vf1 vf1Var) {
        wt1 wt1Var = this.R;
        if (wt1Var == null) {
            return yi1.d(this, vf1Var);
        }
        dc2 dc2Var = wt1Var.t;
        int iC = dc2Var.c(vf1Var);
        if (iC >= 0) {
            return dc2Var.c[iC];
        }
        return Integer.MIN_VALUE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Y0(vt1 vt1Var) {
        if (vt1Var.equals(this.Q) || (((w92) vt1Var).b.d & 512) == 0) {
            this.Q = vt1Var;
        } else {
            ki4.p();
        }
    }

    @Override // defpackage.p52
    public final rs2 p(long j) {
        T(j);
        vt1 vt1Var = this.Q;
        yf2 yf2Var = this.p;
        yf2Var.getClass();
        T0(vt1Var.l(this, yf2Var, j));
        K0();
        return this;
    }

    @Override // defpackage.yf2
    public final void u0() {
        if (this.R == null) {
            this.R = new wt1(this);
        }
    }

    @Override // defpackage.yf2
    public final v02 x0() {
        return this.R;
    }

    @Override // defpackage.yf2
    public final w92 z0() {
        return ((w92) this.Q).b;
    }
}
