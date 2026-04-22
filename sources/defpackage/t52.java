package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class t52 extends rs2 implements p52, fb, la2 {
    public float D;
    public boolean E;
    public q81 F;
    public boolean I;
    public final gu1 g;
    public boolean h;
    public boolean k;
    public boolean l;
    public q81 o;
    public Object q;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean z;
    public int i = Integer.MAX_VALUE;
    public int j = Integer.MAX_VALUE;
    public bu1 m = bu1.c;
    public long n = 0;
    public boolean p = true;
    public final eu1 w = new eu1(this, 0);
    public final wc2 x = new wc2(new t52[16]);
    public boolean y = true;
    public long A = gd0.b(0, 0, 15);
    public final s52 B = new s52(this, 1);
    public final s52 C = new s52(this, 0);
    public long G = 0;
    public final s52 H = new s52(this, 2);

    public t52(gu1 gu1Var) {
        this.g = gu1Var;
    }

    @Override // defpackage.fb
    public final void N() {
        du1.N(this.g.a, false, 7);
    }

    @Override // defpackage.rs2
    public final int O() {
        return this.g.a().O();
    }

    @Override // defpackage.rs2
    public final int P() {
        return this.g.a().P();
    }

    @Override // defpackage.rs2
    public final void R(long j, float f, q81 q81Var) {
        qs2 placementScope;
        gu1 gu1Var = this.g;
        du1 du1Var = gu1Var.a;
        try {
            this.s = true;
            if (!z34.r(j, this.n) || this.I) {
                if (gu1Var.k || gu1Var.j || this.I) {
                    this.u = true;
                    this.I = false;
                }
                W();
            }
            z02 z02Var = gu1Var.q;
            if (z02Var != null) {
                gu1 gu1Var2 = z02Var.g;
                if (z02Var.q == x02.c && !um1.q(gu1Var2.a)) {
                    gu1Var2.c = true;
                }
            }
            z02 z02Var2 = gu1Var.q;
            if (z02Var2 != null && z02Var2.U()) {
                yf2 yf2Var = gu1Var.a().q;
                if (yf2Var == null || (placementScope = yf2Var.l) == null) {
                    placementScope = rx.M(du1Var).getPlacementScope();
                }
                z02 z02Var3 = gu1Var.q;
                z02Var3.getClass();
                du1 du1VarQ = du1Var.q();
                if (du1VarQ != null) {
                    du1VarQ.G.h = 0;
                }
                z02Var3.j = Integer.MAX_VALUE;
                qs2.f(placementScope, z02Var3, (int) (j >> 32), (int) (4294967295L & j));
            }
            z02 z02Var4 = gu1Var.q;
            if (z02Var4 != null && !z02Var4.l) {
                mk1.b("Error: Placement happened before lookahead.");
            }
            Y(j, q81Var);
        } catch (Throwable th) {
            du1Var.Q(th);
            throw null;
        }
    }

    public final void U() {
        boolean z = this.r;
        this.r = true;
        gu1 gu1Var = this.g;
        du1 du1Var = gu1Var.a;
        eo eoVar = du1Var.F;
        if (!z) {
            ((rk1) eoVar.d).L0();
            rx.M(du1Var).getRectManager().f(gu1Var.a, true);
            if (du1Var.n()) {
                du1.N(du1Var, true, 6);
            } else if (du1Var.G.e) {
                du1.L(du1Var, true, 6);
            }
        }
        yf2 yf2Var = ((rk1) eoVar.d).p;
        for (yf2 yf2Var2 = (yf2) eoVar.e; !um1.d(yf2Var2, yf2Var) && yf2Var2 != null; yf2Var2 = yf2Var2.p) {
            if (yf2Var2.K) {
                yf2Var2.G0();
            }
        }
        wc2 wc2VarU = du1Var.u();
        Object[] objArr = wc2VarU.a;
        int i = wc2VarU.c;
        for (int i2 = 0; i2 < i; i2++) {
            du1 du1Var2 = (du1) objArr[i2];
            if (du1Var2.r() != Integer.MAX_VALUE) {
                du1Var2.G.p.U();
                du1.O(du1Var2);
            }
        }
    }

    public final void V() {
        if (this.r) {
            this.r = false;
            gu1 gu1Var = this.g;
            du1 du1Var = gu1Var.a;
            du1 du1Var2 = gu1Var.a;
            rx.M(du1Var).getRectManager().h(du1Var2);
            eo eoVar = du1Var2.F;
            yf2 yf2Var = ((rk1) eoVar.d).p;
            for (yf2 yf2Var2 = (yf2) eoVar.e; !um1.d(yf2Var2, yf2Var) && yf2Var2 != null; yf2Var2 = yf2Var2.p) {
                yf2Var2.N0();
                yf2Var2.S0();
            }
            wc2 wc2VarU = du1Var2.u();
            Object[] objArr = wc2VarU.a;
            int i = wc2VarU.c;
            for (int i2 = 0; i2 < i; i2++) {
                ((du1) objArr[i2]).G.p.V();
            }
        }
    }

    public final void W() {
        gu1 gu1Var = this.g;
        if (gu1Var.l > 0) {
            wc2 wc2VarU = gu1Var.a.u();
            Object[] objArr = wc2VarU.a;
            int i = wc2VarU.c;
            for (int i2 = 0; i2 < i; i2++) {
                du1 du1Var = (du1) objArr[i2];
                gu1 gu1Var2 = du1Var.G;
                boolean z = gu1Var2.j;
                t52 t52Var = gu1Var2.p;
                if ((z || gu1Var2.k) && !t52Var.u) {
                    du1Var.M(false);
                }
                t52Var.W();
            }
        }
    }

    public final void X() {
        this.E = true;
        gu1 gu1Var = this.g;
        du1 du1VarQ = gu1Var.a.q();
        float f = c().A;
        du1 du1Var = gu1Var.a;
        eo eoVar = du1Var.F;
        yf2 yf2Var = (yf2) eoVar.e;
        rk1 rk1Var = (rk1) eoVar.d;
        while (yf2Var != rk1Var) {
            yf2Var.getClass();
            xt1 xt1Var = (xt1) yf2Var;
            f += xt1Var.A;
            yf2Var = xt1Var.p;
        }
        if (f != this.D) {
            this.D = f;
            if (du1VarQ != null) {
                du1VarQ.H();
            }
            if (du1VarQ != null) {
                du1VarQ.x();
            }
        }
        if (!c().k) {
            boolean z = this.r;
            if (!z || this.w.d()) {
                U();
            }
            if (z) {
                ((rk1) du1Var.F.d).L0();
            } else {
                if (du1VarQ != null) {
                    du1VarQ.x();
                }
                if (this.h && du1VarQ != null) {
                    du1VarQ.M(false);
                }
            }
        }
        if (du1VarQ != null) {
            gu1 gu1Var2 = du1VarQ.G;
            if (!this.h && gu1Var2.d == au1.c) {
                if (this.j != Integer.MAX_VALUE) {
                    mk1.b("Place was called on a node which was placed already");
                }
                int i = gu1Var2.i;
                this.j = i;
                gu1Var2.i = i + 1;
            }
        } else {
            this.j = 0;
        }
        y();
    }

    public final void Y(long j, q81 q81Var) {
        gu1 gu1Var = this.g;
        du1 du1Var = gu1Var.a;
        du1 du1Var2 = gu1Var.a;
        if (du1Var.N) {
            mk1.a("place is called on a deactivated node");
        }
        gu1Var.d = au1.c;
        this.n = j;
        this.o = q81Var;
        this.E = false;
        ed edVarM = rx.M(du1Var2);
        if (this.u || !this.r) {
            this.w.g = false;
            gu1Var.f(false);
            this.F = q81Var;
            this.G = j;
            vl2 snapshotObserver = edVarM.getSnapshotObserver();
            snapshotObserver.a.f(du1Var2, snapshotObserver.f, this.H);
        } else {
            yf2 yf2VarA = gu1Var.a();
            yf2VarA.Q0(z34.K(j, yf2VarA.f), 0.0f, q81Var);
            X();
        }
        gu1Var.d = au1.e;
        if (gu1Var.a().k && (gu1Var.k || gu1Var.j)) {
            requestLayout();
        }
        this.l = true;
    }

    public final boolean Z(long j) {
        gu1 gu1Var = this.g;
        du1 du1Var = gu1Var.a;
        du1 du1Var2 = gu1Var.a;
        try {
            if (du1Var.N) {
                mk1.a("measure is called on a deactivated node");
            }
            ed edVarM = rx.M(du1Var2);
            du1 du1VarQ = du1Var2.q();
            boolean z = true;
            du1Var2.E = du1Var2.E || (du1VarQ != null && du1VarQ.E);
            if (!du1Var2.n() && dd0.a(this.e, j)) {
                edVarM.m(du1Var2, false);
                du1Var2.P();
                return false;
            }
            this.w.f = false;
            wc2 wc2VarU = du1Var2.u();
            Object[] objArr = wc2VarU.a;
            int i = wc2VarU.c;
            for (int i2 = 0; i2 < i; i2++) {
                ((du1) objArr[i2]).G.p.w.c = false;
            }
            this.k = true;
            long j2 = gu1Var.a().d;
            T(j);
            au1 au1Var = gu1Var.d;
            au1 au1Var2 = au1.e;
            if (au1Var != au1Var2) {
                mk1.b("layout state is not idle before measure starts");
            }
            this.A = j;
            au1 au1Var3 = au1.a;
            gu1Var.d = au1Var3;
            this.t = false;
            vl2 snapshotObserver = rx.M(du1Var2).getSnapshotObserver();
            snapshotObserver.a.f(du1Var2, snapshotObserver.c, this.B);
            if (gu1Var.d == au1Var3) {
                this.u = true;
                this.v = true;
                gu1Var.d = au1Var2;
            }
            if (as4.q(gu1Var.a().d, j2) && gu1Var.a().b == this.b && gu1Var.a().c == this.c) {
                z = false;
            }
            S((((long) gu1Var.a().c) & 4294967295L) | (((long) gu1Var.a().b) << 32));
            return z;
        } catch (Throwable th) {
            du1Var.Q(th);
            throw null;
        }
    }

    @Override // defpackage.la2
    public final void b() {
        this.g.a().getClass();
    }

    @Override // defpackage.fb
    public final rk1 c() {
        return (rk1) this.g.a.F.d;
    }

    @Override // defpackage.fb
    public final fb e() {
        gu1 gu1Var;
        du1 du1VarQ = this.g.a.q();
        if (du1VarQ == null || (gu1Var = du1VarQ.G) == null) {
            return null;
        }
        return gu1Var.p;
    }

    @Override // defpackage.fb
    public final eu1 l() {
        return this.w;
    }

    @Override // defpackage.fb
    public final int n() {
        return this.j;
    }

    @Override // defpackage.p52
    public final rs2 p(long j) {
        bu1 bu1Var;
        gu1 gu1Var = this.g;
        du1 du1Var = gu1Var.a;
        du1 du1Var2 = gu1Var.a;
        bu1 bu1Var2 = du1Var.C;
        bu1 bu1Var3 = bu1.c;
        if (bu1Var2 == bu1Var3) {
            du1Var.e();
        }
        if (um1.q(du1Var2)) {
            z02 z02Var = gu1Var.q;
            z02Var.getClass();
            z02Var.k = bu1Var3;
            z02Var.p(j);
        }
        du1 du1VarQ = du1Var2.q();
        if (du1VarQ != null) {
            gu1 gu1Var2 = du1VarQ.G;
            if (this.m != bu1Var3 && !du1Var2.E) {
                mk1.b("measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()");
            }
            int iOrdinal = gu1Var2.d.ordinal();
            if (iOrdinal == 0) {
                bu1Var = bu1.a;
            } else {
                if (iOrdinal != 2) {
                    m23.q(gu1Var2.d, "Measurable could be only measured from the parent's measure or layout block. Parents state is ");
                    return null;
                }
                bu1Var = bu1.b;
            }
            this.m = bu1Var;
        } else {
            this.m = bu1Var3;
        }
        Z(j);
        return this;
    }

    @Override // defpackage.p52
    public final Object q() {
        return this.q;
    }

    @Override // defpackage.fb
    public final void requestLayout() {
        this.g.a.M(false);
    }

    @Override // defpackage.fb
    public final void t(eb ebVar) {
        wc2 wc2VarU = this.g.a.u();
        Object[] objArr = wc2VarU.a;
        int i = wc2VarU.c;
        for (int i2 = 0; i2 < i; i2++) {
            ebVar.invoke(((du1) objArr[i2]).G.p);
        }
    }

    @Override // defpackage.fb
    public final void y() {
        this.z = true;
        eu1 eu1Var = this.w;
        eu1Var.h();
        boolean z = this.u;
        gu1 gu1Var = this.g;
        if (z) {
            wc2 wc2VarU = gu1Var.a.u();
            Object[] objArr = wc2VarU.a;
            int i = wc2VarU.c;
            for (int i2 = 0; i2 < i; i2++) {
                du1 du1Var = (du1) objArr[i2];
                if (du1Var.n() && du1Var.o() == bu1.a && du1.J(du1Var)) {
                    du1.N(gu1Var.a, false, 7);
                }
            }
        }
        if (this.v || (!c().k && this.u)) {
            this.u = false;
            au1 au1Var = gu1Var.d;
            gu1Var.d = au1.c;
            gu1Var.g(false);
            du1 du1Var2 = gu1Var.a;
            vl2 snapshotObserver = rx.M(du1Var2).getSnapshotObserver();
            snapshotObserver.a.f(du1Var2, snapshotObserver.e, this.C);
            gu1Var.d = au1Var;
            this.v = false;
        }
        if (eu1Var.d) {
            eu1Var.e = true;
        }
        if (eu1Var.b && eu1Var.e()) {
            eu1Var.g();
        }
        this.z = false;
    }
}
