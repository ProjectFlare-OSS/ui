package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class z02 extends rs2 implements p52, fb, la2 {
    public boolean B;
    public final gu1 g;
    public boolean h;
    public boolean l;
    public boolean m;
    public dd0 n;
    public q81 p;
    public boolean u;
    public Object x;
    public int i = Integer.MAX_VALUE;
    public int j = Integer.MAX_VALUE;
    public bu1 k = bu1.c;
    public long o = 0;
    public x02 q = x02.c;
    public final eu1 r = new eu1(this, 1);
    public final wc2 s = new wc2(new z02[16]);
    public boolean t = true;
    public final y02 v = new y02(this, 0);
    public boolean w = true;
    public long y = gd0.b(0, 0, 15);
    public final y02 z = new y02(this, 2);
    public final y02 A = new y02(this, 1);

    public z02(gu1 gu1Var) {
        this.g = gu1Var;
        this.x = gu1Var.p.q;
    }

    @Override // defpackage.fb
    public final void N() {
        du1.L(this.g.a, false, 7);
    }

    @Override // defpackage.rs2
    public final void R(long j, float f, q81 q81Var) {
        Z(j, q81Var);
    }

    public final boolean U() {
        gu1 gu1Var = this.g;
        return um1.q(gu1Var.a) || gu1Var.c;
    }

    public final void V(boolean z) {
        if (z && U()) {
            return;
        }
        if (z || U()) {
            this.q = x02.c;
            wc2 wc2VarU = this.g.a.u();
            Object[] objArr = wc2VarU.a;
            int i = wc2VarU.c;
            for (int i2 = 0; i2 < i; i2++) {
                z02 z02Var = ((du1) objArr[i2]).G.q;
                z02Var.getClass();
                z02Var.V(true);
            }
        }
    }

    public final void W() {
        x02 x02Var = this.q;
        gu1 gu1Var = this.g;
        boolean z = gu1Var.c;
        du1 du1Var = gu1Var.a;
        x02 x02Var2 = x02.a;
        if (z) {
            this.q = x02.b;
        } else {
            this.q = x02Var2;
        }
        if (x02Var != x02Var2 && gu1Var.e) {
            du1.L(du1Var, true, 6);
        }
        wc2 wc2VarU = du1Var.u();
        Object[] objArr = wc2VarU.a;
        int i = wc2VarU.c;
        for (int i2 = 0; i2 < i; i2++) {
            du1 du1Var2 = (du1) objArr[i2];
            z02 z02Var = du1Var2.G.q;
            if (z02Var == null) {
                xw.l("Error: Child node's lookahead pass delegate cannot be null when in a lookahead scope.");
                return;
            }
            if (z02Var.j != Integer.MAX_VALUE) {
                z02Var.W();
                du1.O(du1Var2);
            }
        }
    }

    public final void X() {
        gu1 gu1Var = this.g;
        if (gu1Var.o > 0) {
            wc2 wc2VarU = gu1Var.a.u();
            Object[] objArr = wc2VarU.a;
            int i = wc2VarU.c;
            for (int i2 = 0; i2 < i; i2++) {
                du1 du1Var = (du1) objArr[i2];
                gu1 gu1Var2 = du1Var.G;
                if ((gu1Var2.m || gu1Var2.n) && !gu1Var2.f) {
                    du1Var.K(false);
                }
                z02 z02Var = gu1Var2.q;
                if (z02Var != null) {
                    z02Var.X();
                }
            }
        }
    }

    public final void Y() {
        au1 au1Var;
        this.B = true;
        gu1 gu1Var = this.g;
        du1 du1VarQ = gu1Var.a.q();
        x02 x02Var = this.q;
        if ((x02Var != x02.a && !gu1Var.c) || (x02Var != x02.b && gu1Var.c)) {
            W();
            if (this.h && du1VarQ != null) {
                du1VarQ.K(false);
            }
        }
        if (du1VarQ != null) {
            gu1 gu1Var2 = du1VarQ.G;
            if (!this.h && ((au1Var = gu1Var2.d) == au1.c || au1Var == au1.d)) {
                if (this.j != Integer.MAX_VALUE) {
                    mk1.b("Place was called on a node which was placed already");
                }
                int i = gu1Var2.h;
                this.j = i;
                gu1Var2.h = i + 1;
            }
        } else {
            this.j = 0;
        }
        y();
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x006e A[Catch: all -> 0x001b, TryCatch #0 {all -> 0x001b, blocks: (B:3:0x0007, B:5:0x000d, B:7:0x0013, B:9:0x0018, B:12:0x001d, B:14:0x0021, B:15:0x0026, B:17:0x0035, B:19:0x0039, B:22:0x003f, B:21:0x003d, B:23:0x0042, B:25:0x004c, B:30:0x0056, B:32:0x0082, B:31:0x006e), top: B:36:0x0007 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Z(long r10, defpackage.q81 r12) {
        /*
            r9 = this;
            gu1 r0 = r9.g
            du1 r1 = r0.a
            du1 r2 = r0.a
            r3 = 0
            du1 r4 = r1.q()     // Catch: java.lang.Throwable -> L1b
            if (r4 == 0) goto L12
            gu1 r4 = r4.G     // Catch: java.lang.Throwable -> L1b
            au1 r4 = r4.d     // Catch: java.lang.Throwable -> L1b
            goto L13
        L12:
            r4 = r3
        L13:
            au1 r5 = defpackage.au1.d     // Catch: java.lang.Throwable -> L1b
            r6 = 0
            if (r4 != r5) goto L1d
            r0.c = r6     // Catch: java.lang.Throwable -> L1b
            goto L1d
        L1b:
            r9 = move-exception
            goto L89
        L1d:
            boolean r4 = r2.N     // Catch: java.lang.Throwable -> L1b
            if (r4 == 0) goto L26
            java.lang.String r4 = "place is called on a deactivated node"
            defpackage.mk1.a(r4)     // Catch: java.lang.Throwable -> L1b
        L26:
            r0.d = r5     // Catch: java.lang.Throwable -> L1b
            r4 = 1
            r9.l = r4     // Catch: java.lang.Throwable -> L1b
            r9.B = r6     // Catch: java.lang.Throwable -> L1b
            long r7 = r9.o     // Catch: java.lang.Throwable -> L1b
            boolean r5 = defpackage.z34.r(r10, r7)     // Catch: java.lang.Throwable -> L1b
            if (r5 != 0) goto L42
            boolean r5 = r0.n     // Catch: java.lang.Throwable -> L1b
            if (r5 != 0) goto L3d
            boolean r5 = r0.m     // Catch: java.lang.Throwable -> L1b
            if (r5 == 0) goto L3f
        L3d:
            r0.f = r4     // Catch: java.lang.Throwable -> L1b
        L3f:
            r9.X()     // Catch: java.lang.Throwable -> L1b
        L42:
            ed r5 = defpackage.rx.M(r2)     // Catch: java.lang.Throwable -> L1b
            r9.o = r10     // Catch: java.lang.Throwable -> L1b
            boolean r7 = r0.f     // Catch: java.lang.Throwable -> L1b
            if (r7 != 0) goto L6e
            x02 r7 = r9.q     // Catch: java.lang.Throwable -> L1b
            x02 r8 = defpackage.x02.c     // Catch: java.lang.Throwable -> L1b
            if (r7 == r8) goto L53
            goto L54
        L53:
            r4 = r6
        L54:
            if (r4 == 0) goto L6e
            yf2 r2 = r0.a()     // Catch: java.lang.Throwable -> L1b
            v02 r2 = r2.x0()     // Catch: java.lang.Throwable -> L1b
            r2.getClass()     // Catch: java.lang.Throwable -> L1b
            long r4 = r2.f     // Catch: java.lang.Throwable -> L1b
            long r10 = defpackage.z34.K(r10, r4)     // Catch: java.lang.Throwable -> L1b
            r2.q0(r10)     // Catch: java.lang.Throwable -> L1b
            r9.Y()     // Catch: java.lang.Throwable -> L1b
            goto L82
        L6e:
            r0.h(r6)     // Catch: java.lang.Throwable -> L1b
            eu1 r10 = r9.r     // Catch: java.lang.Throwable -> L1b
            r10.g = r6     // Catch: java.lang.Throwable -> L1b
            vl2 r10 = r5.getSnapshotObserver()     // Catch: java.lang.Throwable -> L1b
            y02 r11 = r9.A     // Catch: java.lang.Throwable -> L1b
            yc r4 = r10.g     // Catch: java.lang.Throwable -> L1b
            lv2 r10 = r10.a     // Catch: java.lang.Throwable -> L1b
            r10.f(r2, r4, r11)     // Catch: java.lang.Throwable -> L1b
        L82:
            r9.p = r12     // Catch: java.lang.Throwable -> L1b
            au1 r9 = defpackage.au1.e     // Catch: java.lang.Throwable -> L1b
            r0.d = r9     // Catch: java.lang.Throwable -> L1b
            return
        L89:
            r1.Q(r9)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z02.Z(long, q81):void");
    }

    public final boolean a0(long j) {
        gu1 gu1Var = this.g;
        du1 du1Var = gu1Var.a;
        du1 du1Var2 = gu1Var.a;
        try {
            if (du1Var.N) {
                mk1.a("measure is called on a deactivated node");
            }
            du1 du1VarQ = du1Var2.q();
            du1Var2.E = du1Var2.E || (du1VarQ != null && du1VarQ.E);
            if (!du1Var2.G.e) {
                dd0 dd0Var = this.n;
                if (dd0Var == null ? false : dd0.a(dd0Var.a, j)) {
                    ed edVar = du1Var2.p;
                    if (edVar != null) {
                        edVar.m(du1Var2, true);
                    }
                    du1Var2.P();
                    return false;
                }
            }
            this.n = new dd0(j);
            T(j);
            this.r.f = false;
            wc2 wc2VarU = du1Var2.u();
            Object[] objArr = wc2VarU.a;
            int i = wc2VarU.c;
            for (int i2 = 0; i2 < i; i2++) {
                z02 z02Var = ((du1) objArr[i2]).G.q;
                z02Var.getClass();
                z02Var.r.c = false;
            }
            long j2 = this.m ? this.d : -9223372034707292160L;
            this.m = true;
            v02 v02VarX0 = gu1Var.a().x0();
            if (!(v02VarX0 != null)) {
                mk1.b("Lookahead result from lookaheadRemeasure cannot be null");
            }
            gu1Var.c(j);
            S((((long) v02VarX0.b) << 32) | (((long) v02VarX0.c) & 4294967295L));
            return (((int) (j2 >> 32)) == v02VarX0.b && ((int) (j2 & 4294967295L)) == v02VarX0.c) ? false : true;
        } catch (Throwable th) {
            du1Var.Q(th);
            throw null;
        }
    }

    @Override // defpackage.la2
    public final void b() {
        gu1 gu1Var = this.g;
        if (Boolean.FALSE.equals(gu1Var.a().x0() != null ? Boolean.FALSE : null)) {
            return;
        }
        gu1Var.a().x0();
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
        return gu1Var.q;
    }

    @Override // defpackage.fb
    public final eu1 l() {
        return this.r;
    }

    @Override // defpackage.fb
    public final int n() {
        return this.j;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0027  */
    @Override // defpackage.p52
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.rs2 p(long r7) {
        /*
            r6 = this;
            gu1 r0 = r6.g
            du1 r1 = r0.a
            du1 r2 = r0.a
            du1 r1 = r1.q()
            r3 = 0
            if (r1 == 0) goto L12
            gu1 r1 = r1.G
            au1 r1 = r1.d
            goto L13
        L12:
            r1 = r3
        L13:
            au1 r4 = defpackage.au1.b
            if (r1 == r4) goto L27
            du1 r1 = r2.q()
            if (r1 == 0) goto L22
            gu1 r1 = r1.G
            au1 r1 = r1.d
            goto L23
        L22:
            r1 = r3
        L23:
            au1 r4 = defpackage.au1.d
            if (r1 != r4) goto L2a
        L27:
            r1 = 0
            r0.b = r1
        L2a:
            du1 r0 = r2.q()
            bu1 r1 = defpackage.bu1.c
            if (r0 == 0) goto L64
            gu1 r0 = r0.G
            bu1 r4 = r6.k
            if (r4 == r1) goto L42
            boolean r4 = r2.E
            if (r4 == 0) goto L3d
            goto L42
        L3d:
            java.lang.String r4 = "measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()"
            defpackage.mk1.b(r4)
        L42:
            au1 r4 = r0.d
            int r4 = r4.ordinal()
            if (r4 == 0) goto L5f
            r5 = 1
            if (r4 == r5) goto L5f
            r5 = 2
            if (r4 == r5) goto L5c
            r5 = 3
            if (r4 != r5) goto L54
            goto L5c
        L54:
            java.lang.String r6 = "Measurable could be only measured from the parent's measure or layout block. Parents state is "
            au1 r7 = r0.d
            defpackage.m23.q(r7, r6)
            return r3
        L5c:
            bu1 r0 = defpackage.bu1.b
            goto L61
        L5f:
            bu1 r0 = defpackage.bu1.a
        L61:
            r6.k = r0
            goto L66
        L64:
            r6.k = r1
        L66:
            bu1 r0 = r2.C
            if (r0 != r1) goto L6d
            r2.e()
        L6d:
            r6.a0(r7)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z02.p(long):rs2");
    }

    @Override // defpackage.p52
    public final Object q() {
        return this.x;
    }

    @Override // defpackage.fb
    public final void requestLayout() {
        this.g.a.K(false);
    }

    @Override // defpackage.fb
    public final void t(eb ebVar) {
        wc2 wc2VarU = this.g.a.u();
        Object[] objArr = wc2VarU.a;
        int i = wc2VarU.c;
        for (int i2 = 0; i2 < i; i2++) {
            z02 z02Var = ((du1) objArr[i2]).G.q;
            z02Var.getClass();
            ebVar.invoke(z02Var);
        }
    }

    @Override // defpackage.fb
    public final void y() {
        this.u = true;
        eu1 eu1Var = this.r;
        eu1Var.h();
        gu1 gu1Var = this.g;
        boolean z = gu1Var.f;
        du1 du1Var = gu1Var.a;
        if (z) {
            wc2 wc2VarU = du1Var.u();
            Object[] objArr = wc2VarU.a;
            int i = wc2VarU.c;
            for (int i2 = 0; i2 < i; i2++) {
                du1 du1Var2 = (du1) objArr[i2];
                gu1 gu1Var2 = du1Var2.G;
                if (gu1Var2.e && du1Var2.p() == bu1.a) {
                    z02 z02Var = gu1Var2.q;
                    z02Var.getClass();
                    z02 z02Var2 = gu1Var2.q;
                    dd0 dd0Var = z02Var2 != null ? z02Var2.n : null;
                    dd0Var.getClass();
                    if (z02Var.a0(dd0Var.a)) {
                        du1.L(du1Var, false, 7);
                    }
                }
            }
        }
        qk1 qk1Var = c().R;
        qk1Var.getClass();
        if (gu1Var.g || (!qk1Var.k && gu1Var.f)) {
            gu1Var.f = false;
            au1 au1Var = gu1Var.d;
            gu1Var.d = au1.d;
            gu1Var.i(false);
            vl2 snapshotObserver = rx.M(du1Var).getSnapshotObserver();
            snapshotObserver.a.f(du1Var, snapshotObserver.h, this.v);
            gu1Var.d = au1Var;
            if (gu1Var.m && qk1Var.k) {
                requestLayout();
            }
            gu1Var.g = false;
        }
        if (eu1Var.d) {
            eu1Var.e = true;
        }
        if (eu1Var.b && eu1Var.e()) {
            eu1Var.g();
        }
        this.u = false;
    }
}
