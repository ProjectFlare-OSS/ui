package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class t02 extends rs2 implements la2, un0 {
    public q02 g;
    public q81 h;
    public ts2 i;
    public boolean j;
    public boolean k;
    public final u02 l = new u02(0, this);
    public v6 m;
    public lc2 n;

    public static void i0(yf2 yf2Var) {
        eu1 eu1Var;
        yf2 yf2Var2 = yf2Var.p;
        du1 du1Var = yf2Var.o;
        if (!um1.d(yf2Var2 != null ? yf2Var2.o : null, du1Var)) {
            du1Var.G.p.w.f();
            return;
        }
        fb fbVarE = du1Var.G.p.e();
        if (fbVarE == null || (eu1Var = ((t52) fbVarE).w) == null) {
            return;
        }
        eu1Var.f();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0108  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void U(defpackage.du1 r32, defpackage.xf1 r33) {
        /*
            Method dump skipped, instruction units count: 394
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t02.U(du1, xf1):void");
    }

    public abstract int V(vf1 vf1Var);

    /* JADX WARN: Multi-variable type inference failed */
    public final void W(ts2 ts2Var, long j, long j2) {
        boolean z;
        char c;
        long j3;
        long j4;
        long j5;
        du1 du1Var;
        boolean z2;
        int i;
        char c2;
        long j6;
        vl2 snapshotObserver;
        lc2 lc2Var = this.n;
        v6 v6Var = this.m;
        if (v6Var == null) {
            v6Var = new v6();
            this.m = v6Var;
        }
        v6 v6Var2 = v6Var;
        ed edVar = d0().p;
        if (edVar != null && (snapshotObserver = edVar.getSnapshotObserver()) != null) {
            snapshotObserver.a.f(ts2Var, yc.t, new r02(this, j, j2, ts2Var));
        }
        boolean zJ0 = j0();
        mc2 mc2Var = (mc2) v6Var2.e;
        mc2 mc2Var2 = (mc2) v6Var2.f;
        int i2 = v6Var2.a;
        for (int i3 = 0; i3 < i2; i3++) {
            byte b = ((byte[]) v6Var2.d)[i3];
            if (b == 3) {
                xf1 xf1Var = ((xf1[]) v6Var2.b)[i3];
                xf1Var.getClass();
                mc2Var2.j(xf1Var);
            } else if (b != 0 && lc2Var != null) {
                xf1 xf1Var2 = ((xf1[]) v6Var2.b)[i3];
                xf1Var2.getClass();
                mc2 mc2Var3 = (mc2) lc2Var.j(xf1Var2);
                if (mc2Var3 != null) {
                    mc2Var.i(mc2Var3);
                }
            }
        }
        int i4 = v6Var2.a;
        int i5 = 0;
        for (int i6 = 0; i6 < i4; i6++) {
            byte[] bArr = (byte[]) v6Var2.d;
            if (bArr[i6] == 2) {
                i5++;
            } else if (i5 > 0) {
                xf1[] xf1VarArr = (xf1[]) v6Var2.b;
                xf1VarArr[i6 - i5] = xf1VarArr[i6];
            }
            bArr[i6] = 2;
        }
        int i7 = v6Var2.a;
        for (int i8 = i7 - i5; i8 < i7; i8++) {
            ((xf1[]) v6Var2.b)[i8] = null;
        }
        v6Var2.a -= i5;
        t02 t02VarF0 = f0();
        Object[] objArr = mc2Var2.b;
        long[] jArr = mc2Var2.a;
        int length = jArr.length - 2;
        char c3 = 7;
        long j7 = -9187201950435737472L;
        int i9 = 8;
        if (length >= 0) {
            j4 = 128;
            int i10 = 0;
            while (true) {
                long j8 = jArr[i10];
                j5 = 255;
                if ((((~j8) << c3) & j8 & j7) != j7) {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    int i12 = 0;
                    while (i12 < i11) {
                        if ((j8 & 255) < 128) {
                            c2 = c3;
                            xf1 xf1Var3 = (xf1) objArr[(i10 << 3) + i12];
                            j6 = j7;
                            t02 t02Var = t02VarF0 == null ? this : t02VarF0;
                            i = i9;
                            t02 t02Var2 = t02Var;
                            while (true) {
                                v6 v6Var3 = t02Var2.m;
                                if (v6Var3 != null) {
                                    z2 = zJ0;
                                    if (!bm.U(xf1Var3, (xf1[]) v6Var3.b)) {
                                        break;
                                        break;
                                    }
                                    break;
                                }
                                z2 = zJ0;
                                t02 t02VarF02 = t02Var2.f0();
                                if (t02VarF02 == null) {
                                    break;
                                }
                                t02Var2 = t02VarF02;
                                zJ0 = z2;
                            }
                            lc2 lc2Var2 = t02Var2.n;
                            mc2 mc2Var4 = lc2Var2 != null ? (mc2) lc2Var2.j(xf1Var3) : null;
                            if (mc2Var4 != null) {
                                t02Var.m0(mc2Var4);
                            }
                        } else {
                            z2 = zJ0;
                            i = i9;
                            c2 = c3;
                            j6 = j7;
                        }
                        j8 >>= i;
                        i12++;
                        c3 = c2;
                        j7 = j6;
                        i9 = i;
                        zJ0 = z2;
                    }
                    z = zJ0;
                    c = c3;
                    j3 = j7;
                    if (i11 != i9) {
                        break;
                    }
                } else {
                    z = zJ0;
                    c = c3;
                    j3 = j7;
                }
                if (i10 == length) {
                    break;
                }
                i10++;
                c3 = c;
                j7 = j3;
                zJ0 = z;
                i9 = 8;
            }
        } else {
            z = zJ0;
            c = 7;
            j3 = -9187201950435737472L;
            j4 = 128;
            j5 = 255;
        }
        mc2Var2.b();
        Object[] objArr2 = mc2Var.b;
        long[] jArr2 = mc2Var.a;
        int length2 = jArr2.length - 2;
        if (length2 >= 0) {
            int i13 = 0;
            while (true) {
                long j9 = jArr2[i13];
                if ((((~j9) << c) & j9 & j3) != j3) {
                    int i14 = 8 - ((~(i13 - length2)) >>> 31);
                    for (int i15 = 0; i15 < i14; i15++) {
                        if ((j9 & j5) < j4 && (du1Var = (du1) ((qc4) objArr2[(i13 << 3) + i15]).get()) != null) {
                            if (z) {
                                du1Var.K(false);
                            } else {
                                du1Var.M(false);
                            }
                        }
                        j9 >>= 8;
                    }
                    if (i14 != 8) {
                        break;
                    }
                }
                if (i13 == length2) {
                    break;
                } else {
                    i13++;
                }
            }
        }
        mc2Var.b();
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void X(defpackage.s02 r15) {
        /*
            r14 = this;
            lc2 r0 = r14.n
            boolean r1 = r14.k
            if (r1 == 0) goto L8
            goto Lbd
        L8:
            q81 r1 = r15.c()
            r2 = 0
            if (r1 != 0) goto L59
            if (r0 == 0) goto Lbd
            java.lang.Object[] r15 = r0.c
            long[] r1 = r0.a
            int r3 = r1.length
            int r3 = r3 + (-2)
            if (r3 < 0) goto L55
            r4 = r2
        L1b:
            r5 = r1[r4]
            long r7 = ~r5
            r9 = 7
            long r7 = r7 << r9
            long r7 = r7 & r5
            r9 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r7 = r7 & r9
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 == 0) goto L50
            int r7 = r4 - r3
            int r7 = ~r7
            int r7 = r7 >>> 31
            r8 = 8
            int r7 = 8 - r7
            r9 = r2
        L35:
            if (r9 >= r7) goto L4e
            r10 = 255(0xff, double:1.26E-321)
            long r10 = r10 & r5
            r12 = 128(0x80, double:6.3E-322)
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 >= 0) goto L4a
            int r10 = r4 << 3
            int r10 = r10 + r9
            r10 = r15[r10]
            mc2 r10 = (defpackage.mc2) r10
            r14.m0(r10)
        L4a:
            long r5 = r5 >> r8
            int r9 = r9 + 1
            goto L35
        L4e:
            if (r7 != r8) goto L55
        L50:
            if (r4 == r3) goto L55
            int r4 = r4 + 1
            goto L1b
        L55:
            r0.a()
            return
        L59:
            q81 r0 = r14.h
            r3 = 1
            if (r0 == r1) goto L60
            r0 = r3
            goto L61
        L60:
            r0 = r2
        L61:
            r4 = 0
            if (r0 != 0) goto L9a
            q02 r1 = r14.h0()
            boolean r1 = r1.b
            if (r1 == 0) goto L9a
            tt1 r0 = r14.a0()
            long r4 = r0.o(r4)
            long r4 = defpackage.q74.S(r4)
            long r0 = r0.k()
            q02 r6 = r14.h0()
            long r6 = r6.c
            boolean r6 = defpackage.z34.r(r4, r6)
            if (r6 == 0) goto L95
            q02 r6 = r14.h0()
            long r6 = r6.d
            boolean r6 = defpackage.as4.q(r0, r6)
            if (r6 != 0) goto L96
        L95:
            r2 = r3
        L96:
            r3 = r4
            r5 = r0
            r0 = r2
            goto La1
        L9a:
            r1 = 9223372034707292159(0x7fffffff7fffffff, double:NaN)
            r5 = r4
            r3 = r1
        La1:
            if (r0 == 0) goto Lbd
            ts2 r0 = r14.i
            if (r0 == 0) goto Lac
            r0.b = r15
        La9:
            r1 = r14
            r2 = r0
            goto Lb4
        Lac:
            ts2 r0 = new ts2
            r0.<init>(r15, r14)
            r14.i = r0
            goto La9
        Lb4:
            r1.W(r2, r3, r5)
            q81 r14 = r15.c()
            r1.h = r14
        Lbd:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t02.X(s02):void");
    }

    public final int Y(vf1 vf1Var) {
        int iV;
        if (b0() && (iV = V(vf1Var)) != Integer.MIN_VALUE) {
            return iV + ((int) (this.f & 4294967295L));
        }
        return Integer.MIN_VALUE;
    }

    public abstract t02 Z();

    public abstract tt1 a0();

    @Override // defpackage.la2
    public final void b() {
        t02 t02VarF0 = f0();
        du1 du1VarD0 = t02VarF0 != null ? t02VarF0.d0() : null;
        if (um1.d(du1VarD0, d0())) {
            return;
        }
        if ((du1VarD0 != null ? du1VarD0.G.d : null) == au1.c || du1VarD0 == null) {
            return;
        }
        au1 au1Var = du1VarD0.G.d;
    }

    public abstract boolean b0();

    public abstract ut1 c0();

    public abstract du1 d0();

    public abstract s02 e0();

    public abstract t02 f0();

    public abstract long g0();

    public final q02 h0() {
        q02 q02Var = this.g;
        if (q02Var != null) {
            return q02Var;
        }
        q02 q02Var2 = new q02(this);
        this.g = q02Var2;
        return q02Var2;
    }

    public boolean j0() {
        return false;
    }

    public s02 k0(int i, int i2, Map map, q81 q81Var) {
        return l0(i, i2, map, null, q81Var);
    }

    public final s02 l0(int i, int i2, Map map, q81 q81Var, q81 q81Var2) {
        if ((i & (-16777216)) != 0 || ((-16777216) & i2) != 0) {
            mk1.b("Size(" + i + " x " + i2 + ") is out of range. Each dimension must be between 0 and 16777215.");
        }
        return new s02(i, i2, map, q81Var, q81Var2, this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void m0(mc2 mc2Var) {
        du1 du1Var;
        Object[] objArr = mc2Var.b;
        long[] jArr = mc2Var.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128 && (du1Var = (du1) ((qc4) objArr[(i << 3) + i3]).get()) != null) {
                        if (j0()) {
                            du1Var.K(false);
                        } else {
                            du1Var.M(false);
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    public abstract void n0();
}
