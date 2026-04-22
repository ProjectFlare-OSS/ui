package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class r52 {
    public final du1 a;
    public boolean c;
    public boolean d;
    public dd0 i;
    public final s15 b = new s15(20);
    public final l92 e = new l92(7);
    public final wc2 f = new wc2(new du1[16]);
    public final long g = 1;
    public final wc2 h = new wc2(new q52[16]);

    public r52(du1 du1Var) {
        this.a = du1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean b(defpackage.du1 r5, defpackage.dd0 r6) {
        /*
            du1 r0 = r5.j
            gu1 r1 = r5.G
            r2 = 0
            if (r0 != 0) goto L8
            return r2
        L8:
            if (r6 == 0) goto L1a
            if (r0 == 0) goto L18
            z02 r0 = r1.q
            r0.getClass()
            long r3 = r6.a
            boolean r6 = r0.a0(r3)
            goto L2f
        L18:
            r6 = r2
            goto L2f
        L1a:
            z02 r6 = r1.q
            if (r6 == 0) goto L21
            dd0 r1 = r6.n
            goto L22
        L21:
            r1 = 0
        L22:
            if (r1 == 0) goto L18
            if (r0 == 0) goto L18
            r6.getClass()
            long r0 = r1.a
            boolean r6 = r6.a0(r0)
        L2f:
            du1 r0 = r5.q()
            if (r6 == 0) goto L57
            if (r0 == 0) goto L57
            du1 r1 = r0.j
            r3 = 3
            if (r1 != 0) goto L40
            defpackage.du1.N(r0, r2, r3)
            return r6
        L40:
            bu1 r1 = r5.p()
            bu1 r4 = defpackage.bu1.a
            if (r1 != r4) goto L4c
            defpackage.du1.L(r0, r2, r3)
            return r6
        L4c:
            bu1 r5 = r5.p()
            bu1 r1 = defpackage.bu1.b
            if (r5 != r1) goto L57
            r0.K(r2)
        L57:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r52.b(du1, dd0):boolean");
    }

    public static boolean c(du1 du1Var, dd0 dd0Var) {
        boolean zI = dd0Var != null ? du1Var.I(dd0Var) : du1.J(du1Var);
        du1 du1VarQ = du1Var.q();
        if (zI && du1VarQ != null) {
            if (du1Var.o() == bu1.a) {
                du1.N(du1VarQ, false, 3);
                return zI;
            }
            if (du1Var.o() == bu1.b) {
                du1VarQ.M(false);
            }
        }
        return zI;
    }

    public static boolean f(du1 du1Var) {
        z02 z02Var;
        eu1 eu1Var;
        if (du1Var.G.e) {
            return (du1Var.p() == bu1.c && ((z02Var = du1Var.G.q) == null || (eu1Var = z02Var.r) == null || !eu1Var.e())) ? false : true;
        }
        return false;
    }

    public static boolean g(du1 du1Var) {
        if (!du1Var.n()) {
            return false;
        }
        do {
            if (du1Var.o() == bu1.c && !du1Var.G.p.w.e()) {
                du1 du1VarQ = du1Var.q();
                if ((du1VarQ != null ? du1VarQ.G.d : null) != au1.a) {
                    return false;
                }
            }
            du1Var = du1Var.q();
            if (du1Var == null) {
                return false;
            }
        } while (!du1Var.D());
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(boolean r7) {
        /*
            r6 = this;
            r0 = 1
            l92 r1 = r6.e
            if (r7 == 0) goto L17
            java.lang.Object r7 = r1.b
            wc2 r7 = (defpackage.wc2) r7
            du1 r6 = r6.a
            int r2 = r6.M
            if (r2 <= 0) goto L17
            r7.g()
            r7.b(r6)
            r6.L = r0
        L17:
            java.lang.Object r6 = r1.b
            wc2 r6 = (defpackage.wc2) r6
            int r7 = r6.c
            if (r7 == 0) goto L62
            w41 r2 = defpackage.w41.d
            java.lang.Object[] r3 = r6.a
            r4 = 0
            java.util.Arrays.sort(r3, r4, r7, r2)
            int r7 = r6.c
            java.lang.Object r2 = r1.c
            du1[] r2 = (defpackage.du1[]) r2
            if (r2 == 0) goto L32
            int r3 = r2.length
            if (r3 >= r7) goto L3a
        L32:
            r2 = 16
            int r2 = java.lang.Math.max(r2, r7)
            du1[] r2 = new defpackage.du1[r2]
        L3a:
            r3 = 0
            r1.c = r3
        L3d:
            if (r4 >= r7) goto L48
            java.lang.Object[] r5 = r6.a
            r5 = r5[r4]
            r2[r4] = r5
            int r4 = r4 + 1
            goto L3d
        L48:
            r6.g()
            int r7 = r7 - r0
        L4c:
            r6 = -1
            if (r6 >= r7) goto L60
            r6 = r2[r7]
            r6.getClass()
            boolean r0 = r6.L
            if (r0 == 0) goto L5b
            defpackage.l92.j(r6)
        L5b:
            r2[r7] = r3
            int r7 = r7 + (-1)
            goto L4c
        L60:
            r1.c = r2
        L62:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r52.a(boolean):void");
    }

    public final void d(du1 du1Var, boolean z) {
        if (!this.c) {
            mk1.b("forceMeasureTheSubtree should be executed during the measureAndLayout pass");
        }
        if (z ? du1Var.G.e : du1Var.n()) {
            mk1.a("node not yet measured");
        }
        e(du1Var, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void e(defpackage.du1 r11, boolean r12) {
        /*
            r10 = this;
            wc2 r0 = r11.u()
            java.lang.Object[] r1 = r0.a
            int r0 = r0.c
            r2 = 0
            r3 = r2
        La:
            if (r3 >= r0) goto La5
            r4 = r1[r3]
            du1 r4 = (defpackage.du1) r4
            bu1 r5 = defpackage.bu1.a
            r6 = 1
            if (r12 != 0) goto L28
            bu1 r7 = r4.o()
            if (r7 == r5) goto L40
            gu1 r7 = r4.G
            t52 r7 = r7.p
            eu1 r7 = r7.w
            boolean r7 = r7.e()
            if (r7 == 0) goto L28
            goto L40
        L28:
            if (r12 == 0) goto La1
            bu1 r7 = r4.p()
            if (r7 == r5) goto L40
            gu1 r5 = r4.G
            z02 r5 = r5.q
            if (r5 == 0) goto La1
            eu1 r5 = r5.r
            if (r5 == 0) goto La1
            boolean r5 = r5.e()
            if (r5 != r6) goto La1
        L40:
            boolean r5 = defpackage.um1.q(r4)
            gu1 r7 = r4.G
            if (r5 == 0) goto L85
            if (r12 != 0) goto L85
            boolean r5 = r7.e
            if (r5 == 0) goto L82
            s15 r5 = r10.b
            r5.getClass()
            du1 r8 = r4.j
            if (r8 != 0) goto L59
            r8 = r6
            goto L5a
        L59:
            r8 = r2
        L5a:
            java.lang.Object r9 = r5.b
            wa1 r9 = (defpackage.wa1) r9
            java.lang.Object r9 = r9.b
            yo3 r9 = (defpackage.yo3) r9
            boolean r9 = r9.contains(r4)
            if (r9 != 0) goto L79
            java.lang.Object r5 = r5.c
            wa1 r5 = (defpackage.wa1) r5
            java.lang.Object r5 = r5.b
            yo3 r5 = (defpackage.yo3) r5
            boolean r5 = r5.contains(r4)
            if (r5 == 0) goto L77
            goto L79
        L77:
            r5 = r2
            goto L7a
        L79:
            r5 = r6
        L7a:
            if (r8 != 0) goto L82
            if (r5 == 0) goto L82
            r10.j(r4, r6, r2)
            goto L85
        L82:
            r10.d(r4, r6)
        L85:
            if (r12 == 0) goto L8a
            boolean r5 = r7.e
            goto L8e
        L8a:
            boolean r5 = r4.n()
        L8e:
            if (r5 == 0) goto L93
            r10.j(r4, r12, r2)
        L93:
            if (r12 == 0) goto L98
            boolean r5 = r7.e
            goto L9c
        L98:
            boolean r5 = r4.n()
        L9c:
            if (r5 != 0) goto La1
            r10.e(r4, r12)
        La1:
            int r3 = r3 + 1
            goto La
        La5:
            if (r12 == 0) goto Lac
            gu1 r0 = r11.G
            boolean r0 = r0.e
            goto Lb0
        Lac:
            boolean r0 = r11.n()
        Lb0:
            if (r0 == 0) goto Lb5
            r10.j(r11, r12, r2)
        Lb5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r52.e(du1, boolean):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v2, types: [w92] */
    /* JADX WARN: Type inference failed for: r12v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9, types: [w92] */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4, types: [wc2] */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7, types: [wc2] */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1, types: [int] */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v3, types: [int] */
    /* JADX WARN: Type inference failed for: r15v4 */
    public final boolean h(bd bdVar) {
        boolean z;
        w92 w92Var;
        ?? G;
        boolean z2;
        du1 du1Var;
        boolean z3;
        s15 s15Var = this.b;
        du1 du1Var2 = this.a;
        if (!du1Var2.C()) {
            mk1.a("performMeasureAndLayout called with unattached root");
        }
        if (!du1Var2.D()) {
            mk1.a("performMeasureAndLayout called with unplaced root");
        }
        if (this.c) {
            mk1.a("performMeasureAndLayout called during measure layout");
        }
        boolean z4 = false;
        if (this.i != null) {
            this.c = true;
            this.d = true;
            try {
                boolean zV = s15Var.v();
                wa1 wa1Var = (wa1) s15Var.b;
                if (zV) {
                    z = false;
                    while (true) {
                        wa1 wa1Var2 = (wa1) s15Var.d;
                        wa1 wa1Var3 = (wa1) s15Var.c;
                        if (!((yo3) wa1Var.b).isEmpty()) {
                            du1Var = (du1) ((yo3) wa1Var.b).first();
                            wa1Var.s(du1Var);
                            z3 = du1Var.j != null;
                            z2 = false;
                        } else if (!((yo3) wa1Var3.b).isEmpty()) {
                            du1Var = (du1) ((yo3) wa1Var3.b).first();
                            wa1Var3.s(du1Var);
                            z3 = du1Var.j != null;
                            z2 = true;
                        } else {
                            if (((yo3) wa1Var2.b).isEmpty()) {
                                break;
                            }
                            du1 du1Var3 = (du1) ((yo3) wa1Var2.b).first();
                            wa1Var2.s(du1Var3);
                            z2 = true;
                            du1Var = du1Var3;
                            z3 = false;
                        }
                        boolean zJ = j(du1Var, z3, z2);
                        if (!z2) {
                            if (du1Var.G.f) {
                                s15Var.a(du1Var, gn1.b);
                            }
                            if (du1Var.m()) {
                                s15Var.a(du1Var, gn1.d);
                            }
                        }
                        if (du1Var == du1Var2 && zJ) {
                            z = true;
                        }
                    }
                    if (bdVar != null) {
                        bdVar.invoke();
                    }
                } else {
                    z = false;
                }
            } finally {
            }
        } else {
            z = false;
        }
        wc2 wc2Var = this.f;
        Object[] objArr = wc2Var.a;
        int i = wc2Var.c;
        int i2 = 0;
        while (i2 < i) {
            eo eoVar = ((du1) objArr[i2]).F;
            rk1 rk1Var = (rk1) eoVar.d;
            boolean zE = zf2.e(4194304);
            if (zE) {
                w92Var = rk1Var.Q;
            } else {
                w92Var = rk1Var.Q.f;
                if (w92Var == null) {
                }
                i2++;
                z4 = false;
            }
            t73 t73Var = yf2.M;
            w92 w92VarB0 = rk1Var.B0(zE);
            while (w92VarB0 != null && (w92VarB0.e & 4194304) != 0) {
                if ((w92VarB0.d & 4194304) != 0) {
                    ?? r12 = w92VarB0;
                    ?? wc2Var2 = 0;
                    while (r12 != 0) {
                        if (r12 instanceof st1) {
                            ((st1) r12).b((rk1) eoVar.d);
                        } else {
                            if ((r12.d & 4194304) != 0 && (r12 instanceof hn0)) {
                                ?? r15 = z4;
                                w92 w92Var2 = null;
                                G = r12;
                                wc2Var2 = wc2Var2;
                                while (w92Var2 != null) {
                                    if ((w92Var2.d & 4194304) != 0) {
                                        r15++;
                                        wc2Var2 = wc2Var2;
                                        if (r15 == 1) {
                                            G = w92Var2;
                                        } else {
                                            if (wc2Var2 == 0) {
                                                wc2Var2 = new wc2(new w92[16]);
                                            }
                                            if (G != 0) {
                                                wc2Var2.b(G);
                                                G = 0;
                                            }
                                            wc2Var2.b(w92Var2);
                                        }
                                    }
                                    w92Var2 = w92Var2.g;
                                    G = G;
                                    wc2Var2 = wc2Var2;
                                    r15 = r15;
                                }
                                if (r15 == 1) {
                                }
                            }
                            z4 = false;
                            r12 = G;
                            wc2Var2 = wc2Var2;
                        }
                        G = jg0.g(wc2Var2);
                        z4 = false;
                        r12 = G;
                        wc2Var2 = wc2Var2;
                    }
                }
                if (w92VarB0 != w92Var) {
                    w92VarB0 = w92VarB0.g;
                    z4 = false;
                }
            }
            i2++;
            z4 = false;
        }
        wc2Var.g();
        return z;
    }

    public final void i() {
        s15 s15Var = this.b;
        if (s15Var.v()) {
            du1 du1Var = this.a;
            if (!du1Var.C()) {
                mk1.a("performMeasureAndLayout called with unattached root");
            }
            if (!du1Var.D()) {
                mk1.a("performMeasureAndLayout called with unplaced root");
            }
            if (this.c) {
                mk1.a("performMeasureAndLayout called during measure layout");
            }
            if (this.i != null) {
                this.c = true;
                this.d = false;
                try {
                    if (!((yo3) ((wa1) s15Var.d).b).isEmpty() && !((yo3) ((wa1) s15Var.b).b).isEmpty()) {
                        if (du1Var.j != null) {
                            l(du1Var, true);
                        } else {
                            k(du1Var);
                        }
                    }
                    l(du1Var, false);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } finally {
                        this.c = false;
                        this.d = false;
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean j(du1 du1Var, boolean z, boolean z2) {
        dd0 dd0Var;
        boolean zC;
        du1 du1VarQ;
        qs2 placementScope;
        rk1 rk1Var;
        du1 du1VarQ2;
        du1 du1VarQ3;
        z02 z02Var;
        eu1 eu1Var;
        boolean z3 = du1Var.N;
        gu1 gu1Var = du1Var.G;
        boolean z4 = false;
        Object[] objArr = 0;
        if (!z3) {
            boolean z5 = true;
            if (du1Var.D() || gu1Var.p.s || g(du1Var) || um1.d(du1Var.E(), Boolean.TRUE) || f(du1Var) || gu1Var.p.w.e() || ((z02Var = gu1Var.q) != null && (eu1Var = z02Var.r) != null && eu1Var.e())) {
                du1 du1Var2 = this.a;
                if (du1Var == du1Var2) {
                    dd0Var = this.i;
                    dd0Var.getClass();
                } else {
                    dd0Var = null;
                }
                bu1 bu1Var = bu1.c;
                if (z) {
                    zC = gu1Var.e ? b(du1Var, dd0Var) : false;
                    if (z2 && ((zC || gu1Var.f) && um1.d(du1Var.E(), Boolean.TRUE))) {
                        if (du1Var.C == bu1Var) {
                            du1Var.g();
                        }
                        z02 z02Var2 = gu1Var.q;
                        z02Var2.getClass();
                        try {
                            z02Var2.h = true;
                            if (!z02Var2.l) {
                                mk1.b("replace() called on item that was not placed");
                            }
                            z02Var2.B = false;
                            if (z02Var2.q == x02.c) {
                                z5 = false;
                            }
                            z02Var2.Z(z02Var2.o, z02Var2.p);
                            if (z5 && !z02Var2.B && (du1VarQ3 = z02Var2.g.a.q()) != null) {
                                du1VarQ3.K(false);
                            }
                            z02Var2.h = false;
                        } catch (Throwable th) {
                            z02Var2.h = false;
                            throw th;
                        }
                    }
                } else {
                    zC = du1Var.n() ? c(du1Var, dd0Var) : false;
                    if (z2 && du1Var.m() && (du1Var == du1Var2 || ((du1VarQ2 = du1Var.q()) != null && du1VarQ2.D() && gu1Var.p.s))) {
                        bu1 bu1Var2 = du1Var.C;
                        if (du1Var == du1Var2) {
                            if (bu1Var2 == bu1Var) {
                                du1Var.g();
                            }
                            du1 du1VarQ4 = du1Var.q();
                            if (du1VarQ4 == null || (rk1Var = (rk1) du1VarQ4.F.d) == null || (placementScope = rk1Var.l) == null) {
                                placementScope = rx.M(du1Var).getPlacementScope();
                            }
                            qs2.k(placementScope, gu1Var.p, 0, 0);
                        } else {
                            if (bu1Var2 == bu1Var) {
                                du1Var.g();
                            }
                            t52 t52Var = gu1Var.p;
                            gu1 gu1Var2 = t52Var.g;
                            try {
                                t52Var.h = true;
                                if (!t52Var.l) {
                                    mk1.b("replace called on unplaced item");
                                }
                                boolean z6 = t52Var.r;
                                t52Var.Y(t52Var.n, t52Var.o);
                                if (z6 && !t52Var.E && (du1VarQ = gu1Var2.a.q()) != null) {
                                    du1VarQ.M(false);
                                }
                            } finally {
                            }
                        }
                        l92 l92Var = this.e;
                        l92Var.getClass();
                        if (du1Var.M > 0) {
                            ((wc2) l92Var.b).b(du1Var);
                            du1Var.L = true;
                        }
                    }
                }
                wc2 wc2Var = this.h;
                int i = wc2Var.c;
                if (i != 0) {
                    Object[] objArr2 = wc2Var.a;
                    for (int i2 = 0; i2 < i; i2++) {
                        q52 q52Var = (q52) objArr2[i2];
                        if (q52Var.a.C()) {
                            boolean z7 = q52Var.b;
                            du1 du1Var3 = q52Var.a;
                            boolean z8 = q52Var.c;
                            if (z7) {
                                du1.L(du1Var3, z8, 2);
                            } else {
                                du1.N(du1Var3, z8, 2);
                            }
                        }
                    }
                    wc2Var.g();
                }
                return zC;
            }
        }
        return false;
    }

    public final void k(du1 du1Var) {
        wc2 wc2VarU = du1Var.u();
        Object[] objArr = wc2VarU.a;
        int i = wc2VarU.c;
        for (int i2 = 0; i2 < i; i2++) {
            du1 du1Var2 = (du1) objArr[i2];
            if (du1Var2.o() == bu1.a || du1Var2.G.p.w.e()) {
                if (um1.q(du1Var2)) {
                    l(du1Var2, true);
                } else {
                    k(du1Var2);
                }
            }
        }
    }

    public final void l(du1 du1Var, boolean z) {
        dd0 dd0Var;
        if (du1Var.N) {
            return;
        }
        if (du1Var == this.a) {
            dd0Var = this.i;
            dd0Var.getClass();
        } else {
            dd0Var = null;
        }
        if (z) {
            b(du1Var, dd0Var);
        } else {
            c(du1Var, dd0Var);
        }
    }

    public final boolean m(du1 du1Var, boolean z) {
        int iOrdinal = du1Var.G.d.ordinal();
        if (iOrdinal != 0 && iOrdinal != 1) {
            if (iOrdinal == 2 || iOrdinal == 3) {
                this.h.b(new q52(du1Var, false, z));
            } else {
                if (iOrdinal != 4) {
                    ki4.a();
                    return false;
                }
                if (!du1Var.n() || z) {
                    du1Var.G.p.t = true;
                    if (!du1Var.N && (du1Var.D() || g(du1Var))) {
                        du1 du1VarQ = du1Var.q();
                        if (du1VarQ == null || !du1VarQ.n()) {
                            this.b.a(du1Var, gn1.c);
                        }
                        if (!this.d) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final void n(long j) {
        dd0 dd0Var = this.i;
        if (dd0Var == null ? false : dd0.a(dd0Var.a, j)) {
            return;
        }
        if (this.c) {
            mk1.a("updateRootConstraints called while measuring");
        }
        this.i = new dd0(j);
        du1 du1Var = this.a;
        du1 du1Var2 = du1Var.j;
        gu1 gu1Var = du1Var.G;
        if (du1Var2 != null) {
            gu1Var.e = true;
        }
        gu1Var.p.t = true;
        this.b.a(du1Var, du1Var2 != null ? gn1.a : gn1.c);
    }
}
